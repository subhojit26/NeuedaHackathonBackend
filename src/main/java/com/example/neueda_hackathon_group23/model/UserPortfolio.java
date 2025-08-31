package com.example.neueda_hackathon_group23.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_portfolio")
public class UserPortfolio {
    public UserPortfolio(String user, String stockName) {
    }
    public UserPortfolioId getId() {
        return id;
    }

    @EmbeddedId
    private UserPortfolioId id; //PRIMARY KEY

    public void setId(UserPortfolioId id) {
        this.id = id;
    }
    @Column(nullable = false)
    private String email;

    @Column(name = "price_of_purchase", nullable = false, precision = 10, scale = 2)
    private BigDecimal priceAtWhichHeGot;

    @Column(name = "holding_period_in_days")
    private Integer holdingPeriod;

    @Column(name = "purchase_date",nullable = false)
    private LocalDate dateOfBuy;

    @Column(name="quantity",nullable = false)
    private Long quantity;

    public Boolean getWatchlist() {
        return watchlist;
    }

    public void setWatchlist(Boolean watchlist) {
        this.watchlist = watchlist;
    }

    @Column(name="watchlist",nullable = false)
    private Boolean watchlist = false;

    // Constructors
    public UserPortfolio() {}

    // Constructor
    public UserPortfolio(String name, String email, String nameOfStock, BigDecimal priceAtWhichHeGot,int holdingPeriod,
                         LocalDate date, Long quantity) {

        this.id = new UserPortfolioId(name, nameOfStock);
        this.email = email;
        this.priceAtWhichHeGot = priceAtWhichHeGot;
        this.holdingPeriod=holdingPeriod;
        this.dateOfBuy = date;
        this.quantity = quantity;
    }


    // Getters and Setters


    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

  public BigDecimal getPriceAtWhichHeGot() { return priceAtWhichHeGot; }
    public void setPriceAtWhichHeGot(BigDecimal priceAtWhichHeGot) { this.priceAtWhichHeGot = priceAtWhichHeGot; }

    public Integer getHoldingPeriod() { return holdingPeriod; }
    public void setHoldingPeriod(Integer holdingPeriod) { this.holdingPeriod = holdingPeriod; }

    public LocalDate getDate() { return dateOfBuy; }
    public void setDate(LocalDate date) { this.dateOfBuy = date; }

    public Long getQuantity() { return quantity; }
    public void setQuantity(Long quantity) { this.quantity = quantity; }

}

