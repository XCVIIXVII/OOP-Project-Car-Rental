package carrental;

import carrental.service.*;
import carrental.ui.LoginFrame;
import javax.swing.*;

public class Main {
    public static final CarService       CAR_SVC = new CarService();
    public static final CustomerService  CUST_SVC = new CustomerService();
    public static final RentalService    RENTAL_SVC = new RentalService();
    public static final PaymentService   PAY_SVC = new PaymentService();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}