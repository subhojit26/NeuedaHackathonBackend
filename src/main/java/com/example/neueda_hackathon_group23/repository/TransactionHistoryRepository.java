package com.example.neueda_hackathon_group23.repository;

import com.example.neueda_hackathon_group23.model.TransactionHistory;
import com.example.neueda_hackathon_group23.model.UserPortfolio;
import com.example.neueda_hackathon_group23.model.UserPortfolioId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, UserPortfolioId> {
//    Optional<UserPortfolio> findByIdNameAndIdStockName(String name, String nameOfStock);


}
