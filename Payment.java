
abstract class Payment {
    private final double amountDue;

    public Payment(double amountDue) {
        this.amountDue = amountDue;
    }

    public double getAmountDue() {
        return amountDue;
    }

    public abstract boolean processPayment();

    public abstract String getPaymentDetails();
}
