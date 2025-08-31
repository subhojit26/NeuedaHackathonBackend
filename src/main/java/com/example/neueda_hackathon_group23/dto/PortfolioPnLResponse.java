package com.example.neueda_hackathon_group23.dto;

import java.math.BigDecimal;
import java.util.List;

public class PortfolioPnLResponse {
    private String user;
    private BigDecimal overallPnL;

    public List<StockPnL> getDetails() {
        return details;
    }

    public void setDetails(List<StockPnL> details) {
        this.details = details;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getOverallPnL() {
        return overallPnL;
    }

    public void setOverallPnL(BigDecimal overallPnL) {
        this.overallPnL = overallPnL;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    private String status;
    private List<StockPnL> details;

    public PortfolioPnLResponse(String user, BigDecimal overallPnL, String status, List<StockPnL> details) {
        this.user = user;
        this.overallPnL = overallPnL;
        this.status = status;
        this.details = details;
    }
    }
