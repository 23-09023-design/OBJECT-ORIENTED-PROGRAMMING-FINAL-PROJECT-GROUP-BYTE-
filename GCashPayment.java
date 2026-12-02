
class GCashPayment extends Payment {
    private final String referenceNumber;

    public GCashPayment(double due, String referenceNumber) {
        super(due);
        this.referenceNumber = referenceNumber.trim();
    }

    @Override
    public boolean processPayment() {
        return !referenceNumber.isEmpty();
    }

    @Override
    public String getPaymentDetails() {
        return "Payment Method: GCash\nReference Number: "
                + referenceNumber;
    }
}
