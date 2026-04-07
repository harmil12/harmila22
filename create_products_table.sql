-- Products table for HERNANA SQLite database
-- Run this in SQLite if you need to create the table manually

CREATE TABLE IF NOT EXISTS tbl_products (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    category TEXT NOT NULL,
    price REAL NOT NULL,
    description TEXT,
    stock INTEGER DEFAULT 99
);
