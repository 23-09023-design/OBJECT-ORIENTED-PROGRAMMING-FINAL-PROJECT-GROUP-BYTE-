
class Burger extends Product {
    private final String description;

    public Burger(int id, String name, double price,
                  String description) {
        super(id, name, "Burgers", price);
        this.description = description;
    }

    @Override
    public String getDescription() {
        return description;
    }
}
