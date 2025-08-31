package com.example.neueda_hackathon_group23.service;

import com.example.neueda_hackathon_group23.dto.*;
import com.example.neueda_hackathon_group23.model.HistoricalStockData;
import com.example.neueda_hackathon_group23.model.Stock;
import com.example.neueda_hackathon_group23.model.TransactionHistory;
import com.example.neueda_hackathon_group23.model.UserPortfolio;
import com.example.neueda_hackathon_group23.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StockService {
    @Autowired
    private HistoricalStockDataRepository historicalStockDataRepository;


    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private UserPortfolioRepository portfolioRepository;

    @Autowired
    private TransactionHistoryRepository transactionRepository;
    @Autowired
    private UserWatchlistRepository userWatchlistRepository;

    public List<UserPortfolio> getUserPortfolio_(String user) {
//        return stockRepository.findBy(user);
//        return stockRepository.findAll().stream()
//                .map(this::convertToStockDTO)
//                .collect(Collectors.toList());
//        return portfolioRepository.findAll();
        return portfolioRepository.findAll();
    }

    public List<WatchlistDTO> getUserWatchlist(String email) {
        // Get all stocks where watchlisted = true
        List<Stock> watchlistedStocks = stockRepository.findByWatchlisted(true);

        return watchlistedStocks.stream()
                .map(stock -> new WatchlistDTO(
                        stock.getId(),
                        stock.getNameOfStock(),
                        LocalDateTime.now(), // Since we don't have addedOn tracking, use current time
                        stock.getCurrentPrice(),
                        stock.getOpenPrice(),
                        stock.getClosePrice(),
                        stock.getVolume()
                ))
                .collect(Collectors.toList());
    }

    @Transactional
    public String addToWatchlist(WatchlistRequest request) {
        try {
            // Check if stock exists
            Optional<Stock> stockOpt = stockRepository.findByNameOfStock(request.getStockName());
            if (!stockOpt.isPresent()) {
                return "Stock not found";
            }

            Stock stock = stockOpt.get();

            // Check if already in watchlist
            if (stock.getWatchlisted()) {
                return "Stock already in watchlist";
            }

            // Update the stock's watchlisted field to true
            stock.setWatchlisted(true);
            stockRepository.save(stock);

            return "Stock added to watchlist successfully";
        } catch (Exception e) {
            return "Error adding to watchlist: " + e.getMessage();
        }
    }

     /**
     * Search for stocks by name (partial match, case-insensitive)
     */
    public List<StockDTO> searchStocks(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return getAllStocks(); // Return all stocks if no search term
        }

        List<Stock> stocks = stockRepository.findByNameOfStockContainingIgnoreCase(searchTerm.trim());
        return stocks.stream()
                .map(this::convertToStockDTO)
                .collect(Collectors.toList());
    }
    /**
     * Get stock by exact name match (case-insensitive)
     */
    public Optional<StockDTO> getStockByName(String stockName) {
        Optional<Stock> stock = stockRepository.findByNameOfStockIgnoreCase(stockName);
        return stock.map(this::convertToStockDTO);
    }

    /**
     * Get all available stocks
     */
    public List<StockDTO> getAllStocks() {
        return stockRepository.findAll().stream()
                .map(this::convertToStockDTO)
                .collect(Collectors.toList());
    }
    /**
     * Get last 30 days historical data from database
     */
    public HistoricalDataResponse getHistoricalDataFromDB(String stockName) {
        // Calculate date 30 days ago
        LocalDate thirtyDaysAgo = LocalDate.now().minusDays(30);

        // Fetch data from database
        List<HistoricalStockData> historicalData = historicalStockDataRepository
                .findLast30DaysData(stockName.toUpperCase(), thirtyDaysAgo);

        if (historicalData.isEmpty()) {
            throw new RuntimeException("No historical data found for stock: " + stockName);
        }

        // Convert to DTO (all OHLC data)
        List<HistoricalDataDTO> historicalDataDTOs = historicalData.stream()
                .map(data -> new HistoricalDataDTO(
                        data.getPriceDate(),
                        data.getOpenPrice(),
                        data.getHighPrice(),
                        data.getLowPrice(),
                        data.getClosePrice()
                ))
                .collect(Collectors.toList());

        return new HistoricalDataResponse(stockName.toUpperCase(), historicalDataDTOs);
    }

    @Transactional
    public String removeFromWatchlist(WatchlistRequest request) {
        try {
            // Check if stock exists
            Optional<Stock> stockOpt = stockRepository.findByNameOfStock(request.getStockName());
            if (!stockOpt.isPresent()) {
                return "Stock not found";
            }

            Stock stock = stockOpt.get();

            // Check if stock is in watchlist
            if (!stock.getWatchlisted()) {
                return "Stock not found in watchlist";
            }

            // Update the stock's watchlisted field to false
            stock.setWatchlisted(false);
            stockRepository.save(stock);

            return "Stock removed from watchlist successfully";
        } catch (Exception e) {
            return "Error removing from watchlist: " + e.getMessage();
        }
    }


    private StockDTO convertToStockDTO(Stock stock) {
    return new StockDTO(
            stock.getId(),
            stock.getNameOfStock(),
            stock.getVolume(),
            stock.getOpenPrice(),
            stock.getClosePrice(),
            stock.getCurrentPrice(),
            stock.getWatchlisted(),
            stock.getDescription()
    );
}
    public void sellStock(String name, String nameOfStock, long quantity) {
        Optional<UserPortfolio> stock = portfolioRepository.findByIdNameAndIdStockName(name, nameOfStock);
        if (stock.isEmpty() || stock.get().getQuantity() < quantity) { //stock not purchased or trying to sell more than what is available
            throw new IllegalArgumentException("Not enough stock to sell.");
        }

        UserPortfolio userStock = stock.get();
//        userStock.setQuantity(userStock.getQuantity() - quantity);
//        portfolioRepository.save(userStock);

        //if sold all the stocks of that company then add to previous transactions table
        if (userStock.getQuantity() == quantity) {
            portfolioRepository.delete(userStock); //works
            TransactionHistory tx = new TransactionHistory();
            tx.setId(userStock.getId());
            tx.setEmail(userStock.getEmail());
            tx.setPriceAtWhichHeGot(userStock.getPriceAtWhichHeGot());
            tx.setHoldingPeriod(userStock.getHoldingPeriod());
            tx.setDateOfBuy(userStock.getDate());
            tx.setQuantity(userStock.getQuantity());
            tx.setWatchlist(userStock.getWatchlist());
            transactionRepository.save(tx);

        } else {
            userStock.setQuantity(userStock.getQuantity() - quantity);
            portfolioRepository.save(userStock);
        }
//
//        StockDTO currentStock = stockPricesRepo.findByNameOfStock(stockName);
//        BigDecimal sellPrice = currentStock.getCurrentPrice();
    }
    @Transactional
    public void buyStock(String user, String stockName, Long quantity) {
        Stock stock = stockRepository.findByNameOfStock(stockName)
                .orElseThrow(() -> new RuntimeException("Stock not found"));

        if (stock.getVolume() < quantity) {
            throw new RuntimeException("Not enough stock available");
        }

        // Check if the stock already exists in the user's portfolio
        Optional<UserPortfolio> existingEntryOpt = portfolioRepository.findByIdNameAndIdStockName(user, stockName);

        if (existingEntryOpt.isPresent()) {
            // If present, update the quantity
            UserPortfolio existingEntry = existingEntryOpt.get();
            existingEntry.setQuantity(existingEntry.getQuantity() + quantity);
            existingEntry.setDate(LocalDate.now());  //  update date to today's date
            portfolioRepository.save(existingEntry);
        } else {
            // If not, create new entry
            UserPortfolio newEntry = new UserPortfolio(
                    user,
                    user,
                    stockName,
                    stock.getCurrentPrice(),
                    1,
                    LocalDate.now(),
                    quantity
            );
            portfolioRepository.save(newEntry);
    }
        stock.setVolume(stock.getVolume()-quantity);
        stockRepository.save(stock);
    }

    public List<TransactionHistory> getUserUserTransactionHistory_(String user) {
       return transactionRepository.findAll();
    }

    public BigDecimal calculateOverallPnL(String user) {
        List<UserPortfolio> portfolio = portfolioRepository.findAll();
        BigDecimal totalPnL = BigDecimal.ZERO;

        for (UserPortfolio entry : portfolio) {

            BigDecimal currentPrice = stockRepository
                    .findByNameOfStock(entry.getId().getStockName())
                    .map(Stock::getCurrentPrice)
                    .orElse(BigDecimal.ZERO);

            BigDecimal pnlPerStock = currentPrice
                    .subtract(entry.getPriceAtWhichHeGot())
                    .multiply(BigDecimal.valueOf(entry.getQuantity()));

            totalPnL = totalPnL.add(pnlPerStock);
        }
        return totalPnL;
    }

    public PortfolioPnLResponse getPortfolioPnL(String userName) {
        List<UserPortfolio> portfolio = portfolioRepository.findByIdName(userName);
        BigDecimal totalPnL = BigDecimal.ZERO; //initialize to zero
        List<StockPnL> details = new ArrayList<>();

        for (UserPortfolio entry : portfolio) {
            BigDecimal currentPrice = stockRepository.findByNameOfStock(entry.getId().getStockName())
                    .map(Stock::getCurrentPrice)
                    .orElse(BigDecimal.ZERO);

            BigDecimal pnl = currentPrice
                    .subtract(entry.getPriceAtWhichHeGot())
                    .multiply(BigDecimal.valueOf(entry.getQuantity()));

            details.add(new StockPnL(entry.getId().getStockName(), pnl));
            totalPnL = totalPnL.add(pnl);
        }

        String status = totalPnL.compareTo(BigDecimal.ZERO) >= 0 ? "Profit" : "Loss";

        return new PortfolioPnLResponse(userName, totalPnL, status, details);
    }

}

