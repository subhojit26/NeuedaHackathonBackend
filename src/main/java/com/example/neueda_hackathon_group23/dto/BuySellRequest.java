package com.example.neueda_hackathon_group23.dto;

public class BuySellRequest {
    private String name;
    private String stockName;
    private Long quantity;

    public BuySellRequest() {}

    public BuySellRequest(String username, String stockName, long quantity) {
        this.name = username;
        this.stockName = stockName;
        this.quantity =  quantity;
    }

    public String getUsername() {
        return name;
    }

    public void setUsername(String username) {
        this.name = username;
    }

    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setQuantity(long quantity) {
        this.quantity = quantity;
    }
}

