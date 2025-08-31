package com.example.neueda_hackathon_group23.model;


import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class UserPortfolioId implements Serializable {
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String name;

    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    private String stockName;

    // default constructor
    public UserPortfolioId() {}

    public UserPortfolioId(String name, String stockName) {
        this.name = name;
        this.stockName = stockName;
    }

    // getters, setters, equals, hashCode
}
