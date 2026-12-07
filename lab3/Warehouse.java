import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class Warehouse {
    private final String name;
    private final int x;
    private final int y;
    private final Map<Product, Integer> stock;
    private final List<Picker> pickers;
    private final List<Courier> couriers;

    public Warehouse(String name, int x, int y) {
        if (x < 1 || x > 100 || y < 1 || y > 100) {
            throw new IllegalArgumentException("Координаты склада должны быть от 1 до 100");
        }
        this.name = name;
        this.x = x;
        this.y = y;
        this.stock = new HashMap<>();
        this.pickers = new ArrayList<>();
        this.couriers = new ArrayList<>();
    }

    // 1-2. Заказ товара у поставщика и пополнение стоков
    public int orderFromSupplier(Supplier supplier, Product product, int requestedCount) {
        int received = supplier.supply(product, requestedCount);
        if (received > 0) {
            stock.put(product, stock.getOrDefault(product, 0) + received);
        }
        return received;
    }

    // 3. Выдача смены работнику
    public void assignWorkerShift(Worker worker, int hours, long startEpochSec) {
        worker.startShift(hours, startEpochSec);
        if (worker instanceof Picker && !pickers.contains(worker)) {
            pickers.add((Picker) worker);
        } else if (worker instanceof Courier && !couriers.contains(worker)) {
            couriers.add((Courier) worker);
        }
    }

    // 5-8. Прием заказа, проверка стоков, сборка и доставка
    public boolean processOrder(Order order) {
        long orderTime = order.getCreatedAtEpochSec();

        Picker freePicker = findAvailablePicker(orderTime);
        if (freePicker == null) {
            order.markRejected("Нет свободного сборщика");
            return false;
        }

        // Проверяем сколько уникальных позиций реально есть на складе
        Map<Product, Integer> availableForOrder = new HashMap<>();
        for (Map.Entry<Product, Integer> entry : order.getRequestedItems().entrySet()) {
            Product product = entry.getKey();
            int wanted = entry.getValue();
            int inStock = stock.getOrDefault(product, 0);
            int taken = Math.min(wanted, inStock);
            if (taken > 0) {
                availableForOrder.put(product, taken);
            }
        }

        if (availableForOrder.isEmpty()) {
            order.markRejected("Ни одного товара нет в наличии");
            return false;
        }

        long expectedPickedTime = orderTime + availableForOrder.size() * 45L;
        Courier freeCourier = findAvailableCourier(expectedPickedTime);
        if (freeCourier == null) {
            order.markRejected("Нет свободного курьера к моменту окончания сборки");
            return false;
        }

        // Обновляем стоки склада и подтверждаем позиции заказа
        for (Map.Entry<Product, Integer> entry : availableForOrder.entrySet()) {
            Product product = entry.getKey();
            int taken = entry.getValue();
            stock.put(product, stock.get(product) - taken);
            order.confirmItem(product, taken);
        }

        long pickedAt = freePicker.pickOrder(order, orderTime);
        freeCourier.deliverOrder(order, this.x, this.y, pickedAt);
        return true;
    }

    private Picker findAvailablePicker(long timestampSec) {
        for (Picker picker : pickers) {
            if (picker.isAvailableAt(timestampSec)) {
                return picker;
            }
        }
        return null;
    }

    private Courier findAvailableCourier(long timestampSec) {
        for (Courier courier : couriers) {
            if (courier.isAvailableAt(timestampSec)) {
                return courier;
            }
        }
        return null;
    }

    public int getStockCount(Product product) {
        return stock.getOrDefault(product, 0);
    }

    public Map<Product, Integer> getInventorySnapshot() {
        return Collections.unmodifiableMap(stock);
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
}
