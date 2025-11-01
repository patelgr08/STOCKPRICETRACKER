package com.college.stocktracker.model;

public class Stock {
    private String symbol;
    private double price;
    private String lastUpdated;

    public Stock(String symbol, double price, String lastUpdated) {
        this.symbol = symbol;
        this.price = price;
        this.lastUpdated = lastUpdated;
    }

    public String getSymbol() { return symbol; }
    public double getPrice() { return price; }
    public String getLastUpdated() { return lastUpdated; }
}
