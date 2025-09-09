package ass;
public class Cash extends Payment {
    private double cashReceived;
    private double change;

    public Cash() {
        this(" ", 0.0, "Pending", 0.0, 0.0);
    }

    public Cash(String paymentId, double amount, String status, double cashReceived, double change) {
        super(paymentId, amount, status);
        this.cashReceived = cashReceived;
        this.change = change;
    }

    public double getCashReceived() { return cashReceived; }
    public double getChange() { return change; }

    public void setCashReceived(double cashReceived) { this.cashReceived = cashReceived; }
    public void setChange(double change) { this.change = change; }

    @Override
    public void saveToFile() {
        String line = paymentId + "," + amount + "," + status + "," + cashReceived + "," + change;
        FileHelper.writeLine("payments_cash.txt", line);
    }

    @Override
    public void displayPayment() {
        System.out.println("Cash Payment: " + paymentId + " | Amount RM " + amount +
                " | Received RM " + cashReceived + " | Change RM " + change +
                " | Status: " + status);
    }
}
