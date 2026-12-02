import java.util.*;

class Order {
    private final ArrayList<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public boolean removeItem(int index) {
        if (index < 0 || index >= items.size()) {
            return false;
        }

        items.remove(index);
        return true;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public double calculateTotal() {
        double total = 0;

        for (OrderItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    public void clear() {
        items.clear();
    }

    public void display() {
        if (items.isEmpty()) {
            System.out.println("\nYour order is empty.");
            return;
        }

        System.out.println("\n================ CURRENT ORDER ================");

        System.out.printf(
            "%-4s %-32s %5s %12s%n",
            "No.", "PRODUCT", "QTY", "SUBTOTAL"
        );

        System.out.println("------------------------------------------------");

        for (int i = 0; i < items.size(); i++) {
            OrderItem item = items.get(i);

            System.out.printf(
                "%-4d %-32s %5d PHP %8.2f%n",
                i + 1,
                item.getProduct().getName(),
                item.getQuantity(),
                item.getSubtotal()
            );

            if (!item.getCustomization().isEmpty()) {
                System.out.println(
                    "     Customization: " + item.getCustomization()
                );
            }
        }

        System.out.println("------------------------------------------------");

        System.out.printf(
            "%-43s PHP %8.2f%n",
            "TOTAL:", calculateTotal()
        );

        System.out.println("================================================");
    }
}
