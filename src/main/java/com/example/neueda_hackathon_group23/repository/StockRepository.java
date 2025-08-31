package com.example.neueda_hackathon_group23.repository;

import com.example.neueda_hackathon_group23.dto.StockDTO;
import com.example.neueda_hackathon_group23.model.Stock;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {

    Optional<Stock> findByNameOfStock(String nameOfStock);
    List<Stock> findByWatchlisted(Boolean watchlisted);
     List<Stock> findByNameOfStockContainingIgnoreCase(String nameOfStock);

    @Query("SELECT s FROM Stock s WHERE LOWER(s.nameOfStock) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Stock> searchStocksByName(@Param("searchTerm") String searchTerm);

    Optional<Stock> findByNameOfStockIgnoreCase(String nameOfStock);
}

