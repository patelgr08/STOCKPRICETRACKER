package com.college.stocktracker;

import static spark.Spark.*;
import com.google.gson.Gson;
import com.college.stocktracker.model.Stock;

public class Main {
    public static void main(String[] args) {
        port(8080);
        staticFiles.location("/public");
        StockService service = new StockService();
        Gson gson = new Gson();

        get("/api/price", (req, res) -> {
            String symbol = req.queryParams("symbol");
            res.type("application/json");
            if (symbol == null || symbol.isEmpty()) {
                res.status(400);
                return gson.toJson("Missing symbol parameter");
            }
            Stock stock = service.getStockDetails(symbol);
            if (stock == null) {
                res.status(404);
                return gson.toJson("Stock not found or API limit reached");
            }
            return gson.toJson(stock);
        });
    }
}
