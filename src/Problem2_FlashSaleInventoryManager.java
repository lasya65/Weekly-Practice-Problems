
import java.util.*;

public class Problem2_FlashSaleInventoryManager {
    private Map<String, Integer> stock = new HashMap<>();
    private Map<String, Queue<String>> waitingList = new HashMap<>();

    public synchronized boolean purchase(String productId, String userId) {
        int available = stock.getOrDefault(productId, 0);
        if (available > 0) {
            stock.put(productId, available - 1);
            return true;
        } else {
            waitingList.putIfAbsent(productId, new LinkedList<>());
            waitingList.get(productId).add(userId);
            return false;
        }
    }

    public void addStock(String productId, int quantity) {
        stock.put(productId, stock.getOrDefault(productId, 0) + quantity);
    }

    public int checkStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }
}
