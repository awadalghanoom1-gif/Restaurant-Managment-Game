package phase1;

import javax.swing.*;
import java.awt.*;

public class CustomerGUI {

    private Customer customer;
    private Manager manager;

    public CustomerGUI(Customer customer, Manager manager) {
        this.customer = customer;
        this.manager = manager;
    }

    public void show() {
        JFrame frame = new JFrame("Customer Menu");
        frame.setSize(400, 400);
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel("Customer: " + customer.getName(), SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        frame.add(title, BorderLayout.NORTH);

        JButton browseMenuBtn = new JButton("Browse Menu");
        JButton placeOrderBtn = new JButton("Place an Order");
        JButton payBillBtn = new JButton("Pay Bill");
        JButton leaveReviewBtn = new JButton("Leave a Review");
        JButton displayInfoBtn = new JButton("Display My Info");
        JButton backBtn = new JButton("Back");

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 60));
        panel.add(browseMenuBtn);
        panel.add(placeOrderBtn);
        panel.add(payBillBtn);
        panel.add(leaveReviewBtn);
        panel.add(displayInfoBtn);
        panel.add(backBtn);
        frame.add(panel, BorderLayout.CENTER);

        browseMenuBtn.addActionListener(e -> RestaurantGUI.showResultsFrame("Menu", manager.getMenu().getMenuAsString()));

        placeOrderBtn.addActionListener(e -> {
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
                    Order newOrder = customer.placeOrder(dishes);
                    manager.addOrder(newOrder);
                    JOptionPane.showMessageDialog(frame, "Order " + newOrder.getOrderID() + " placed!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid number input", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (InvalidOrderException ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        payBillBtn.addActionListener(e -> {
            String orderID = JOptionPane.showInputDialog(frame, "Enter Order ID:");
            if (orderID != null && !orderID.isEmpty()) {
                Order order = manager.searchOrder(orderID);
                if (order != null) {
                    customer.payBill(order);
                    JOptionPane.showMessageDialog(frame, customer.getName() + " paid " + order.calculateTotal() + " SAR");
                } else {
                    JOptionPane.showMessageDialog(frame, "Order not found", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        leaveReviewBtn.addActionListener(e -> {
            String[] options = {"Personal Review", "Review a Dish"};
            int choice = JOptionPane.showOptionDialog(frame, "What would you like to review?",
                    "Leave a Review", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                    null, options, options[0]);
            if (choice == 0) {
                String review = JOptionPane.showInputDialog(frame, "Enter your review:");
                if (review != null && !review.isEmpty()) {
                    customer.leaveReview(review);
                    JOptionPane.showMessageDialog(frame, "Review added!");
                }
            } else if (choice == 1) {
                JTextField dishIDField = new JTextField();
                JTextField reviewField = new JTextField();
                Object[] fields = {"Dish ID:", dishIDField, "Your Review:", reviewField};
                int result = JOptionPane.showConfirmDialog(frame, fields, "Review a Dish", JOptionPane.OK_CANCEL_OPTION);
                if (result == JOptionPane.OK_OPTION) {
                    Dish dish = manager.getMenu().searchDish(dishIDField.getText());
                    if (dish != null) {
                        dish.leaveReview(reviewField.getText());
                        JOptionPane.showMessageDialog(frame, "Review added for " + dish.getName());
                    } else {
                        JOptionPane.showMessageDialog(frame, "Dish not found", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        displayInfoBtn.addActionListener(e -> {
            String info = "Customer: " + customer.getName() + "\n"
                        + "ID: " + customer.getCustomerID() + "\n"
                        + "Phone: " + customer.getPhoneNumber();
            RestaurantGUI.showResultsFrame("Customer Info", info);
        });

        backBtn.addActionListener(e -> frame.dispose());

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}