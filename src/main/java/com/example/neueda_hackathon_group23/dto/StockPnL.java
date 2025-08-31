package com.example.neueda_hackathon_group23.dto;

import java.math.BigDecimal;

    public  class StockPnL {
        public BigDecimal getPnl() {
            return pnl;
        }

        public void setPnl(BigDecimal pnl) {
            this.pnl = pnl;
        }

        public String getStock() {
            return stock;
        }

        public void setStock(String stock) {
            this.stock = stock;
        }

        private String stock;
        private BigDecimal pnl;

        public StockPnL(String stock, BigDecimal pnl) {
            this.stock = stock;
            this.pnl = pnl;
        }
    }

