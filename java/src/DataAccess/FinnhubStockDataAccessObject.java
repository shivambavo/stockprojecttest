package DataAccess;

import org.json.JSONObject;
import org.json.JSONArray;
import org.json.JSONTokener;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Data access object for fetching stock data from Finnhub API.
 */
public class FinnhubStockDataAccessObject {
    
    private static final String BASE_URL = "https://finnhub.io/api/v1";
    private static final String API_KEY = "d4dloqpr01qmhtc51re0d4dloqpr01qmhtc51reg";
    
    /**
     * Fetch quote data for a stock symbol.
     */
    public StockQuote getQuote(String symbol) {
        try {
            String url = BASE_URL + "/quote?symbol=" + symbol + "&token=" + API_KEY;
            JSONObject response = fetchJson(url);
            
            if (response != null) {
                double c = response.optDouble("c", 0);
                double h = response.optDouble("h", 0);
                double l = response.optDouble("l", 0);
                double o = response.optDouble("o", 0);
                double pc = response.optDouble("pc", 0);
                double d = c - pc;
                double percentChange = (d / pc) * 100;
                
                return new StockQuote(symbol, c, d, percentChange, h, l, o, pc);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Fetch company profile for a stock symbol.
     */
    public CompanyProfile getCompanyProfile(String symbol) {
        try {
            String url = BASE_URL + "/stock/profile2?symbol=" + symbol + "&token=" + API_KEY;
            JSONObject response = fetchJson(url);
            
            if (response != null) {
                String name = response.optString("name", "N/A");
                String industry = response.optString("finnhubIndustry", "N/A");
                String description = response.optString("description", "N/A");
                
                return new CompanyProfile(name, industry, description);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Fetch company news for a stock symbol.
     */
    public String getCompanyNews(String symbol) {
        try {
            String url = BASE_URL + "/company-news?symbol=" + symbol + "&from=2024-01-01&to=2024-12-31&token=" + API_KEY;
            JSONArray response = fetchJsonArray(url);
            
            if (response != null && response.length() > 0) {
                StringBuilder news = new StringBuilder();
                for (int i = 0; i < Math.min(5, response.length()); i++) {
                    JSONObject article = response.getJSONObject(i);
                    String headline = article.optString("headline", "N/A");
                    String summary = article.optString("summary", "N/A");
                    news.append("• ").append(headline).append("\n");
                    news.append("  ").append(summary).append("\n\n");
                }
                return news.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "No news available";
    }
    
    /**
     * Search for stocks by symbol or name.
     */
    public String[] searchStocks(String query) {
        try {
            String encoded = URLEncoder.encode(query, StandardCharsets.UTF_8);
            String url = BASE_URL + "/search?q=" + encoded + "&token=" + API_KEY;
            JSONObject response = fetchJson(url);
            
            if (response != null && response.has("result")) {
                JSONArray results = response.getJSONArray("result");
                String[] symbols = new String[Math.min(10, results.length())];
                
                for (int i = 0; i < symbols.length; i++) {
                    JSONObject result = results.getJSONObject(i);
                    String symbol = result.optString("symbol", "");
                    String description = result.optString("description", "");
                    symbols[i] = symbol + " - " + description;
                }
                return symbols;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new String[0];
    }
    
    private JSONObject fetchJson(String urlString) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
            JSONTokener tokener = new JSONTokener(reader);
            return new JSONObject(tokener);
        }
    }
    
    private JSONArray fetchJsonArray(String urlString) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
            JSONTokener tokener = new JSONTokener(reader);
            return new JSONArray(tokener);
        }
    }
    
    /**
     * Inner class to hold stock quote data.
     */
    public static class StockQuote {
        public String symbol;
        public double price;
        public double change;
        public double percentChange;
        public double high;
        public double low;
        public double open;
        public double close;
        
        public StockQuote(String symbol, double price, double change, double percentChange,
                         double high, double low, double open, double close) {
            this.symbol = symbol;
            this.price = price;
            this.change = change;
            this.percentChange = percentChange;
            this.high = high;
            this.low = low;
            this.open = open;
            this.close = close;
        }
    }
    
    /**
     * Inner class to hold company profile data.
     */
    public static class CompanyProfile {
        public String name;
        public String industry;
        public String description;
        
        public CompanyProfile(String name, String industry, String description) {
            this.name = name;
            this.industry = industry;
            this.description = description;
        }
    }
}
