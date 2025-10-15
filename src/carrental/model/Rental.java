package carrental.model;
import java.time.LocalDate;

public class Rental {
    private final String rentalId;
    private final Customer customer;
    private final Car car;
    private final LocalDate startDate;
    private final int days;
    private boolean returned;

    public Rental(String rentalId, Customer customer, Car car, LocalDate startDate, int days) {
        this.rentalId = rentalId;
        this.customer = customer;
        this.car = car;
        this.startDate = startDate;
        this.days = days;
        this.returned = false;
    }
    public String getRentalId() { return rentalId; }
    public Customer getCustomer() { return customer; }
    public Car getCar() { return car; }
    public LocalDate getStartDate() { return startDate; }
    public int getDays() { return days; }
    public boolean isReturned() { return returned; }
    public void markReturned() { this.returned = true; }

    public double calculateCost() {
        return days * car.getDailyPrice();
    }

    @Override
    public String toString() {
        return rentalId + " – " + car.getBrand() + " " + car.getModel() +
                " (" + car.getRegNo() + ")  " + days + " day(s)  " +
                (returned ? "[Returned]" : "[Active]");
    }
}