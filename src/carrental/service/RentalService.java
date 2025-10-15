package carrental.service;

import carrental.model.*;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class RentalService {

    private final Map<String, Rental> rentals = new LinkedHashMap<>();
    private final AtomicInteger counter = new AtomicInteger(1000);

    public Rental createRental(Customer c, Car car, LocalDate start, int days) {
        if (!car.isAvailable()) {
            throw new IllegalArgumentException("Car not available");
        }
        String id = "R" + counter.incrementAndGet();
        Rental r = new Rental(id, c, car, start, days);
        rentals.put(id, r);
        car.setAvailable(false);
        return r;
    }

    public List<Rental> getActiveRentals() {
        return rentals.values().stream().filter(r -> !r.isReturned()).toList();
    }

    public List<Rental> getAllRentals() {          // NEW
        return new ArrayList<>(rentals.values());
    }

    public Rental find(String id) {
        return rentals.get(id);
    }

    public void returnCar(String rentalId) {
        Rental r = rentals.get(rentalId);
        if (r == null) {
            throw new IllegalArgumentException("Invalid rental id");
        }
        r.markReturned();
        r.getCar().setAvailable(true);
    }
}