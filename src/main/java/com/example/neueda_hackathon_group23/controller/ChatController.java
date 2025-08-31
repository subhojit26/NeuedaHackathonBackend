package com.example.neueda_hackathon_group23.controller;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/chat")
@CrossOrigin(origins = "http://localhost:5173")
    public class ChatController {
    @Value("${openai.api.key}")
    private String OPENAI_API_KEY;
        private final RestTemplate restTemplate = new RestTemplate();

    HttpClient client = HttpClient.newHttpClient();

    @PostMapping("/chatBot/openai")
    public String chatBotOpenai(@RequestBody String prompt) throws IOException, InterruptedException {

        HttpClient client = HttpClient.newHttpClient();

        String jsonBody = """
        {
          "model": "gpt-4o-mini",
          "messages": [
            {"role": "system", "content": "You are an experienced financial advisor specializing in stock trading, risk management, and long-term investment strategies"},
            {"role": "user", "content": "%s"}
          ]
        }
    """.formatted(prompt.replace("\"", "\\\""));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.openai.com/v1/chat/completions"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + OPENAI_API_KEY)
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }
}

