package com.college.stocktracker;

import com.college.stocktracker.model.Stock;

public class StockService {
    private final StockApiClient apiClient = new StockApiClient();

    public Stock getStockDetails(String symbol) {
        return apiClient.fetchStock(symbol);
    }
}
