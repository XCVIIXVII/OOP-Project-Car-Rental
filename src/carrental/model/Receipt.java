package carrental.model;

public class Receipt {
    private final String receiptId;
    private final Payment payment;

    public Receipt(String receiptId, Payment payment) {
        this.receiptId = receiptId;
        this.payment = payment;
    }
    public String getReceiptId() { return receiptId; }
    public Payment getPayment() { return payment; }

    public String getText() {
        return "Receipt #" + receiptId + "\n"
                + "Rental #" + payment.getRental().getRentalId() + "\n"
                + "Customer: " + payment.getRental().getCustomer().getName() + "\n"
                + "Car: " + payment.getRental().getCar().getRegNo() + "\n"
                + "Amount: RM" + payment.getAmount() + "\n"
                + "Mode: " + payment.getMode();
    }
}