package com.example.neueda_hackathon_group23.controller;

import com.example.neueda_hackathon_group23.dto.WatchlistRequest;
import com.example.neueda_hackathon_group23.service.StockService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StockController.class) // Change to your controller class name
class AddToWatchlistTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StockService stockService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void addToWatchlist_success() throws Exception {
        // Arrange
        Mockito.when(stockService.addToWatchlist(any(WatchlistRequest.class)))
                .thenReturn("Stock added successfully to watchlist");

        WatchlistRequest request = new WatchlistRequest("AAPL");

        // Act & Assert
        mockMvc.perform(post("/stockIT/addToWatchlist")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("Stock added successfully to watchlist"));
    }

    @Test
    void addToWatchlist_failure() throws Exception {
        // Arrange
        Mockito.when(stockService.addToWatchlist(any(WatchlistRequest.class)))
                .thenReturn("Stock already exists in watchlist");

        WatchlistRequest request = new WatchlistRequest("AAPL");

        // Act & Assert
        mockMvc.perform(post("/stockIT/addToWatchlist")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Stock already exists in watchlist"));
    }

    @Test
    void addToWatchlist_internalError() throws Exception {
        // Arrange
        Mockito.when(stockService.addToWatchlist(any(WatchlistRequest.class)))
                .thenThrow(new RuntimeException("Unexpected error"));

        WatchlistRequest request = new WatchlistRequest("AAPL");

        // Act & Assert
        mockMvc.perform(post("/stockIT/addToWatchlist")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("Error processing request"));
    }
}
