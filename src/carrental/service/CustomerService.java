package carrental.service;
import carrental.model.Customer;
import java.util.*;

public class CustomerService {
    private final Map<String, Customer> customers = new LinkedHashMap<>();

    public CustomerService() { // seed
        addCustomer(new Customer("C100", "Jun Kit", "1234567890"));
        addCustomer(new Customer("C101", "Nazmi", "0987654321"));
    }
    public void addCustomer(Customer c) { customers.put(c.getId(), c); }
    public Customer find(String id) { return customers.get(id); }
    public List<Customer> getAll() { return new ArrayList<>(customers.values()); }
}