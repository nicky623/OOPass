package ass;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Rental {
    private String rentalId;
    private Customer customer;
    private Bus bus;
    private LocalDate startDate;
    private int days;
    private LocalDate returnDate;
    private double totalPrice;

    public Rental() {
        this(" ", new Customer(), new Bus(), LocalDate.now(), 0);
    }

    public Rental(String rentalId, Customer customer, Bus bus, LocalDate startDate, int days) {
        this.rentalId = rentalId;
        this.customer = customer;
        this.bus = bus;
        this.startDate = startDate;
        this.days = days;
        this.returnDate = startDate.plusDays(days);
        this.totalPrice = bus.getPricePerDay() * days;
    }

    public String getRentalId() { return rentalId; }
    public Customer getCustomer() { return customer; }
    public Bus getBus() { return bus; }
    public LocalDate getStartDate() { return startDate; }
    public int getDays() { return days; }
    public LocalDate getReturnDate() { return returnDate; }
    public double getTotalPrice() { return totalPrice; }

    public void setRentalId(String rentalId) { this.rentalId = rentalId; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public void setBus(Bus bus) { this.bus = bus; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setDays(int days) { this.days = days; }

    public void saveToFile() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String line = rentalId + "," + customer.getId() + "," + bus.getBusId() + ","
                + startDate.format(fmt) + "," + days + ","
                + returnDate.format(fmt) + "," + totalPrice;
        FileHelper.writeLine("rentals.txt", line);
    }

    public void displayRental() {
        System.out.println("Rental " + rentalId + ": "
                + customer.getName() + " rented " + bus.getModel()
                + " | From " + startDate + " to " + returnDate
                + " | Total RM " + totalPrice);
    }
}
