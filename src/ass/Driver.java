package ass;
public class Driver extends Person {
    private String licenseNo;

    public Driver() {
        this(" ", " ", " ", " ", " ");
    }

    public Driver(String id, String name, String phone, String email, String licenseNo) {
        super(id, name, phone, email);
        this.licenseNo = licenseNo;
    }

    @Override
    public String getRole() { return "Driver"; }

    public String getLicenseNo() { return licenseNo; }
    public void setLicenseNo(String licenseNo) { this.licenseNo = licenseNo; }

    public void saveToFile() {
        String line = id + "," + name + "," + phone + "," + email + "," + licenseNo;
        FileHelper.writeLine("drivers.txt", line);
    }

    public void displayDriver() {
        System.out.println("Driver: " + id + " | " + name + " | " + phone + " | " + email + " | License: " + licenseNo);
    }
}
