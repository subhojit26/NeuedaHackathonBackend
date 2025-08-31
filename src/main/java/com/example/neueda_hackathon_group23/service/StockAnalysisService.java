package com.example.neueda_hackathon_group23.service;

import com.example.neueda_hackathon_group23.config.OpenAIConfig;
import com.example.neueda_hackathon_group23.dto.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.neueda_hackathon_group23.dto.GPTRequest;
import com.example.neueda_hackathon_group23.dto.GPTResponse;
import com.example.neueda_hackathon_group23.dto.Message;
import com.example.neueda_hackathon_group23.dto.StockAnalysisResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

@Service
public class StockAnalysisService {

    private static final Logger logger = LoggerFactory.getLogger(StockAnalysisService.class);

    @Autowired
    private OpenAIConfig openAIConfig;

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public StockAnalysisService() {
        this.webClient = WebClient.builder()
            .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(10 * 1024 * 1024))
            .build();
        this.objectMapper = new ObjectMapper();
    }

    public CompletableFuture<StockAnalysisResponse> analyzeStock(String companyName) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                logger.info("Starting stock analysis for company: {}", companyName);

                // Validate API key
                if (openAIConfig.getApiKey() == null || openAIConfig.getApiKey().trim().isEmpty()) {
                    throw new RuntimeException("OpenAI API key is not configured");
                }

                String prompt = createPrompt(companyName);
                String chatGPTResponse = callChatGPT(prompt);
                return parseResponse(companyName, chatGPTResponse);
            } catch (Exception e) {
                logger.error("Error analyzing stock for company: {}", companyName, e);
                // Return fallback response instead of throwing exception
                return createFallbackResponse(companyName, e.getMessage());
            }
        });
    }

    private String createPrompt(String companyName) {
        return String.format(
                "First check if '%s' is an actual stock symbol or company name. If it is NOT a valid stock, respond with:\n" +
                "LATEST_NEWS: Not a valid stock symbol\n" +
                "VERDICT: N/A\n" +
                "REASON: The input provided is not a valid stock symbol or company name\n\n" +
                "If it IS a valid stock, then give me the latest news about %s stock and provide an investment verdict. " +
                "Please structure your response in the following format:\n\n" +
                "LATEST_NEWS: [Provide recent news and developments about the company in brief]\n\n" +
                "VERDICT: [Provide one of: BUY, SELL, HOLD]\n\n" +
                "REASON: [Provide reasoning for your verdict based on the news and analysis in brief]\n\n" +
                "Keep the response brief but informative. Focus on recent developments, " +
                "financial performance, market conditions, and any significant events affecting the stock.",
            companyName, companyName
        );
    }

    private String callChatGPT(String prompt) {
        try {
            logger.info("Calling ChatGPT API...");

            GPTRequest request = new GPTRequest(
                "gpt-3.5-turbo",
                Arrays.asList(new Message("user", prompt)),
                1000,
                0.7
            );

            Mono<GPTResponse> responseMono = webClient.post()
                .uri(openAIConfig.getApiUrl())
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + openAIConfig.getApiKey())
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .header(HttpHeaders.USER_AGENT, "Stock-Analysis-API/1.0")
                .bodyValue(request)
                .retrieve()
                .onStatus(status -> status.is4xxClientError(), response -> {
                    return response.bodyToMono(String.class)
                        .flatMap(body -> {
                            logger.error("Client error: {} - {}", response.statusCode(), body);
                            return Mono.error(new RuntimeException("API Error: " + response.statusCode() + " - " + body));
                        });
                })
                .onStatus(status -> status.is5xxServerError(), response -> {
                    return response.bodyToMono(String.class)
                        .flatMap(body -> {
                            logger.error("Server error: {} - {}", response.statusCode(), body);
                            return Mono.error(new RuntimeException("Server Error: " + response.statusCode()));
                        });
                })
                .bodyToMono(GPTResponse.class)
                .retryWhen(Retry.backoff(2, Duration.ofSeconds(1))
                    .filter(throwable -> !(throwable instanceof WebClientResponseException.BadRequest)))
                .timeout(Duration.ofSeconds(30));

            GPTResponse response = responseMono.block();

            if (response != null && response.getChoices() != null && !response.getChoices().isEmpty()) {
                String content = response.getChoices().get(0).getMessage().getContent();
                logger.info("Successfully received response from ChatGPT");
                return content;
            } else {
                throw new RuntimeException("No response from ChatGPT - empty response");
            }
        } catch (WebClientResponseException e) {
            logger.error("WebClient error - Status: {}, Body: {}", e.getStatusCode(), e.getResponseBodyAsString());
            throw new RuntimeException("ChatGPT API Error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
        } catch (Exception e) {
            logger.error("Unexpected error calling ChatGPT API", e);
            throw new RuntimeException("Error calling ChatGPT API: " + e.getMessage());
        }
    }

    private StockAnalysisResponse parseResponse(String companyName, String chatGPTResponse) {
        String latestNews = "";
        String verdict = "";
        String reason = "";

        try {
            String[] lines = chatGPTResponse.split("\n");
            StringBuilder currentSection = new StringBuilder();
            String currentSectionType = "";

            for (String line : lines) {
                line = line.trim();

                if (line.startsWith("LATEST_NEWS:")) {
                    currentSectionType = "NEWS";
                    currentSection = new StringBuilder();
                    currentSection.append(line.substring("LATEST_NEWS:".length()).trim());
                } else if (line.startsWith("VERDICT:")) {
                    if ("NEWS".equals(currentSectionType)) {
                        latestNews = currentSection.toString().trim();
                    }
                    currentSectionType = "VERDICT";
                    currentSection = new StringBuilder();
                    currentSection.append(line.substring("VERDICT:".length()).trim());
                } else if (line.startsWith("REASON:")) {
                    if ("VERDICT".equals(currentSectionType)) {
                        verdict = currentSection.toString().trim();
                    }
                    currentSectionType = "REASON";
                    currentSection = new StringBuilder();
                    currentSection.append(line.substring("REASON:".length()).trim());
                } else if (!line.isEmpty() && !currentSectionType.isEmpty()) {
                    if (currentSection.length() > 0) {
                        currentSection.append(" ");
                    }
                    currentSection.append(line);
                }
            }

            if ("REASON".equals(currentSectionType)) {
                reason = currentSection.toString().trim();
            }

            // Fallback parsing if structured format is not followed
            if (latestNews.isEmpty() || verdict.isEmpty() || reason.isEmpty()) {
                return parseUnstructuredResponse(companyName, chatGPTResponse);
            }

        } catch (Exception e) {
            logger.warn("Error parsing structured response, using fallback", e);
            return parseUnstructuredResponse(companyName, chatGPTResponse);
        }

        return new StockAnalysisResponse(
            companyName,
            verdict,
            reason,
            latestNews,
            LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }

    private StockAnalysisResponse parseUnstructuredResponse(String companyName, String response) {
        // Check if the response indicates invalid stock first
        String upperResponse = response.toUpperCase();

        // Check for invalid stock indicators
        if (upperResponse.contains("NOT AN ACTUAL STOCK") ||
            upperResponse.contains("NOT A VALID STOCK") ||
            upperResponse.contains("PLEASE ENTER A VALID STOCK") ||
            upperResponse.contains("NOT A STOCK") ||
            upperResponse.contains("INVALID STOCK")) {
            return new StockAnalysisResponse(
                companyName,
                "N/A",
                "The input provided is not a valid stock symbol or company name",
                "Not a valid stock symbol",
                LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
            );
        }

        // Fallback: extract verdict from response for valid stocks
        String verdict = "HOLD"; // default

        if (upperResponse.contains("BUY") && !upperResponse.contains("DON'T BUY")) {
            verdict = "BUY";
        } else if (upperResponse.contains("SELL")) {
            verdict = "SELL";
        }

        return new StockAnalysisResponse(
            companyName,
            verdict,
            response, // Use full response as reason
            response, // Use full response as news
            LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }

    private StockAnalysisResponse createFallbackResponse(String companyName, String errorMessage) {
        return new StockAnalysisResponse(
            companyName,
            "ERROR",
            "Unable to analyze stock due to technical issues: " + errorMessage,
            "Latest news unavailable due to API connection issues",
            LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }
}