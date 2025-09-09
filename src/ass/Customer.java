package ass;

public class Customer extends Person {
    private String password;

    public Customer() {
        this(" ", " ", " ", " ", " ");
    }

    public Customer(String id, String name, String phone, String email, String password) {
        super(id, name, phone, email);
        this.password = password;
    }

    @Override
    public String getRole() { return "Customer"; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public void saveToFile() {
        String line = id + "," + name + "," + phone + "," + email + "," + password;
        FileHelper.writeLine("customers.txt", line);
    }

    public void displayCustomer() {
        System.out.println("Customer: " + id + " | " + name + " | " + phone + " | " + email);
    }
}
