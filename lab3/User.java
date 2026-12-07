import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class User {
    private final String name;
    private int x;
    private int y;
    private final List<Order> orders;

    public User(String name, int x, int y) {
        this.name = name;
        setCoordinates(x, y);
        this.orders = new ArrayList<>();
    }

    public void setCoordinates(int x, int y) {
        if (x < 1 || x > 100 || y < 1 || y > 100) {
            throw new IllegalArgumentException("Координаты должны быть от 1 до 100");
        }
        this.x = x;
        this.y = y;
    }

    public Order createOrder(Map<Product, Integer> requestedItems, long createdAtEpochSec) {
        Order order = new Order(this, requestedItems, createdAtEpochSec);
        this.orders.add(order);
        return order;
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }
}
