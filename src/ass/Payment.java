package ass;
public abstract class Payment {
    protected String paymentId;
    protected double amount;
    protected String status;

    public Payment() {
        this(" ", 0.0, "Pending");
    }

    public Payment(String paymentId, double amount, String status) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.status = status;
    }

    public String getPaymentId() { return paymentId; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }

    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setStatus(String status) { this.status = status; }

    public abstract void saveToFile();
    public abstract void displayPayment();
}
