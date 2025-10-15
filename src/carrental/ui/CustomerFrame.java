package carrental.ui;

import carrental.Main;
import carrental.model.*;
import carrental.service.*;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class CustomerFrame extends JFrame {

    /* use the shared singleton services */
    private final CarService       carService      = Main.CAR_SVC;
    private final CustomerService  customerService = Main.CUST_SVC;
    private final RentalService    rentalService   = Main.RENTAL_SVC;
    private final PaymentService   paymentService  = Main.PAY_SVC;

    private Customer currentCustomer;

    public CustomerFrame(LoginFrame owner) {
        super("Customer Dashboard");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);

        chooseCustomer();
        if (currentCustomer == null) {
            dispose();
            owner.setVisible(true);
            return;
        }

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Browse Cars", createBrowsePanel());
        tabs.add("My Rentals", createRentalsPanel());
        add(tabs);

        setVisible(true);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                owner.setVisible(true);
            }
        });
    }

    private void chooseCustomer() {
        List<Customer> list = customerService.getAll();
        currentCustomer = (Customer) JOptionPane.showInputDialog(
                this, "Select your name:", "Customer Selection",
                JOptionPane.QUESTION_MESSAGE, null, list.toArray(), list.getFirst());
    }

    private JPanel createBrowsePanel() {
        JPanel p = new JPanel(new BorderLayout());
        DefaultListModel<Car> model = new DefaultListModel<>();
        JList<Car> carList = new JList<>(model);
        refreshAvailableCars(model);
        p.add(new JScrollPane(carList), BorderLayout.CENTER);

        JPanel south = new JPanel();
        JButton rentBtn = new JButton("Rent Selected Car");
        south.add(rentBtn);
        p.add(south, BorderLayout.SOUTH);

        rentBtn.addActionListener(e -> {
            Car c = carList.getSelectedValue();
            if (c == null) {
                JOptionPane.showMessageDialog(this, "Select car");
                return;
            }
            String daysStr = JOptionPane.showInputDialog("Number of days:");
            try {
                int days = Integer.parseInt(daysStr);
                Rental r = rentalService.createRental(currentCustomer, c, LocalDate.now(), days);
                JOptionPane.showMessageDialog(this,
                        "Rental created: " + r.getRentalId()
                                + "\nTotal cost: RM" + r.calculateCost());
                refreshAvailableCars(model);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid days");
            }
        });
        return p;
    }

    private void refreshAvailableCars(DefaultListModel<Car> model) {
        model.clear();
        carService.getAvailable().forEach(model::addElement);
    }

    private JPanel createRentalsPanel() {
        JPanel p = new JPanel(new BorderLayout());

        DefaultListModel<Rental> model = new DefaultListModel<>();
        JList<Rental> list = getRentalJList(model);
        refreshMyRentals(model);
        p.add(new JScrollPane(list), BorderLayout.CENTER);

        JPanel south = new JPanel();
        JButton refreshBtn = new JButton("Refresh");
        JButton payBtn     = new JButton("Pay / Print Receipt");
        JButton returnBtn  = new JButton("Return Car");
        south.add(refreshBtn);
        south.add(payBtn);
        south.add(returnBtn);
        p.add(south, BorderLayout.SOUTH);

        refreshBtn.addActionListener(e -> refreshMyRentals(model));

        payBtn.addActionListener(e -> {
            Rental r = list.getSelectedValue();
            if (r == null) { JOptionPane.showMessageDialog(this, "Select a rental"); return; }

            Payment pay = paymentService.findPaymentByRental(r);
            if (pay == null) {
                String mode = (String) JOptionPane.showInputDialog(
                        this, "Payment mode:", "Payment",
                        JOptionPane.QUESTION_MESSAGE, null,
                        new String[]{"Cash", "Card"}, "Cash");
                if (mode == null) return;
                pay = paymentService.processPayment(r, mode);
            }
            Receipt rcpt = paymentService.generateReceipt(pay);
            JOptionPane.showMessageDialog(this, rcpt.getText(), "Receipt", JOptionPane.INFORMATION_MESSAGE);
        });

        returnBtn.addActionListener(e -> {
            Rental r = list.getSelectedValue();
            if (r == null) { JOptionPane.showMessageDialog(this, "Select a rental"); return; }
            if (r.isReturned()) { JOptionPane.showMessageDialog(this, "Car already returned"); return; }

            rentalService.returnCar(r.getRentalId());
            JOptionPane.showMessageDialog(this, "Car returned. Thank you!");
            refreshMyRentals(model);
        });
        return p;
    }

    private JList<Rental> getRentalJList(DefaultListModel<Rental> model) {
        JList<Rental> list = new JList<>(model);
        list.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                                                          int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Rental r) {
                    setText(r.getRentalId() + " – " +
                            r.getCar().getBrand() + " " + r.getCar().getModel() +
                            " (" + r.getCar().getRegNo() + ")  " +
                            r.getDays() + " day(s)  " +
                            (r.isReturned() ? "[Returned]" : "[Active]"));
                }
                return this;
            }
        });
        return list;
    }

    private void refreshMyRentals(DefaultListModel<Rental> model) {
        model.clear();
        rentalService.getAllRentals().stream()
                .filter(r -> r.getCustomer().getId().equals(currentCustomer.getId()))
                .forEach(model::addElement);
    }

}