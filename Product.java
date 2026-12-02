
abstract class Product {
    private final int id;
    private final String name;
    private final String category;
    private final double price;

    public Product(int id, String name, String category, double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Invalid price.");
        }

        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public abstract String getDescription();

    @Override
    public String toString() {
        return String.format(
            "%-4d %-39s PHP %7.2f",
            id, name, price
        );
    }
}
