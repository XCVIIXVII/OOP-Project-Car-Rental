package carrental.ui;

import carrental.Main;
import carrental.model.*;
import carrental.service.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ManagerFrame extends JFrame {

    /* shared singleton services */
    private final CarService       carService      = Main.CAR_SVC;
    private final PaymentService   paymentService  = Main.PAY_SVC;

    public ManagerFrame(LoginFrame owner) {
        super("Manager Dashboard");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Cars", createCarPanel());
        tabs.add("Revenue", createRevenuePanel());
        add(tabs);

        setVisible(true);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                owner.setVisible(true);
            }
        });
    }

    private JPanel createCarPanel() {
        JPanel p = new JPanel(new BorderLayout());
        DefaultListModel<Car> model = new DefaultListModel<>();
        JList<Car> list = new JList<>(model);
        refreshCarList(model);
        p.add(new JScrollPane(list), BorderLayout.CENTER);

        JPanel south = new JPanel();
        JButton addBtn = new JButton("Add New Car");
        JButton priceBtn = new JButton("Change Price");
        south.add(addBtn);
        south.add(priceBtn);
        p.add(south, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            String reg = JOptionPane.showInputDialog("Registration:");
            String brand = JOptionPane.showInputDialog("Brand:");
            String modelS = JOptionPane.showInputDialog("Model:");
            String priceStr = JOptionPane.showInputDialog("Daily price (RM):");
            try {
                Car c = new Car(reg, brand, modelS, Double.parseDouble(priceStr));
                carService.addCar(c);
                refreshCarList(model);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        });
        priceBtn.addActionListener(e -> {
            Car selected = list.getSelectedValue();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Select car");
                return;
            }
            String newPrice = JOptionPane.showInputDialog("New daily price:", selected.getDailyPrice());
            try {
                selected.setDailyPrice(Double.parseDouble(newPrice));
                refreshCarList(model);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid number");
            }
        });
        return p;
    }

    private void refreshCarList(DefaultListModel<Car> model) {
        model.clear();
        carService.getAll().forEach(model::addElement);
    }

    private JPanel createRevenuePanel() {
        JPanel p = new JPanel(new BorderLayout());
        JLabel lbl = new JLabel("Total revenue: RM" + paymentService.getTotalRevenue(), SwingConstants.CENTER);
        lbl.setFont(new Font("Arial", Font.BOLD, 24));
        p.add(lbl, BorderLayout.CENTER);
        JButton refresh = new JButton("Refresh");
        p.add(refresh, BorderLayout.SOUTH);
        refresh.addActionListener(e ->
                lbl.setText("Total revenue: RM" + paymentService.getTotalRevenue()));
        return p;
    }
}