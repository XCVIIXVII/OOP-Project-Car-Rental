package carrental.model;

public class Car {
    private final String regNo;
    private final String brand;
    private final String model;
    private double dailyPrice;
    private boolean available;

    public Car(String regNo, String brand, String model, double dailyPrice) {
        this.regNo = regNo;
        this.brand = brand;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.available = true;
    }
    public String getRegNo() { return regNo; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getDailyPrice() { return dailyPrice; }
    public boolean isAvailable() { return available; }
    public void setDailyPrice(double dailyPrice) { this.dailyPrice = dailyPrice; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return regNo + " - " + brand + " " + model + " (RM" + dailyPrice + "/day) "
                + (available ? "Available" : "Rented");
    }
}