import java.util.HashMap;
import java.util.Map;

public class Supplier {
    private final String name;
    private final Map<Product, Integer> stock;

    public Supplier(String name) {
        this.name = name;
        this.stock = new HashMap<>();
    }

    public void addProductStock(Product product, int count) {
        if (product != null && count > 0) {
            stock.put(product, stock.getOrDefault(product, 0) + count);
        }
    }

    // Отгружает столько, сколько есть в наличии
    public int supply(Product product, int requestedCount) {
        if (requestedCount <= 0) {
            return 0;
        }
        int available = stock.getOrDefault(product, 0);
        int shipped = Math.min(available, requestedCount);
        if (shipped > 0) {
            stock.put(product, available - shipped);
        }
        return shipped;
    }

    public String getName() {
        return name;
    }

    public int getAvailableCount(Product product) {
        return stock.getOrDefault(product, 0);
    }
}
