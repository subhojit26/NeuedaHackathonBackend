package com.example.neueda_hackathon_group23.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "stock_prices")
public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "stock_name", nullable = false)
    private String nameOfStock;

    @Column(nullable = false)
    private Long volume;

    @Column(name = "open_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal openPrice;

    @Column(name = "close_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal closePrice;

    @Column(name = "current_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal currentPrice;

    @Column(nullable = false)
    private Boolean watchlisted = false;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    // Constructors
    public Stock() {}

    public Stock(String nameOfStock, Long volume, BigDecimal openPrice, BigDecimal closePrice,
                BigDecimal currentPrice, String description) {
        this.nameOfStock = nameOfStock;
        this.volume = volume;
        this.openPrice = openPrice;
        this.closePrice = closePrice;
        this.currentPrice = currentPrice;
        this.watchlisted = false;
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

