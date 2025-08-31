package com.example.neueda_hackathon_group23;

import com.example.neueda_hackathon_group23.service.StockService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class NeuedaHackathonGroup23ApplicationTests {

    @Autowired
    private StockService stockService;

    @Test
    void contextLoads() {
        assertNotNull(stockService, "StockService should be loaded in the context");
    }
}
