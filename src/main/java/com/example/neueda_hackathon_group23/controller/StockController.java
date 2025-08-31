package com.example.neueda_hackathon_group23.controller;

import com.example.neueda_hackathon_group23.dto.*;
import com.example.neueda_hackathon_group23.model.TransactionHistory;
import com.example.neueda_hackathon_group23.model.UserPortfolio;
import com.example.neueda_hackathon_group23.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/stockIT")
@CrossOrigin(origins = "*")
public class StockController {

    @Autowired
    private StockService stockService; //controllers have the endpoints which operate via services//via repo via model stock// it has table name etc

    @GetMapping("/{user}/myStocks")
    public ResponseEntity<List<UserPortfolio>> getUserPortfolio(@PathVariable String user) {
        try {
            List<UserPortfolio> portfolio = stockService.getUserPortfolio_(user);
            return new ResponseEntity<>(portfolio, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/myWatchlist")
    public ResponseEntity<List<WatchlistDTO>> getUserWatchlist() {
        try {
            List<WatchlistDTO> watchlist = stockService.getUserWatchlist("aarav.sharma@example.com");
            return new ResponseEntity<>(watchlist, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/addToWatchlist")
    public ResponseEntity<String> addToWatchlist(@RequestBody WatchlistRequest request) {
        try {
            String result = stockService.addToWatchlist(request);
            if (result.contains("successfully")) {
                return new ResponseEntity<>(result, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Error processing request", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/deleteFromWatchlist")
    public ResponseEntity<String> removeFromWatchlist(@RequestBody WatchlistRequest request) {
        try {
            String result = stockService.removeFromWatchlist(request);
            if (result.contains("successfully")) {
                return new ResponseEntity<>(result, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Error processing request", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


//either use path variable or req body
    @PostMapping("/{user}/myStocks/sell/{stock}/{quantity}")
    public ResponseEntity<String> sellStock(@PathVariable String user, @RequestBody BuySellRequest request) {
        try {
            stockService.sellStock(user, request.getStockName(), request.getQuantity());
            return ResponseEntity.ok("Stock sold successfully.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

    }
    @PostMapping("/{user}/buy/{stock}/{quantity}")
    public ResponseEntity<String> buyStock(@PathVariable String user, @RequestBody BuySellRequest request) {
        try {
            stockService.buyStock(user, request.getStockName(), request.getQuantity());
            return ResponseEntity.ok("Stock bought successfully.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
    /**
     * Search for stocks by name
     * GET /stockIT/search?q=RELIANCE
     * GET /stockIT/search?q=TCS
     */
    @GetMapping("/search")
    public ResponseEntity<List<StockDTO>> searchStocks(@RequestParam(name = "q", required = false) String searchTerm) {
        try {
            List<StockDTO> stocks = stockService.searchStocks(searchTerm);
            return new ResponseEntity<>(stocks, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    /**
     * Get stock by exact name
     * GET /stockIT/stock/RELIANCE
     */
    @GetMapping("/stock/{stockName}")
    public ResponseEntity<StockDTO> getStockByName(@PathVariable String stockName) {
        try {
            Optional<StockDTO> stock = stockService.getStockByName(stockName);
            if (stock.isPresent()) {
                return new ResponseEntity<>(stock.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
     /**
     * Get all available stocks
     * GET /stockIT/stocks
     */
    @GetMapping("/stocks")
    public ResponseEntity<List<StockDTO>> getAllStocks() {
        try {
            List<StockDTO> stocks = stockService.getAllStocks();
            return new ResponseEntity<>(stocks, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    /**
     * Get historical data for a stock from database (last 30 days)
     * GET /stockIT/history/RELIANCE
     */
    @GetMapping("/history/{stockName}")
    public ResponseEntity<HistoricalDataResponse> getHistoricalDataFromDB(@PathVariable String stockName) {
        try {
            HistoricalDataResponse historicalData = stockService.getHistoricalDataFromDB(stockName);
            return new ResponseEntity<>(historicalData, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }




    }
    @GetMapping("/transactions/history/{user}")
    public ResponseEntity<List<TransactionHistory>> getUserTransactionHistory(@PathVariable String user) {
        try {
            List<TransactionHistory> userTransactionHistory = stockService.getUserUserTransactionHistory_(user);
            return new ResponseEntity<>(userTransactionHistory, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
    @GetMapping("/{userName}/profitNloss")
    public PortfolioPnLResponse getUserPnL(@PathVariable String userName) {
        return stockService.getPortfolioPnL(userName);
    }
    @GetMapping("/{userName}/pnl")
    public PortfolioPnLResponse getOverallPnL(@PathVariable String userName) {
        // Example hardcoded response; replace with service call
        List<StockPnL> details = List.of(
                new StockPnL("RELIANCE", new BigDecimal("7500.00")),
                new StockPnL("TCS", new BigDecimal("-300.25"))
        );

        return new PortfolioPnLResponse(
                userName,
                new BigDecimal("15420.75"),
                "Profit",
                details
        );
    }




}

