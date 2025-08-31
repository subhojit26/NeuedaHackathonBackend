package com.example.neueda_hackathon_group23.dto;

import java.util.List;

public class SearchResponse {
    private List<StockDTO> stocks;
    private int totalResults;
    private String searchTerm;

    public SearchResponse() {}

    public SearchResponse(List<StockDTO> stocks, String searchTerm) {
        this.stocks = stocks;
        this.totalResults = stocks != null ? stocks.size() : 0;
        this.searchTerm = searchTerm;
    }

    // Getters and Setters
    public List<StockDTO> getStocks() { return stocks; }
    public void setStocks(List<StockDTO> stocks) { this.stocks = stocks; }

    public int getTotalResults() { return totalResults; }
    public void setTotalResults(int totalResults) { this.totalResults = totalResults; }

    public String getSearchTerm() { return searchTerm; }
    public void setSearchTerm(String searchTerm) { this.searchTerm = searchTerm; }
}