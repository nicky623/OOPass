package ass;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * RentalService using text files as persistence.
 * Expects file formats:
 *  customers.txt -> id,name,phone,email,password
 *  drivers.txt   -> id,name,phone,email,licenseNo
 *  buses.txt     -> busId,model,pricePerDay,driverId
 *  rentals.txt   -> rentalId,customerId,busId,startDate(dd/MM/yyyy),days,returnDate(dd/MM/yyyy),totalPrice
 */
public class RentalService {
    private final List<Customer> customers = new ArrayList<>();
    private final List<Driver> drivers = new ArrayList<>();
    private final List<Bus> buses = new ArrayList<>();
    private final List<Rental> rentals = new ArrayList<>();

    private final DateTimeFormatter RENT_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public RentalService() {
        loadDrivers();
        loadCustomers();
        loadBuses();
        loadRentals();
    }

    // ---------------- Loaders ----------------
    private void loadCustomers() {
        List<String> lines = FileHelper.readAll("customers.txt");
        for (String ln : lines) {
            // id,name,phone,email,password
            String[] p = ln.split(",");
            if (p.length >= 5) {
                Customer c = new Customer(p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim(), p[4].trim());
                customers.add(c);
            }
        }
    }

    private void loadDrivers() {
        List<String> lines = FileHelper.readAll("drivers.txt");
        for (String ln : lines) {
            // id,name,phone,email,licenseNo
            String[] p = ln.split(",");
            if (p.length >= 5) {
                Driver d = new Driver(p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim(), p[4].trim());
                drivers.add(d);
            }
        }
    }

    private void loadBuses() {
        List<String> lines = FileHelper.readAll("buses.txt");
        // buses.txt format: busId,model,pricePerDay,driverId
        for (String ln : lines) {
            String[] p = ln.split(",");
            if (p.length >= 4) {
                String busId = p[0].trim();
                String model = p[1].trim();
                double price = 0.0;
                try { price = Double.parseDouble(p[2].trim()); } catch (Exception e) { /* default 0 */ }
                String driverId = p[3].trim();
                Driver driver = findDriverById(driverId);
                if (driver == null) {
                    // if driver not found, create placeholder driver with that id
                    driver = new Driver(driverId, "Unknown", "0-00000000", "unknown@example.com", "N/A");
                    drivers.add(driver);
                }
                Bus b = new Bus(busId, model, price, driver);
                buses.add(b);
            }
        }
    }

    private void loadRentals() {
        List<String> lines = FileHelper.readAll("rentals.txt");
        for (String ln : lines) {
            // rentalId,customerId,busId,startDate(dd/MM/yyyy),days,returnDate, totalPrice
            String[] p = ln.split(",");
            if (p.length >= 7) {
                String rentalId = p[0].trim();
                String custId = p[1].trim();
                String busId = p[2].trim();
                LocalDate start = null;
                try { start = LocalDate.parse(p[3].trim(), RENT_FMT); } catch (Exception e) { start = LocalDate.now(); }
                int days = 1;
                try { days = Integer.parseInt(p[4].trim()); } catch (Exception e) {}
                Customer cust = findCustomerById(custId);
                Bus bus = findBusById(busId);
                if (cust != null && bus != null) {
                    Rental r = new Rental(rentalId, cust, bus, start, days);
                    // totalPrice and returnDate are calculated in constructor
                    rentals.add(r);
                }
            }
        }
    }

    // ---------------- Finders ----------------
    public Customer findCustomerById(String id) {
        for (Customer c : customers) if (c.getId().equals(id)) return c;
        return null;
    }

    public Driver findDriverById(String id) {
        for (Driver d : drivers) if (d.getId().equals(id)) return d;
        return null;
    }

    public Bus findBusById(String id) {
        for (Bus b : buses) if (b.getBusId().equals(id)) return b;
        return null;
    }

    // ---------------- Customer APIs ----------------
    public void registerCustomer(Customer c) {
        // simple duplicate check
        if (findCustomerById(c.getId()) != null) {
            System.out.println("Customer with ID already exists: " + c.getId());
            return;
        }
        customers.add(c);
        c.saveToFile();
    }

    // <<-- FIXED: use getId() and getPassword(), not getCustomerId() (which didn't exist) -->> 
    public Customer loginCustomer(String id, String password) {
        for (Customer c : customers) {
            if (c.getId().equals(id) && c.getPassword().equals(password)) {
                return c;
            }
        }
        return null;
    }

    // ---------------- Bus / Admin APIs ----------------
    public void addBus(Bus bus) {
        if (findBusById(bus.getBusId()) != null) {
            System.out.println("Bus with that ID already exists: " + bus.getBusId());
            return;
        }
        buses.add(bus);
        bus.saveToFile();
    }

    public void showAllBuses() {
        if (buses.isEmpty()) {
            System.out.println("No buses found.");
            return;
        }
        System.out.println("Available buses:");
        for (Bus b : buses) {
            b.displayBus();
        }
    }

    // ---------------- Rental APIs ----------------
    public Rental rentBus(String rentalId, Customer customer, Bus bus, LocalDate startDate, int days) {
        // NOTE: Bus availability is not tracked in this simple implementation.
        // If you want availability, add a boolean flag to Bus and persist it.
        if (customer == null || bus == null) {
            System.out.println("Invalid customer or bus.");
            return null;
        }
        // Create rental
        Rental r = new Rental(rentalId, customer, bus, startDate, days);
        rentals.add(r);
        r.saveToFile();
        System.out.println("Rental saved: " + rentalId);
        return r;
    }

    public void showRentalHistory() {
        if (rentals.isEmpty()) {
            System.out.println("No rentals yet.");
            return;
        }
        System.out.println("--- Rental History ---");
        for (Rental r : rentals) r.displayRental();
    }

    // ---------------- Getters (for Main usage) ----------------
    public List<Customer> getCustomers() { return new ArrayList<>(customers); }
    public List<Driver> getDrivers() { return new ArrayList<>(drivers); }
    public List<Bus> getBuses() { return new ArrayList<>(buses); }
    public List<Rental> getRentals() { return new ArrayList<>(rentals); }
}
