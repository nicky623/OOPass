package ass;
public class OnlineBanking extends Payment {
    private String bankName;
    private String accountNo;

    public OnlineBanking() {
        this(" ", 0.0, "Pending", " ", " ");
    }

    public OnlineBanking(String paymentId, double amount, String status, String bankName, String accountNo) {
        super(paymentId, amount, status);
        this.bankName = bankName;
        this.accountNo = accountNo;
    }

    public String getBankName() { return bankName; }
    public String getAccountNo() { return accountNo; }

    public void setBankName(String bankName) { this.bankName = bankName; }
    public void setAccountNo(String accountNo) { this.accountNo = accountNo; }

    @Override
    public void saveToFile() {
        String line = paymentId + "," + amount + "," + status + "," + bankName + "," + accountNo;
        FileHelper.writeLine("payments_online.txt", line);
    }

    @Override
    public void displayPayment() {
        System.out.println("Online Banking Payment: " + paymentId + " | Amount RM " + amount +
                " | Bank: " + bankName + " | Acc: " + accountNo + " | Status: " + status);
    }
}
