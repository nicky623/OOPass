package ass;
public class Bus {
    private String busId;
    private String model;
    private double pricePerDay;
    private Driver assignedDriver;

    public Bus() {
        this(" ", " ", 0.0, new Driver());
    }

    public Bus(String busId, String model, double pricePerDay, Driver assignedDriver) {
        this.busId = busId;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.assignedDriver = assignedDriver;
    }

    public String getBusId() { return busId; }
    public String getModel() { return model; }
    public double getPricePerDay() { return pricePerDay; }
    public Driver getAssignedDriver() { return assignedDriver; }

    public void setBusId(String busId) { this.busId = busId; }
    public void setModel(String model) { this.model = model; }
    public void setPricePerDay(double pricePerDay) { this.pricePerDay = pricePerDay; }
    public void setAssignedDriver(Driver assignedDriver) { this.assignedDriver = assignedDriver; }

    public void saveToFile() {
        String line = busId + "," + model + "," + pricePerDay + "," + assignedDriver.getId();
        FileHelper.writeLine("buses.txt", line);
    }

    public void displayBus() {
        System.out.println("Bus: " + busId + " | " + model + " | RM " + pricePerDay + "/day | Driver: " + assignedDriver.getName());
    }
}
