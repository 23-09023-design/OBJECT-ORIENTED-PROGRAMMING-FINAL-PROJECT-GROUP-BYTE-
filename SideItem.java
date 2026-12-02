
class SideItem extends Product {
    private final String description;

    public SideItem(int id, String name, double price,
                    String description) {
        super(id, name, "Sides", price);
        this.description = description;
    }

    @Override
    public String getDescription() {
        return description;
    }
}
