package carrental.service;
import carrental.model.Car;
import java.util.*;

public class CarService {
    private final Map<String, Car> cars = new LinkedHashMap<>();

    public CarService() { // seed data
        addCar(new Car("S001", "Toyota", "Camry", 45));
        addCar(new Car("S002", "Honda", "Accord", 50));
        addCar(new Car("S003", "BMW", "320i", 70));
    }
    public void addCar(Car car) { cars.put(car.getRegNo(), car); }
    public List<Car> getAll() { return new ArrayList<>(cars.values()); }
    public List<Car> getAvailable() {
        return cars.values().stream().filter(Car::isAvailable).toList();
    }
    public Car find(String regNo) { return cars.get(regNo); }
}