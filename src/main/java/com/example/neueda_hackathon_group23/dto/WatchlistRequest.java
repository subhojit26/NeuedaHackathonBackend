package com.example.neueda_hackathon_group23.dto;

public class WatchlistRequest {
    private String stockName;

    // Constructors
    public WatchlistRequest() {}

    public WatchlistRequest(String stockName) {
        this.stockName = stockName;
    }

    // Getters and Setters
    public String getStockName() { return stockName; }
    public void setStockName(String stockName) { this.stockName = stockName; }
}