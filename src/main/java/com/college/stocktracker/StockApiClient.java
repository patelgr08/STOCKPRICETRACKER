package com.college.stocktracker;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.college.stocktracker.model.Stock;

public class StockApiClient {
    private static final String API_KEY = "DEMO_KEY"; // Replace with your own key later
    private static final String API_URL = "https://www.alphavantage.co/query?function=GLOBAL_QUOTE&symbol=%s&apikey=" + API_KEY;

    public Stock fetchStock(String symbol) {
        try {
            URL url = new URL(String.format(API_URL, symbol));
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            InputStreamReader reader = new InputStreamReader(conn.getInputStream());
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
            JsonObject quote = json.getAsJsonObject("Global Quote");

            if (quote == null || quote.size() == 0) return null;

            double price = Double.parseDouble(quote.get("05. price").getAsString());
            String updated = quote.get("07. latest trading day").getAsString();
            return new Stock(symbol, price, updated);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
