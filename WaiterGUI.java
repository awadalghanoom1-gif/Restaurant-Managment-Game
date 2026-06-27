package phase1;

import javax.swing.*;
import java.awt.*;

public class WaiterGUI {

    private Waiter waiter;
    private Manager manager;
    private Customer customer;

    public WaiterGUI(Waiter waiter, Manager manager, Customer customer) {
        this.waiter = waiter;
        this.manager = manager;
        this.customer = customer;
    }

    public void show() {
        JFrame frame = new JFrame("Waiter Menu");
        frame.setSize(400, 400);
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel("Waiter: " + waiter.getName(), SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        frame.add(title, BorderLayout.NORTH);

        JButton takeOrderBtn = new JButton("Take Order");
        JButton deliverOrderBtn = new JButton("Deliver Order");
        JButton viewTablesBtn = new JButton("View My Tables");
        JButton generateBillBtn = new JButton("Generate Bill");
        JButton displayInfoBtn = new JButton("Display My Info");
        JButton backBtn = new JButton("Back");

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 60));
        panel.add(takeOrderBtn);
        panel.add(deliverOrderBtn);
        panel.add(viewTablesBtn);
        panel.add(generateBillBtn);
        panel.add(displayInfoBtn);
        panel.add(backBtn);
        frame.add(panel, BorderLayout.CENTER);

        takeOrderBtn.addActionListener(e -> {
            String numStr = JOptionPane.showInputDialog(frame, manager.getMenu().getMenuAsString() + "\nHow many dishes?");
            if (numStr != null) {
                try {
                    int num = Integer.parseInt(numStr);
                    if (num <= 0) {
                        JOptionPane.showMessageDialog(frame, "You must order at least one dish", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    MyLinkedList<Dish> dishes = new MyLinkedList<>();
                    for (int i = 0; i < num; i++) {
                        String dID = JOptionPane.showInputDialog(frame, "Enter Dish ID " + (i + 1) + ":");
                        if (dID != null) {
                            Dish d = manager.getMenu().searchDish(dID);
                            if (d != null) {
                                dishes.add(d);
                            } else {
                                JOptionPane.showMessageDialog(frame, "Dish " + dID + " not found, skipped", "Warning", JOptionPane.WARNING_MESSAGE);
                            }
                        }
                    }
                    Order newOrder = waiter.takeOrder(customer, dishes);
                    manager.addOrder(newOrder);
                    JOptionPane.showMessageDialog(frame, "Order " + newOrder.getOrderID() + " added!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid number input", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (InvalidOrderException ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        deliverOrderBtn.addActionListener(e -> {
            String orderID = JOptionPane.showInputDialog(frame, "Enter Order ID to deliver:");
            if (orderID != null && !orderID.isEmpty()) {
                Order order = manager.searchOrder(orderID);
                if (order != null) {
                    waiter.deliverOrder(order);
                    JOptionPane.showMessageDialog(frame, "Order " + orderID + " delivered");
                } else {
                    JOptionPane.showMessageDialog(frame, "Order not found", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        viewTablesBtn.addActionListener(e -> {
            String result = "";
            for (int i = 0; i < waiter.getAssignedTables().getSize(); i++) {
                Table t = waiter.getAssignedTables().get(i);
                result += "Table " + t.getTableNumber()
                        + " | Capacity: " + t.getCapacity()
                        + " | " + (t.isOccupied() ? "Occupied" : "Available") + "\n";
            }
            if (result.isEmpty()) result = "No tables assigned";
            RestaurantGUI.showResultsFrame("My Tables", result);
        });

        generateBillBtn.addActionListener(e -> {
            String orderID = JOptionPane.showInputDialog(frame, "Enter Order ID:");
            if (orderID != null && !orderID.isEmpty()) {
                Order order = manager.searchOrder(orderID);
                if (order != null) {
                    double total = waiter.generateBill(order);
                    RestaurantGUI.showResultsFrame("Bill", order.getOrderAsString() + "\nTotal: " + total + " SAR");
                } else {
                    JOptionPane.showMessageDialog(frame, "Order not found", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        displayInfoBtn.addActionListener(e -> {
            String info = "Waiter: " + waiter.getName() + "\n"
                        + "ID: " + waiter.getEmployeeID() + "\n"
                        + "Tips: " + waiter.getTips() + " SAR\n"
                        + "Salary: " + waiter.getSalary();
            RestaurantGUI.showResultsFrame("Waiter Info", info);
        });

        backBtn.addActionListener(e -> frame.dispose());

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}