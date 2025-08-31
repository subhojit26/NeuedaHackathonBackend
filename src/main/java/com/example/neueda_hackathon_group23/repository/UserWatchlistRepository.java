package com.example.neueda_hackathon_group23.repository;

import com.example.neueda_hackathon_group23.model.UserWatchlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserWatchlistRepository extends JpaRepository<UserWatchlist, Long> {

    List<UserWatchlist> findAll();

    Optional<UserWatchlist> findByNameOfStock(String nameOfStock);

    void deleteByNameOfStock(String nameOfStock);

    boolean existsByNameOfStock(String nameOfStock);
}
