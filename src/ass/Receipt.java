package ass;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {
    private String receiptId;
    private Payment payment;
    private LocalDateTime dateTime;

    public Receipt() {
        this(" ", new Cash(), LocalDateTime.now());
    }

    public Receipt(String receiptId, Payment payment, LocalDateTime dateTime) {
        this.receiptId = receiptId;
        this.payment = payment;
        this.dateTime = dateTime;
    }

    public String getReceiptId() { return receiptId; }
    public Payment getPayment() { return payment; }
    public LocalDateTime getDateTime() { return dateTime; }

    public void setReceiptId(String receiptId) { this.receiptId = receiptId; }
    public void setPayment(Payment payment) { this.payment = payment; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public void saveToFile() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String line = receiptId + "," + payment.getPaymentId() + "," + payment.getAmount() + "," +
                      payment.getStatus() + "," + dateTime.format(fmt);
        FileHelper.writeLine("receipts.txt", line);
    }

    public void displayReceipt() {
        System.out.println("Receipt " + receiptId + " | Payment: " + payment.getPaymentId() +
                " | Amount RM " + payment.getAmount() + " | Status: " + payment.getStatus() +
                " | Date: " + dateTime);
    }
}
