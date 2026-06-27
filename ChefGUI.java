package phase1;

import javax.swing.*;
import java.awt.*;

public class ChefGUI {

    private Chef chef;
    private Manager manager;

    public ChefGUI(Chef chef, Manager manager) {
        this.chef = chef;
        this.manager = manager;
    }

    public void show() {
        JFrame frame = new JFrame("Chef Menu");
        frame.setSize(400, 350);
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel("Chef: " + chef.getName(), SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        frame.add(title, BorderLayout.NORTH);

        JButton viewOrdersBtn = new JButton("View All Orders");
        JButton prepareOrderBtn = new JButton("Prepare an Order");
        JButton manageIngredientsBtn = new JButton("Manage Dish Ingredients");
        JButton displayInfoBtn = new JButton("Display My Info");
        JButton backBtn = new JButton("Back");

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 60));
        panel.add(viewOrdersBtn);
        panel.add(prepareOrderBtn);
        panel.add(manageIngredientsBtn);
        panel.add(displayInfoBtn);
        panel.add(backBtn);
        frame.add(panel, BorderLayout.CENTER);

        viewOrdersBtn.addActionListener(e -> RestaurantGUI.showResultsFrame("All Orders", manager.getAllOrdersAsString()));

        prepareOrderBtn.addActionListener(e -> {
            String orderID = JOptionPane.showInputDialog(frame, "Enter Order ID to prepare:");
            if (orderID != null && !orderID.isEmpty()) {
                Order order = manager.searchOrder(orderID);
                if (order != null) {
                    chef.prepareOrder(order);
                    JOptionPane.showMessageDialog(frame, "Order " + orderID + " is ready!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Order not found", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        manageIngredientsBtn.addActionListener(e -> {
            JTextField dishIDField = new JTextField();
            JTextField ingredientsField = new JTextField();
            Object[] fields = {"Dish ID:", dishIDField, "New Ingredients:", ingredientsField};
            int result = JOptionPane.showConfirmDialog(frame, fields, "Manage Ingredients", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                Dish dish = manager.getMenu().searchDish(dishIDField.getText());
                if (dish != null) {
                    chef.manageIngredients(dish, ingredientsField.getText());
                    JOptionPane.showMessageDialog(frame, "Ingredients updated for " + dish.getName());
                } else {
                    JOptionPane.showMessageDialog(frame, "Dish not found", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        displayInfoBtn.addActionListener(e -> {
            String info = "Chef: " + chef.getName() + "\n"
                        + "ID: " + chef.getEmployeeID() + "\n"
                        + "Specialty: " + chef.getSpecialty() + "\n"
                        + "Salary: " + chef.getSalary();
            RestaurantGUI.showResultsFrame("Chef Info", info);
        });

        backBtn.addActionListener(e -> frame.dispose());

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}