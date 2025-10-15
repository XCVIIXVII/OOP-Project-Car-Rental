package carrental.service;

import carrental.model.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class PaymentService {

    private final Map<String, Payment> payments = new LinkedHashMap<>();
    private final AtomicInteger counter = new AtomicInteger(5000);

    public Payment processPayment(Rental rental, String mode) {
        double amount = rental.calculateCost();
        String pid = "P" + counter.incrementAndGet();
        Payment p = new Payment(pid, rental, amount, mode);
        payments.put(pid, p);
        return p;
    }

    public Receipt generateReceipt(Payment p) {
        return new Receipt("RCP" + p.getPaymentId(), p);
    }

    public double getTotalRevenue() {
        return payments.values().stream().mapToDouble(Payment::getAmount).sum();
    }

    public Payment findPaymentByRental(Rental rental) {   // NEW
        return payments.values()
                .stream()
                .filter(p -> p.getRental().equals(rental))
                .findFirst()
                .orElse(null);
    }
}