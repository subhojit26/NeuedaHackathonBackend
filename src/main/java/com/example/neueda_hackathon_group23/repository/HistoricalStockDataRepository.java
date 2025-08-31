package com.example.neueda_hackathon_group23.repository;

import com.example.neueda_hackathon_group23.model.HistoricalStockData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface HistoricalStockDataRepository extends JpaRepository<HistoricalStockData, Long> {

    // Get last 30 days data for a specific stock
    @Query("SELECT h FROM HistoricalStockData h WHERE h.stockName = :stockName " +
           "AND h.priceDate >= :startDate ORDER BY h.priceDate DESC")
    List<HistoricalStockData> findLast30DaysData(@Param("stockName") String stockName,
                                                  @Param("startDate") LocalDate startDate);

    // Alternative method using stock name and date range
    List<HistoricalStockData> findByStockNameAndPriceDateGreaterThanEqualOrderByPriceDateDesc(
            String stockName, LocalDate startDate);

    // Get all historical data for a stock (if needed)
    List<HistoricalStockData> findByStockNameOrderByPriceDateDesc(String stockName);
}
