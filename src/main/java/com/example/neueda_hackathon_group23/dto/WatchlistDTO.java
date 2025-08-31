package com.example.neueda_hackathon_group23.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class WatchlistDTO {
    private Long id;
    private String nameOfStock;
    private LocalDateTime addedOn;
    private BigDecimal currentPrice; // From Stock entity
    private BigDecimal openPrice;    // From Stock entity
    private BigDecimal closePrice;   // From Stock entity
    private Long availableVolume;    // From Stock entity

    // Constructors
    public WatchlistDTO() {}

    public WatchlistDTO(Long id, String nameOfStock, LocalDateTime addedOn,
                       BigDecimal currentPrice, BigDecimal openPrice, BigDecimal closePrice, Long availableVolume) {
        this.id = id;
        this.nameOfStock = nameOfStock;
        this.addedOn = addedOn;
        this.currentPrice = currentPrice;
        this.openPrice = openPrice;
        this.closePrice = closePrice;
        this.availableVolume = availableVolume;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNameOfStock() { return nameOfStock; }
    public void setNameOfStock(String nameOfStock) { this.nameOfStock = nameOfStock; }

    public LocalDateTime getAddedOn() { return addedOn; }
    public void setAddedOn(LocalDateTime addedOn) { this.addedOn = addedOn; }

    public BigDecimal getCurrentPrice() { return currentPrice; }
    public void setCurrentPrice(BigDecimal currentPrice) { this.currentPrice = currentPrice; }

    public BigDecimal getOpenPrice() { return openPrice; }
    public void setOpenPrice(BigDecimal openPrice) { this.openPrice = openPrice; }

    public BigDecimal getClosePrice() { return closePrice; }
    public void setClosePrice(BigDecimal closePrice) { this.closePrice = closePrice; }

    public Long getAvailableVolume() { return availableVolume; }
    public void setAvailableVolume(Long availableVolume) { this.availableVolume = availableVolume; }
}