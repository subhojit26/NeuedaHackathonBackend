package com.example.neueda_hackathon_group23.dto;

public class StockAnalysisResponse {
    private String companyName;
    private String verdict;
    private String reason;
    private String latestNews;
    private String timestamp;

    public StockAnalysisResponse() {}

    public StockAnalysisResponse(String companyName, String verdict, String reason, String latestNews, String timestamp) {
        this.companyName = companyName;
        this.verdict = verdict;
        this.reason = reason;
        this.latestNews = latestNews;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getVerdict() { return verdict; }
    public void setVerdict(String verdict) { this.verdict = verdict; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getLatestNews() { return latestNews; }
    public void setLatestNews(String latestNews) { this.latestNews = latestNews; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
