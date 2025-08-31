package com.example.neueda_hackathon_group23.controller;

import com.example.neueda_hackathon_group23.dto.StockDTO;
import com.example.neueda_hackathon_group23.service.StockService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetByNameTest {

    @Mock
    private StockService stockService;

    @InjectMocks
    private StockController stockController;

    @Test
    void testGetStock_found() {
        StockDTO stockDTO = new StockDTO(
            1L,
            "TCS",
            3000L,
            BigDecimal.valueOf(100),
            BigDecimal.valueOf(110),
            BigDecimal.valueOf(105),
            false,
            "TATA company is very good"
        );

        when(stockService.getStockByName("TCS")).thenReturn(Optional.of(stockDTO));

        ResponseEntity<StockDTO> response = stockController.getStockByName("TCS");

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("TCS", response.getBody().getNameOfStock());
    }

    @Test
    void testGetStock_invalidInput() {
        // Assuming controller handles empty input and returns 400 directly without calling service
        ResponseEntity<?> response = stockController.getStockByName("");

        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testGetStock_notFound() {
        // Return Optional.empty() instead of null for better Optional usage
        when(stockService.getStockByName("XYZ")).thenReturn(Optional.empty());

        ResponseEntity<?> response = stockController.getStockByName("XYZ");

        assertEquals(404, response.getStatusCodeValue());
    }
}
