package ass;

public class CreditCard extends Payment {
    private String cardNumber;
    private String cardHolder;

    public CreditCard() {
        this(" ", 0.0, "Pending", " ", " ");
    }

    public CreditCard(String paymentId, double amount, String status, String cardNumber, String cardHolder) {
        super(paymentId, amount, status);
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    public String getCardNumber() { return cardNumber; }
    public String getCardHolder() { return cardHolder; }

    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }
    public void setCardHolder(String cardHolder) { this.cardHolder = cardHolder; }

    @Override
    public void saveToFile() {
        String line = paymentId + "," + amount + "," + status + "," + cardNumber + "," + cardHolder;
        FileHelper.writeLine("payments_credit.txt", line);
    }

    @Override
    public void displayPayment() {
        System.out.println("CreditCard Payment: " + paymentId + " | Amount RM " + amount +
                " | Card: ****" + cardNumber.substring(cardNumber.length()-4) +
                " | Holder: " + cardHolder + " | Status: " + status);
    }
}
