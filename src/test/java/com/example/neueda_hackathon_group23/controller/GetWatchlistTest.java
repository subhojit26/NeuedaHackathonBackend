package com.example.neueda_hackathon_group23.controller;

import com.example.neueda_hackathon_group23.dto.WatchlistDTO;
import com.example.neueda_hackathon_group23.service.StockService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class GetWatchlistTest {

    @Mock
    private StockService stockService;

    @InjectMocks
    private StockController stockController;

    public GetWatchlistTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetUserWatchlist_Success() {
        // Arrange
        WatchlistDTO dto1 = new WatchlistDTO(
                1L, "Reliance", LocalDateTime.now(),
                BigDecimal.valueOf(2500.50), BigDecimal.valueOf(2450.00),
                BigDecimal.valueOf(2480.00), 1000L
        );

        WatchlistDTO dto2 = new WatchlistDTO(
                2L, "TCS", LocalDateTime.now(),
                BigDecimal.valueOf(3500.00), BigDecimal.valueOf(3450.00),
                BigDecimal.valueOf(3480.00), 2000L
        );

        List<WatchlistDTO> mockWatchlist = Arrays.asList(dto1, dto2);

        when(stockService.getUserWatchlist("aarav.sharma@example.com"))
                .thenReturn(mockWatchlist);

        // Act
        ResponseEntity<List<WatchlistDTO>> response = stockController.getUserWatchlist();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        assertEquals("Reliance", response.getBody().get(0).getNameOfStock());
    }

    @Test
    public void testGetUserWatchlist_Exception() {
        // Arrange
        when(stockService.getUserWatchlist("aarav.sharma@example.com"))
                .thenThrow(new RuntimeException("DB error"));

        // Act
        ResponseEntity<List<WatchlistDTO>> response = stockController.getUserWatchlist();

        // Assert
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }
}
