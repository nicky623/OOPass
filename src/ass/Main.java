package ass;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final RentalService service = new RentalService();
    private static final DateTimeFormatter ISO_DATE = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter RENT_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        System.out.println("=== Vehicle Rental System ===");
        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) adminLogin();
            else if (choice.equals("2")) customerMenu();
            else if (choice.equals("3")) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. Enter 1, 2 or 3.");
            }
        }
    }

    // ---------------- ADMIN ----------------
    private static void adminLogin() {
        System.out.print("Admin username: ");
        String user = sc.nextLine().trim();
        System.out.print("Admin password: ");
        String pass = sc.nextLine().trim();

        // admins.txt expected format: id,name,phone,email,username,password  OR username,password
        if (FileHelper.checkLogin("admins.txt", user, pass)) {
            System.out.println("✅ Admin login successful.");
            adminMenu();
        } else {
            System.out.println("❌ Invalid admin credentials.");
        }
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Bus + Assign Driver");
            System.out.println("2. Show Rental History");
            System.out.println("3. Back");
            System.out.print("Choose: ");
            String ch = sc.nextLine().trim();

            if (ch.equals("1")) addBus();
            else if (ch.equals("2")) service.showRentalHistory();
            else if (ch.equals("3")) return;
            else System.out.println("Invalid choice.");
        }
    }

    private static void addBus() {
        try {
            System.out.print("Bus ID (e.g. B001): ");
            String busId = sc.nextLine().trim();
            if (!busId.matches("B\\d{3}")) {
                System.out.println("Invalid Bus ID format. Must be like B001.");
                return;
            }

            System.out.print("Model (e.g. Toyota Coaster): ");
            String model = sc.nextLine().trim();
            if (model.isEmpty()) { System.out.println("Model cannot be empty."); return; }

            System.out.print("Rate per day (numeric): ");
            String rateS = sc.nextLine().trim();
            double rate;
            try { rate = Double.parseDouble(rateS); if (rate <= 0) throw new NumberFormatException(); }
            catch (NumberFormatException ex) { System.out.println("Invalid rate."); return; }

            // driver details
            System.out.print("Driver ID (12 digits): ");
            String did = sc.nextLine().trim();
            if (!did.matches("\\d{12}")) { System.out.println("Invalid driver ID."); return; }

            System.out.print("Driver name: ");
            String dname = sc.nextLine().trim();
            if (dname.isEmpty()) { System.out.println("Driver name required."); return; }

            System.out.print("Driver phone (011-59578082 or 01159578082): ");
            String dphone = sc.nextLine().trim();
            if (!validPhone(dphone)) { System.out.println("Invalid phone."); return; }

            System.out.print("Driver email: ");
            String demail = sc.nextLine().trim();
            if (!validEmail(demail)) { System.out.println("Invalid email."); return; }

            System.out.print("Driver license (e.g. A1234567): ");
            String dlic = sc.nextLine().trim();
            if (!dlic.matches("[A-Z]\\d{7}")) { System.out.println("Invalid license."); return; }

            Driver d = new Driver(did, dname, dphone, demail, dlic);
            d.saveToFile(); // persist driver

            Bus b = new Bus(busId, model, rate, d);
            service.addBus(b); // persist bus via service
            System.out.println("✅ Bus and driver saved.");
        } catch (Exception ex) {
            System.out.println("Error adding bus: " + ex.getMessage());
        }
    }

    // ---------------- CUSTOMER ----------------
    private static void customerMenu() {
        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Back");
            System.out.print("Choose: ");
            String ch = sc.nextLine().trim();

            if (ch.equals("1")) customerRegister();
            else if (ch.equals("2")) customerLogin();
            else if (ch.equals("3")) return;
            else System.out.println("Invalid choice.");
        }
    }

    private static void customerRegister() {
        try {
            System.out.print("Customer ID (12 digits): ");
            String id = sc.nextLine().trim();
            if (!id.matches("\\d{12}")) { System.out.println("Invalid ID."); return; }

            System.out.print("Name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) { System.out.println("Name required."); return; }

            System.out.print("Phone (011-59578082 or 01159578082): ");
            String phone = sc.nextLine().trim();
            if (!validPhone(phone)) { System.out.println("Invalid phone."); return; }

            System.out.print("Email: ");
            String email = sc.nextLine().trim();
            if (!validEmail(email)) { System.out.println("Invalid email."); return; }

            System.out.print("Password (min 3 chars): ");
            String pw = sc.nextLine();
            if (pw.length() < 3) { System.out.println("Password too short."); return; }

            Customer c = new Customer(id, name, phone, email, pw);
            service.registerCustomer(c);
            System.out.println("✅ Registered. Please login.");
        } catch (Exception ex) {
            System.out.println("Registration error: " + ex.getMessage());
        }
    }

    private static void customerLogin() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine().trim();
        System.out.print("Enter Password: ");
        String pw = sc.nextLine();

        Customer cust = service.loginCustomer(id, pw);
        if (cust == null) {
            System.out.println("❌ Invalid ID or password. Please register first.");
            return;
        }

        System.out.println("✅ Welcome, " + cust.getName() + "!");
        customerActions(cust);
    }

    private static void customerActions(Customer customer) {
        while (true) {
            System.out.println("\n--- CUSTOMER ACTIONS ---");
            System.out.println("1. Rent Bus");
            System.out.println("2. My Rental History");
            System.out.println("3. Logout");
            System.out.print("Choose: ");
            String ch = sc.nextLine().trim();

            if (ch.equals("1")) rentBus(customer);
            else if (ch.equals("2")) showCustomerHistory(customer);
            else if (ch.equals("3")) return;
            else System.out.println("Invalid choice.");
        }
    }

    private static void rentBus(Customer customer) {
        try {
            service.showAllBuses();
            System.out.print("Enter Bus ID to rent: ");
            String bid = sc.nextLine().trim();
            Bus bus = service.findBusById(bid);
            if (bus == null) { System.out.println("Bus not found."); return; }

            System.out.print("Start date (YYYY-MM-DD): ");
            String sDate = sc.nextLine().trim();
            LocalDate start;
            try { start = LocalDate.parse(sDate, ISO_DATE); }
            catch (DateTimeParseException ex) { System.out.println("Invalid date format."); return; }

            System.out.print("How many days to rent? ");
            String daysS = sc.nextLine().trim();
            int days;
            try { days = Integer.parseInt(daysS); if (days <= 0) throw new NumberFormatException(); }
            catch (NumberFormatException ex) { System.out.println("Invalid days."); return; }

            double amount = bus.getPricePerDay() * days;
            System.out.printf("Total amount: RM %.2f%n", amount);

            // Payment
            System.out.println("Choose payment method: 1=Cash  2=Credit Card  3=Online Banking");
            System.out.print("Choose: ");
            String payOpt = sc.nextLine().trim();
            String paymentId = "P" + System.currentTimeMillis();
            Payment payment = null;

            if (payOpt.equals("1")) {
                System.out.print("Enter cash received (numeric): ");
                String cashS = sc.nextLine().trim();
                double cashReceived;
                try { cashReceived = Double.parseDouble(cashS); }
                catch (NumberFormatException ex) { System.out.println("Invalid amount."); return; }
                double change = cashReceived - amount;
                if (change < 0) { System.out.println("Not enough cash."); return; }

                Cash cash = new Cash(paymentId, amount, "Completed", cashReceived, change);
                cash.saveToFile();
                cash.displayPayment();
                payment = cash;
            }
            else if (payOpt.equals("2")) {
                System.out.print("Card number (1234 1234 1234 1234 or 16 digits): ");
                String card = sc.nextLine().trim();
                if (!card.matches("\\d{4} \\d{4} \\d{4} \\d{4}") && !card.matches("\\d{16}")) {
                    System.out.println("Invalid card number format."); return;
                }
                System.out.print("CCV (3 digits): ");
                String ccv = sc.nextLine().trim();
                if (!ccv.matches("\\d{3}")) { System.out.println("Invalid CCV."); return; }

                System.out.print("Expiry (MM/yy): ");
                String exp = sc.nextLine().trim();
                if (!validExpiry(exp)) { System.out.println("Invalid or expired card."); return; }

                // store minimal credit record (holder = customer name)
                CreditCard cc = new CreditCard(paymentId, amount, "Completed", card, customer.getName());
                cc.saveToFile();
                cc.displayPayment();
                payment = cc;
            }
            else if (payOpt.equals("3")) {
                System.out.print("Bank name: ");
                String bank = sc.nextLine().trim();
                System.out.print("Account number / username: ");
                String acc = sc.nextLine().trim();
                // (You may add credential checks if desired)
                OnlineBanking onb = new OnlineBanking(paymentId, amount, "Completed", bank, acc);
                onb.saveToFile();
                onb.displayPayment();
                payment = onb;
            } else {
                System.out.println("Invalid payment choice."); return;
            }

            // Create rental and persist
            String rentalId = "R" + System.currentTimeMillis();
            Rental r = new Rental(rentalId, customer, bus, start, days);
            service.rentBus(rentalId, customer, bus, start, days); // service will save rental to file
            r.saveToFile(); // ensure rental is persisted
            // Receipt
            Receipt rc = new Receipt("RC" + System.currentTimeMillis(), payment, LocalDateTime.now());
            rc.saveToFile();
            rc.displayReceipt();

            System.out.println("✅ Rental completed. Return date: " + r.getReturnDate().format(RENT_FMT));

        } catch (Exception ex) {
            System.out.println("Error while renting: " + ex.getMessage());
        }
    }

    private static void showCustomerHistory(Customer customer) {
        List<Rental> all = service.getRentals();
        System.out.println("\n--- Your Rentals ---");
        boolean any = false;
        for (Rental r : all) {
            if (r.getCustomer() != null && r.getCustomer().getId().equals(customer.getId())) {
                r.displayRental();
                any = true;
            }
        }
        if (!any) System.out.println("No rental history found.");
    }

    // --------- Simple inline validators (used at point of input) ----------
    private static boolean validPhone(String phone) {
        if (phone == null) return false;
        if (phone.matches("\\d{3}-\\d{7,8}")) return true;
        if (phone.matches("\\d{10,11}")) return true; // allow without dash
        return false;
    }

    private static boolean validEmail(String email) {
        if (email == null) return false;
        return email.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");
    }

    private static boolean validExpiry(String mmYY) {
        try {
            YearMonth ym = YearMonth.parse(mmYY, DateTimeFormatter.ofPattern("MM/yy"));
            return ym.isAfter(YearMonth.now());
        } catch (Exception ex) {
            return false;
        }
    }
}
