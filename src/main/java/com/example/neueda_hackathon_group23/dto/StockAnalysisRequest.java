package com.example.neueda_hackathon_group23.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class StockAnalysisRequest {
    @NotBlank(message = "Company name is required")
    private String companyName;

    public StockAnalysisRequest() {}

    public StockAnalysisRequest(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
}