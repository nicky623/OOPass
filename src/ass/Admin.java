package ass;

public class Admin extends Person {
    private String username;
    private String password;

    public Admin() {
        this(" ", " ", " ", " ", " ", " ");
    }

    public Admin(String id, String name, String phone, String email, String username, String password) {
        super(id, name, phone, email);
        this.username = username;
        this.password = password;
    }

    @Override
    public String getRole() { return "Admin"; }

    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }

    public void saveToFile() {
        String line = username + "," + password;
        FileHelper.writeLine("admins.txt", line);
    }

    public void displayAdmin() {
        System.out.println("Admin: " + id + " | " + name + " | " + phone + " | " + email + " | username: " + username);
    }
}
