public class Product {
    private final int id;
    private final String name;
    private double price;

    public Product(int id, String name, double price) {
        if (id <= 0 || name == null || name.trim().isEmpty() || price < 0) {
            throw new IllegalArgumentException("Некорректные данные товара");
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }
}
