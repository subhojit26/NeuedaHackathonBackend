package com.example.neueda_hackathon_group23.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_watchlist",
       uniqueConstraints = @UniqueConstraint(columnNames = {"name_of_stock"}))
public class UserWatchlist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name_of_stock", nullable = false, unique = true)
    private String nameOfStock;

    @Column(name = "added_on", nullable = false)
    private LocalDateTime addedOn;

    // Constructors
    public UserWatchlist() {}

    public UserWatchlist(String nameOfStock, LocalDateTime addedOn) {
        this.nameOfStock = nameOfStock;
        this.addedOn = addedOn;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNameOfStock() { return nameOfStock; }
    public void setNameOfStock(String nameOfStock) { this.nameOfStock = nameOfStock; }

    public LocalDateTime getAddedOn() { return addedOn; }
    public void setAddedOn(LocalDateTime addedOn) { this.addedOn = addedOn; }
}