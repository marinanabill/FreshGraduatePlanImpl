package MultithreadingAndConcurrency.ConcurrentCollections;

import java.util.concurrent.ConcurrentHashMap;

public class StockManager {

    private ConcurrentHashMap<String, Integer> stock = new ConcurrentHashMap<>();

    public void addProduct(String productId, int quantity) {
        stock.put(productId, quantity);
    }

    // Thread-safe stock decrease
    public boolean buyProduct(String productId, int amount) {
        return stock.compute(productId, (key, oldValue) -> {
            if (oldValue == null || oldValue < amount) {
                return oldValue; // not enough stock, reject purchase
            }
            return oldValue - amount; // reduce stock
        }) >= 0; // return true if stock is valid
    }

    public int getStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }
}
