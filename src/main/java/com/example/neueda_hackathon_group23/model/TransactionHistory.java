package com.example.neueda_hackathon_group23.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "transaction_history")
public class TransactionHistory {
    @EmbeddedId
    private UserPortfolioId id; //PRIMARY KEY
    @Column(nullable = false)
    private String email;

    public TransactionHistory() {
    }

    @Column(name = "price_of_purchase", nullable = false, precision = 10, scale = 2)
    private BigDecimal priceAtWhichHeGot;

    @Column(name = "holding_period_in_days")
    private Integer holdingPeriod;

    public TransactionHistory(UserPortfolioId id) {
        this.id = id;
    }

    public UserPortfolioId getId() {
        return id;
    }

    public void setId(UserPortfolioId id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BigDecimal getPriceAtWhichHeGot() {
        return priceAtWhichHeGot;
    }

    public void setPriceAtWhichHeGot(BigDecimal priceAtWhichHeGot) {
        this.priceAtWhichHeGot = priceAtWhichHeGot;
    }

    public Integer getHoldingPeriod() {
        return holdingPeriod;
    }

    public void setHoldingPeriod(Integer holdingPeriod) {
        this.holdingPeriod = holdingPeriod;
    }

    public LocalDate getDateOfBuy() {
        return dateOfBuy;
    }

    public void setDateOfBuy(LocalDate dateOfBuy) {
        this.dateOfBuy = dateOfBuy;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }

    public Boolean getWatchlist() {
        return watchlist;
    }

    public void setWatchlist(Boolean watchlist) {
        this.watchlist = watchlist;
    }

    @Column(name = "purchase_date",nullable = false)
    private LocalDate dateOfBuy;

    @Column(name="quantity",nullable = false)
    private Long quantity;
    @Column(name="watchlist",nullable = false)
    private Boolean watchlist = false;

}
