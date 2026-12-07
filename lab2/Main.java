public class Main {

    public static void processOrder(PostalFactory factory, String track, double weight, String city) {
        System.out.println("=== Оформление заказа ===");
        MailShipment shipment = factory.createShipment(track, weight, city);
        Packaging packaging = factory.createPackaging();

        if (!packaging.canHoldWeight(shipment.getWeightKg())) {
            System.out.println("Ошибка: упаковка не выдержит вес отправления!");
            return;
        }

        packaging.sealPackage();
        shipment.dispatch();

        System.out.println(shipment.getSummary());
        System.out.println(packaging.getPackagingInfo());
        System.out.println(factory.getFactoryStats());
        System.out.println();
    }

    public static void main(String[] args) {
        PostalFactory standardFactory = new StandardPostalFactory("MSK-101", "Иванов И.И.");
        PostalFactory expressFactory = new ExpressPostalFactory("MSK-VIP", "Петрова А.С.");

        processOrder(standardFactory, "RU-111222333", 1.5, "Санкт-Петербург");
        processOrder(expressFactory, "EX-999888777", 4.2, "Владивосток");
    }
}
