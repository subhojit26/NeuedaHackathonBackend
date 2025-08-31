package com.example.neueda_hackathon_group23.dto;

import com.example.neueda_hackathon_group23.model.UserPortfolio;

import java.math.BigDecimal;
import java.time.LocalDate;

public class UserPortfolioDTO {
//    private Long id;
    private String name;
    private String email;

    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    private String stockName;
    private BigDecimal priceAtWhichHeGot;
    private Integer holdingPeriod;
    private LocalDate date;
    private Long quantity;

    // Constructors
    public UserPortfolioDTO() {}

    public UserPortfolioDTO(UserPortfolio up) {
//        this.id = id;
        this.name = up.getId().getName();
        this.stockName = up.getId().getStockName();
        this.priceAtWhichHeGot = priceAtWhichHeGot;
        this.holdingPeriod = holdingPeriod;
        this.date = date;
        this.quantity = quantity;
    }

    // Getters and Setters
//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

//    public String getNameOfStock() { return nameOfStock; }
//    public void setNameOfStock(String nameOfStock) { this.nameOfStock = nameOfStock; }

    public BigDecimal getPriceAtWhichHeGot() { return priceAtWhichHeGot; }
    public void setPriceAtWhichHeGot(BigDecimal priceAtWhichHeGot) { this.priceAtWhichHeGot = priceAtWhichHeGot; }

    public Integer getHoldingPeriod() { return holdingPeriod; }
    public void setHoldingPeriod(Integer holdingPeriod) { this.holdingPeriod = holdingPeriod; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Long getQuantity() { return quantity; }
    public void setQuantity(Long quantity) { this.quantity = quantity; }
}