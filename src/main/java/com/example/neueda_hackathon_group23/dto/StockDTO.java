package com.example.neueda_hackathon_group23.dto;

import java.math.BigDecimal;

public class StockDTO {
    private Long id;
    private String nameOfStock;
    private Long volume;
    private BigDecimal openPrice;
    private BigDecimal closePrice;
    private BigDecimal currentPrice;
    private Boolean watchlisted;
    private String description;

    // Constructors
    public StockDTO() {}

    public StockDTO(Long id, String nameOfStock, Long volume, BigDecimal openPrice,
                   BigDecimal closePrice, BigDecimal currentPrice, Boolean watchlisted, String description) {
        this.id = id;
        this.nameOfStock = nameOfStock;
        this.volume = volume;
        this.openPrice = openPrice;
        this.closePrice = closePrice;
        this.currentPrice = currentPrice;
        this.watchlisted = watchlisted;
        this.description = description;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNameOfStock() { return nameOfStock; }
    public void setNameOfStock(String nameOfStock) { this.nameOfStock = nameOfStock; }

    public Long getVolume() { return volume; }
    public void setVolume(Long volume) { this.volume = volume; }

    public BigDecimal getOpenPrice() { return openPrice; }
    public void setOpenPrice(BigDecimal openPrice) { this.openPrice = openPrice; }

    public BigDecimal getClosePrice() { return closePrice; }
    public void setClosePrice(BigDecimal closePrice) { this.closePrice = closePrice; }

    public BigDecimal getCurrentPrice() { return currentPrice; }
    public void setCurrentPrice(BigDecimal currentPrice) { this.currentPrice = currentPrice; }

    public Boolean getWatchlisted() { return watchlisted; }
    public void setWatchlisted(Boolean watchlisted) { this.watchlisted = watchlisted; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
