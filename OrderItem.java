
class OrderItem {
    private final Product product;
    private final int quantity;
    private final String customization;

    public OrderItem(Product product, int quantity,
                     String customization) {
        if (product == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid order item.");
        }

        this.product = product;
        this.quantity = quantity;
        this.customization = customization == null
                ? "" : customization.trim();
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCustomization() {
        return customization;
    }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }
}
