package carrental.ui;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    public LoginFrame() {
        super("Car Rental System – Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300, 150);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(3, 1, 5, 5));
        JButton btnManager = new JButton("Login as Manager");
        JButton btnCustomer = new JButton("Login as Customer");
        JButton btnExit = new JButton("Exit");

        btnManager.addActionListener(e -> {
            new ManagerFrame(this);
            setVisible(false);
        });
        btnCustomer.addActionListener(e -> {
            new CustomerFrame(this);
            setVisible(false);
        });
        btnExit.addActionListener(e -> System.exit(0));

        add(btnManager);
        add(btnCustomer);
        add(btnExit);
    }
}