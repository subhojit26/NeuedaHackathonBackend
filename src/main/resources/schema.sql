CREATE TABLE IF NOT EXISTS stock_prices (
    id INT PRIMARY KEY AUTO_INCREMENT,
    stock_name VARCHAR(50) NOT NULL,
    volume INT,
    open_price DECIMAL(10, 2),
    close_price DECIMAL(10, 2),
    current_price DECIMAL(10, 2),
    watchlisted BOOLEAN DEFAULT FALSE,
    description TEXT
);
CREATE TABLE IF NOT EXISTS user_portfolio (
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    stock_name VARCHAR(50) NOT NULL,
    price_of_purchase DECIMAL(10, 2),
    holding_period_in_days INT,
    purchase_date DATE,
    quantity INT,
    watchlist BOOLEAN DEFAULT FALSE,
    PRIMARY KEY (name, stock_name)
);
CREATE TABLE IF NOT EXISTS transaction_history (
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    stock_name VARCHAR(50) NOT NULL,
    price_of_purchase DECIMAL(10, 2),
    holding_period_in_days INT,
    purchase_date DATE,
    quantity INT,
    watchlist BOOLEAN DEFAULT FALSE,
    PRIMARY KEY (name, stock_name)
);
CREATE TABLE IF NOT EXISTS historical_stock_data (
    id INT PRIMARY KEY AUTO_INCREMENT,
    stock_name VARCHAR(50) NOT NULL,
    price_date DATE NOT NULL,
    open_price DECIMAL(10, 2),
    high_price DECIMAL(10, 2),
    low_price DECIMAL(10, 2),
    close_price DECIMAL(10, 2)
);

