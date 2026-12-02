import java.time.*;
import java.time.format.DateTimeFormatter;

class Receipt {
    private final String number;
    private final LocalDateTime date;
    private final Order order;
    private final Payment payment;
    private final String discountType;
    private final double discount;
    private final double finalTotal;
    private final String employeeId;

    public Receipt(Order order, Payment payment,
                   String discountType, double discount,
                   double finalTotal, String employeeId) {

        this.number = "TX-" + System.currentTimeMillis();
        this.date = LocalDateTime.now();
        this.order = order;
        this.payment = payment;
        this.discountType = discountType;
        this.discount = discount;
        this.finalTotal = finalTotal;
        this.employeeId = employeeId;
    }

    public String getNumber() {
        return number;
    }

    public String getDate() {
        return date.toLocalDate().toString();
    }

    public double getTotal() {
        return finalTotal;
    }

    public String print() {
        StringBuilder out = new StringBuilder();

        out.append("\n==============================================\n");
        out.append("              BIGZ BURGER POS                 \n");
        out.append("==============================================\n");

        out.append("Receipt No.: ").append(number).append("\n");
        out.append("Employee ID: ").append(employeeId).append("\n");

        out.append("Date: ").append(
            date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))
        ).append("\n");

        out.append("Time: ").append(
            date.format(DateTimeFormatter.ofPattern("hh:mm a"))
        ).append("\n");

        out.append("----------------------------------------------\n");

        out.append(String.format(
            "%-30s %4s %12s%n",
            "PRODUCT", "QTY", "SUBTOTAL"
        ));

        for (OrderItem item : order.getItems()) {
            out.append(String.format(
                "%-30s %4d PHP %8.2f%n",
                item.getProduct().getName(),
                item.getQuantity(),
                item.getSubtotal()
            ));

            if (!item.getCustomization().isEmpty()) {
                out.append("  Customization: ")
                   .append(item.getCustomization()).append("\n");
            }
        }

        out.append("----------------------------------------------\n");

        out.append(String.format(
            "SUBTOTAL:                  PHP %10.2f%n",
            order.calculateTotal()
        ));

        if (discount > 0) {
            out.append(String.format(
                "%s Discount:               -PHP %9.2f%n",
                discountType, discount
            ));
        }

        out.append(String.format(
            "AMOUNT DUE:                PHP %10.2f%n",
            finalTotal
        ));

        out.append(payment.getPaymentDetails()).append("\n");

        out.append("==============================================\n");
        out.append("           THANK YOU! COME AGAIN!             \n");
        out.append("==============================================\n");

        return out.toString();
    }
}
