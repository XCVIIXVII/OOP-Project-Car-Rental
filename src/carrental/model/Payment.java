package carrental.model;

public class Payment {
    private final String paymentId;
    private final Rental rental;
    private final double amount;
    private final String mode; // cash or card

    public Payment(String paymentId, Rental rental, double amount, String mode) {
        this.paymentId = paymentId;
        this.rental = rental;
        this.amount = amount;
        this.mode = mode;
    }
    public String getPaymentId() { return paymentId; }
    public Rental getRental() { return rental; }
    public double getAmount() { return amount; }
    public String getMode() { return mode; }
}