package com.example.neueda_hackathon_group23.dto;

import java.util.List;

public class HistoricalDataResponse {
    private String stockName;
    private List<HistoricalDataDTO> historicalData;
    private int totalDays;
    private String source;

    // Constructors
    public HistoricalDataResponse() {}

    public HistoricalDataResponse(String stockName, List<HistoricalDataDTO> historicalData) {
        this.stockName = stockName;
        this.historicalData = historicalData;
        this.totalDays = historicalData != null ? historicalData.size() : 0;
        this.source = "Database";
    }

    // Getters and Setters
    public String getStockName() { return stockName; }
    public void setStockName(String stockName) { this.stockName = stockName; }

    public List<HistoricalDataDTO> getHistoricalData() { return historicalData; }
    public void setHistoricalData(List<HistoricalDataDTO> historicalData) {
        this.historicalData = historicalData;
        this.totalDays = historicalData != null ? historicalData.size() : 0;
    }

    public int getTotalDays() { return totalDays; }
    public void setTotalDays(int totalDays) { this.totalDays = totalDays; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
}