package com.example.neueda_hackathon_group23.controller;

import com.example.neueda_hackathon_group23.model.Stock;
import com.example.neueda_hackathon_group23.model.TransactionHistory;
import com.example.neueda_hackathon_group23.model.UserPortfolio;
import com.example.neueda_hackathon_group23.model.UserPortfolioId;
import com.example.neueda_hackathon_group23.repository.StockRepository;
import com.example.neueda_hackathon_group23.repository.TransactionHistoryRepository;
import com.example.neueda_hackathon_group23.repository.UserPortfolioRepository;
import com.example.neueda_hackathon_group23.service.StockService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class StockServiceTest {

    @Mock
    private StockRepository stockRepository;
    @Mock
    private TransactionHistoryRepository transactionRepository;
    @Mock
    private UserPortfolioRepository portfolioRepository;
    private UserPortfolio samplePortfolio;

    @InjectMocks
    private StockService stockService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        samplePortfolio = new UserPortfolio();
        samplePortfolio.setId(new UserPortfolioId("user1", "AAPL"));
        samplePortfolio.setEmail("user1@example.com");
        samplePortfolio.setPriceAtWhichHeGot(BigDecimal.valueOf(120.0));
        samplePortfolio.setHoldingPeriod(1);
        samplePortfolio.setDate(LocalDate.of(2024, 8, 1));
        samplePortfolio.setQuantity(10L);
        samplePortfolio.setWatchlist(false);
    }

    @Test
    void buyStock_NewStockInPortfolio_ShouldCreateNewEntry() {
        // Arrange
        String user = "testUser";
        String stockName = "AAPL";
        long quantity = 5L;

        Stock stock = new Stock();
        stock.setNameOfStock(stockName);
        stock.setVolume(10L);
        stock.setCurrentPrice(BigDecimal.valueOf(150.0));

        when(stockRepository.findByNameOfStock(stockName)).thenReturn(Optional.of(stock));
        when(portfolioRepository.findByIdNameAndIdStockName(user, stockName)).thenReturn(Optional.empty());

        // Act
        stockService.buyStock(user, stockName, quantity);

        // Assert
        verify(portfolioRepository, times(1)).save(any(UserPortfolio.class));
        verify(stockRepository, times(1)).save(stock);
        assertEquals(5L, stock.getVolume()); // volume reduced
    }

    @Test
    void buyStock_ExistingStockInPortfolio_ShouldIncreaseQuantity() {
        // Arrange
        String user = "testUser";
        String stockName = "AAPL";
        long quantity = 3L;

        Stock stock = new Stock();
        stock.setNameOfStock(stockName);
        stock.setVolume(10L);
        stock.setCurrentPrice(BigDecimal.valueOf(150.0));

        UserPortfolio existingPortfolio = new UserPortfolio(
                user, user, stockName, BigDecimal.valueOf(150.0), 1, LocalDate.now().minusDays(5), 2L
        );

        when(stockRepository.findByNameOfStock(stockName)).thenReturn(Optional.of(stock));
        when(portfolioRepository.findByIdNameAndIdStockName(user, stockName)).thenReturn(Optional.of(existingPortfolio));

        // Act
        stockService.buyStock(user, stockName, quantity);

        // Assert
        assertEquals(5L, existingPortfolio.getQuantity()); // quantity updated
        verify(portfolioRepository, times(1)).save(existingPortfolio);
        verify(stockRepository, times(1)).save(stock);
    }

    @Test
    void buyStock_NotEnoughStock_ShouldThrowException() {
        // Arrange
        String user = "testUser";
        String stockName = "AAPL";
        long quantity = 15L;

        Stock stock = new Stock();
        stock.setNameOfStock(stockName);
        stock.setVolume(10L);

        when(stockRepository.findByNameOfStock(stockName)).thenReturn(Optional.of(stock));

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> stockService.buyStock(user, stockName, quantity));
        assertEquals("Not enough stock available", ex.getMessage());
        verify(portfolioRepository, never()).save(any());
    }

    @Test
    void buyStock_StockNotFound_ShouldThrowException() {
        // Arrange
        String user = "testUser";
        String stockName = "AAPL";

        when(stockRepository.findByNameOfStock(stockName)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> stockService.buyStock(user, stockName, 5L));
        assertEquals("Stock not found", ex.getMessage());
        verify(portfolioRepository, never()).save(any());
    }

    @Test
    void testSellStock_NotEnoughQuantity_ThrowsException() {
        when(portfolioRepository.findByIdNameAndIdStockName("user1", "AAPL"))
                .thenReturn(Optional.of(samplePortfolio));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            stockService.sellStock("user1", "AAPL", 20);
        });

        assertEquals("Not enough stock to sell.", ex.getMessage());
        verifyNoInteractions(transactionRepository);
    }

    @Test
    void testSellStock_ExactQuantity_RemovesFromPortfolioAndSavesTransaction() {
        when(portfolioRepository.findByIdNameAndIdStockName("user1", "AAPL"))
                .thenReturn(Optional.of(samplePortfolio));

        stockService.sellStock("user1", "AAPL", 10);

        verify(portfolioRepository).delete(samplePortfolio);
        verify(transactionRepository).save(any(TransactionHistory.class));
        verify(portfolioRepository, never()).save(any());
    }

    @Test
    void testSellStock_PartialQuantity_UpdatesPortfolio() {
        when(portfolioRepository.findByIdNameAndIdStockName("user1", "AAPL"))
                .thenReturn(Optional.of(samplePortfolio));

        stockService.sellStock("user1", "AAPL", 4);

        assertEquals(6L, samplePortfolio.getQuantity());
        verify(portfolioRepository).save(samplePortfolio);
        verify(transactionRepository, never()).save(any());
    }

    @Test
    void testSellStock_StockNotFound_ThrowsException() {
        when(portfolioRepository.findByIdNameAndIdStockName("user1", "AAPL"))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            stockService.sellStock("user1", "AAPL", 5);
        });

        verifyNoInteractions(transactionRepository);
    }
}
