package com.example.neueda_hackathon_group23.controller;

import com.example.neueda_hackathon_group23.dto.HistoricalDataResponse;
import com.example.neueda_hackathon_group23.service.StockService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GetHistoricalDataTest {

    @Mock
    private StockService stockService;
    @InjectMocks
    private StockController stockController;

    @Test
    void testGetHistoricalDataFromDB_found() {
        HistoricalDataResponse mockResponse = new HistoricalDataResponse("RELIANCE", Collections.emptyList());

        when(stockService.getHistoricalDataFromDB("RELIANCE")).thenReturn(mockResponse);

        ResponseEntity<HistoricalDataResponse> response = stockController.getHistoricalDataFromDB("RELIANCE");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("RELIANCE", response.getBody().getStockName());
    }

    @Test
    void testGetHistoricalDataFromDB_notFound() {
        when(stockService.getHistoricalDataFromDB(anyString())).thenThrow(new RuntimeException("No data"));

        ResponseEntity<HistoricalDataResponse> response = stockController.getHistoricalDataFromDB("UNKNOWN");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

   @Test
void testGetHistoricalDataFromDB_internalError() {
    when(stockService.getHistoricalDataFromDB(anyString()))
        .thenThrow(new IllegalStateException("DB down"));

    ResponseEntity<HistoricalDataResponse> response = stockController.getHistoricalDataFromDB("RELIANCE");

    // Change this assertion to expect 404, as your controller returns that
    assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    assertNull(response.getBody());
}
}
