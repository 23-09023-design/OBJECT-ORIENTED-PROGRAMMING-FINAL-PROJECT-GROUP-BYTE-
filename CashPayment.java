
class CashPayment extends Payment {
    private final double cashReceived;
    private double change;

    public CashPayment(double due, double cashReceived) {
        super(due);
        this.cashReceived = cashReceived;
    }

    @Override
    public boolean processPayment() {
        if (cashReceived < getAmountDue()) {
            return false;
        }

        change = cashReceived - getAmountDue();
        return true;
    }

    public double getCashReceived() {
        return cashReceived;
    }

    public double getChange() {
        return change;
    }

    @Override
    public String getPaymentDetails() {
        return String.format(
            "Payment Method: Cash%nCash Received: PHP %.2f%nChange: PHP %.2f",
            cashReceived, change
        );
    }
}
