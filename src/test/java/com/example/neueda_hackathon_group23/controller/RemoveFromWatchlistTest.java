package com.example.neueda_hackathon_group23.controller;

import com.example.neueda_hackathon_group23.dto.WatchlistRequest;
import com.example.neueda_hackathon_group23.service.StockService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RemoveFromWatchlistTest {

    @InjectMocks
    private StockController stockController;

    @Mock
    private StockService stockService;

   @Test
void testRemoveFromWatchlist_Success() {
    WatchlistRequest request = new WatchlistRequest("TestStock");

    when(stockService.removeFromWatchlist(request))
            .thenReturn("Stock removed from watchlist successfully");

    ResponseEntity<String> response = stockController.removeFromWatchlist(request);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals("Stock removed from watchlist successfully", response.getBody());
}

@Test
void testRemoveFromWatchlist_NotFound() {
    WatchlistRequest request = new WatchlistRequest("TestStock");

    when(stockService.removeFromWatchlist(request))
            .thenReturn("Stock not found");

    ResponseEntity<String> response = stockController.removeFromWatchlist(request);

    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    assertEquals("Stock not found", response.getBody());
}

@Test
void testRemoveFromWatchlist_NotInWatchlist() {
    WatchlistRequest request = new WatchlistRequest("TestStock");

    when(stockService.removeFromWatchlist(request))
            .thenReturn("Stock not found in watchlist");

    ResponseEntity<String> response = stockController.removeFromWatchlist(request);

    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    assertEquals("Stock not found in watchlist", response.getBody());
}

@Test
void testRemoveFromWatchlist_InternalServerError() {
    WatchlistRequest request = new WatchlistRequest("TestStock");

    when(stockService.removeFromWatchlist(request))
            .thenThrow(new RuntimeException("Database error"));

    ResponseEntity<String> response = stockController.removeFromWatchlist(request);

    assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    assertEquals("Error processing request", response.getBody());
}
}
