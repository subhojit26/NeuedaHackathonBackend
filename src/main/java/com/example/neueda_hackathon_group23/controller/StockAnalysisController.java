package com.example.neueda_hackathon_group23.controller;

import com.example.neueda_hackathon_group23.dto.StockAnalysisRequest;
import com.example.neueda_hackathon_group23.dto.StockAnalysisResponse;
import com.example.neueda_hackathon_group23.service.StockAnalysisService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/stockIT/analysis")
@CrossOrigin(origins = "*")
public class StockAnalysisController {

    @Autowired
    private StockAnalysisService stockAnalysisService;

    @GetMapping("/{companyName}")
    public CompletableFuture<ResponseEntity<?>> analyzeStockByName(
            @PathVariable String companyName) {

        return stockAnalysisService.analyzeStock(companyName)
            .thenApply(response -> {
                if (response == null) {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No stock found for company: " + companyName);
                }
                return ResponseEntity.ok(response);
            })
            .exceptionally(ex -> {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Error: " + ex.getMessage());
            });
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Stock Analysis API is running");
    }
}
