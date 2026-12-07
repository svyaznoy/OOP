import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public class Main {
    private static void check(boolean condition, String message) {
        assert condition : message;
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void main(String[] args) {
        long baseTime = Instant.now().getEpochSecond();

        // Инициализация сущностей
        Warehouse warehouse = new Warehouse("Даркстор Центр", 10, 10);
        Supplier supplier = new Supplier("АгроПром");

        Product milk = new Product(1, "Молоко 1л", 95.0);
        Product bread = new Product(2, "Хлеб", 50.0);
        Product coffee = new Product(3, "Кофе зерновой", 450.0);

        supplier.addProductStock(milk, 20);
        supplier.addProductStock(bread, 5);

        // 1-2. Склад заказывает товары у поставщика (хлеба просим 10, но у поставщика только 5)
        int shippedMilk = warehouse.orderFromSupplier(supplier, milk, 15);
        int shippedBread = warehouse.orderFromSupplier(supplier, bread, 10);
        int shippedCoffee = warehouse.orderFromSupplier(supplier, coffee, 5);

        check(shippedMilk == 15, "Должно приехать 15 пачек молока");
        check(shippedBread == 5, "Поставщик должен привезти только 5 буханок хлеба из 10");
        check(shippedCoffee == 0, "Кофе у поставщика нет");
        check(warehouse.getStockCount(milk) == 15, "Сток молока на складе = 15");
        check(warehouse.getStockCount(bread) == 5, "Сток хлеба на складе = 5");

        // 3. Работники выходят на смену
        Picker picker = new Picker("Иван");
        Courier courier = new Courier("Алексей");

        warehouse.assignWorkerShift(picker, 4, baseTime);
        warehouse.assignWorkerShift(courier, 4, baseTime);

        check(picker.isAvailableAt(baseTime), "Сборщик на смене");
        check(courier.isAvailableAt(baseTime), "Курьер на смене");

        // 4. Пользователь регистрируется и делает заказ
        // Координаты склада (10, 10), пользователя (13, 14) -> расстояние = sqrt(3^2 + 4^2) = 5 у.е.
        User user1 = new User("Данил", 13, 14);
        Map<Product, Integer> cart1 = new HashMap<>();
        cart1.put(milk, 2);
        cart1.put(bread, 1);
        cart1.put(coffee, 1); // нет на складе, не должен добавиться

        Order order1 = user1.createOrder(cart1, baseTime + 10);

        // 5-8. Обработка заказа складом, сборка и доставка
        boolean processed1 = warehouse.processOrder(order1);
        check(processed1, "Заказ 1 должен быть успешно обработан");
        check(order1.getConfirmedItems().size() == 2, "В заказ вошли только 2 доступных товара");
        check(!order1.getConfirmedItems().containsKey(coffee), "Кофе не должен попасть в заказ");
        check(warehouse.getStockCount(milk) == 13, "Остаток молока обновился до 13");
        check(warehouse.getStockCount(bread) == 4, "Остаток хлеба обновился до 4");

        // Проверка времени сборки: 2 уникальных id * 45 сек = 90 сек
        check(order1.getPickingDurationSec() == 90, "Время сборки 2 товаров = 90 сек");

        // Проверка времени доставки: 60 сек выход + 5 у.е. * 30 сек (150 сек) + 60 сек выдача = 270 сек
        check(order1.getDeliveryDurationSec() == 270, "Время доставки = 270 сек");
        check(order1.getReturnDurationSec() == 150, "Время возврата курьера = 150 сек");

        // Проверка блокировки курьера во время возврата на склад
        long pickedAt1 = (baseTime + 10) + 90;
        long deliveredAt1 = pickedAt1 + 270;
        long returnedAt1 = deliveredAt1 + 150;
        check(!courier.isAvailableAt(deliveredAt1 + 10), "Курьер занят, пока идет обратно на склад");
        check(courier.isAvailableAt(returnedAt1), "Курьер снова свободен после возврата");

        // Попытка сделать заказ, пока единственный курьер еще возвращается
        User user2 = new User("Максим", 20, 20);
        Map<Product, Integer> cart2 = new HashMap<>();
        cart2.put(milk, 1);
        Order orderWhileCourierBusy = user2.createOrder(cart2, deliveredAt1 - 30);
        boolean processedBusy = warehouse.processOrder(orderWhileCourierBusy);
        check(!processedBusy, "Заказ не должен пройти, пока курьер еще не вернулся");

        // 9. Завершение смены и выплата денег (4 часа * 300 руб = 1200 руб), затем новая смена
        double pickerPay = picker.finishShift();
        double courierPay = courier.finishShift();
        check(pickerPay == 1200.0, "Выплата сборщику за 4 часа = 1200 руб");
        check(courierPay == 1200.0, "Выплата курьеру за 4 часа = 1200 руб");
        check(picker.getBalance() == 1200.0, "Баланс сборщика = 1200 руб");

        // Постановка новой смены
        warehouse.assignWorkerShift(picker, 2, returnedAt1 + 3600);
        check(picker.getShiftHours() == 2, "Сборщик взял новую смену на 2 часа");

        System.out.println("Все проверки (assert) пройдены успешно!");
        System.out.println("Заказ #" + order1.getId() + " | Статус: " + order1.getStatus()
                + " | Сумма: " + order1.calculateTotalPrice() + " руб."
                + " | Сборка: " + order1.getPickingDurationSec() + " сек."
                + " | Доставка: " + order1.getDeliveryDurationSec() + " сек."
                + " | Возврат курьера: " + order1.getReturnDurationSec() + " сек.");
    }
}
