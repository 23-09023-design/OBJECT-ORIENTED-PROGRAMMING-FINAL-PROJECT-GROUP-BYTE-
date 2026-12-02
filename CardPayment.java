
class CardPayment extends Payment {
    private final String cardType;

    public CardPayment(double due, String cardType) {
        super(due);
        this.cardType = cardType;
    }

    @Override
    public boolean processPayment() {
        return cardType.equals("Debit")
                || cardType.equals("Credit");
    }

    @Override
    public String getPaymentDetails() {
        return "Payment Method: " + cardType + " Card";
    }
}
