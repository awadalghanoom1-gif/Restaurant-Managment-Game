package phase1;

import javax.swing.*;
import java.awt.*;

public class ManagerGUI {

    private Manager manager;

    public ManagerGUI(Manager manager) {
        this.manager = manager;
    }

    public void show() {
        JFrame frame = new JFrame("Manager Menu");
        frame.setSize(450, 500);
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel("Manager: " + manager.getName(), SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        frame.add(title, BorderLayout.NORTH);

        JButton viewChefsBtn = new JButton("View All Chefs");
        JButton viewWaitersBtn = new JButton("View All Waiters");
        JButton viewMenuBtn = new JButton("View Menu");
        JButton addChefBtn = new JButton("Add Chef");
        JButton removeChefBtn = new JButton("Remove Chef");
        JButton setChefSalaryBtn = new JButton("Set Chef Salary");
        JButton addWaiterBtn = new JButton("Add Waiter");
        JButton removeWaiterBtn = new JButton("Remove Waiter");
        JButton setWaiterSalaryBtn = new JButton("Set Waiter Salary");
        JButton saveOrdersBtn = new JButton("Save Orders to File");
        JButton displayInfoBtn = new JButton("Display My Info");
        JButton backBtn = new JButton("Back");

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        panel.add(viewChefsBtn);
        panel.add(viewWaitersBtn);
        panel.add(viewMenuBtn);
        panel.add(addChefBtn);
        panel.add(removeChefBtn);
        panel.add(setChefSalaryBtn);
        panel.add(addWaiterBtn);
        panel.add(removeWaiterBtn);
        panel.add(setWaiterSalaryBtn);
        panel.add(saveOrdersBtn);
        panel.add(displayInfoBtn);
        panel.add(backBtn);
        frame.add(panel, BorderLayout.CENTER);

        viewChefsBtn.addActionListener(e -> {
            String result = "";
            for (int i = 0; i < manager.getChefs().getSize(); i++) {
                Chef c = manager.getChefs().get(i);
                result += "Chef: " + c.getName() + "\n"
                        + "ID: " + c.getEmployeeID() + "\n"
                        + "Specialty: " + c.getSpecialty() + "\n"
                        + "Salary: " + c.getSalary() + "\n"
                        + "--------------------------\n";
            }
            if (result.isEmpty()) result = "No chefs yet";
            RestaurantGUI.showResultsFrame("All Chefs", result);
        });

        viewWaitersBtn.addActionListener(e -> {
            String result = "";
            for (int i = 0; i < manager.getWaiters().getSize(); i++) {
                Waiter w = manager.getWaiters().get(i);
                result += "Waiter: " + w.getName() + "\n"
                        + "ID: " + w.getEmployeeID() + "\n"
                        + "Tips: " + w.getTips() + " SAR\n"
                        + "Salary: " + w.getSalary() + "\n"
                        + "--------------------------\n";
            }
            if (result.isEmpty()) result = "No waiters yet";
            RestaurantGUI.showResultsFrame("All Waiters", result);
        });

        viewMenuBtn.addActionListener(e -> RestaurantGUI.showResultsFrame("Menu", manager.getMenu().getMenuAsString()));

        addChefBtn.addActionListener(e -> {
            JTextField nameF = new JTextField();
            JTextField ageF = new JTextField();
            JTextField phoneF = new JTextField();
            JTextField idF = new JTextField();
            JTextField salaryF = new JTextField();
            JTextField specialtyF = new JTextField();
            Object[] fields = {
                "Name:", nameF, "Age:", ageF, "Phone:", phoneF,
                "Employee ID:", idF, "Salary:", salaryF, "Specialty:", specialtyF
            };
            int result = JOptionPane.showConfirmDialog(frame, fields, "Add Chef", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                try {
                    manager.addChef(new Chef(nameF.getText(), Integer.parseInt(ageF.getText()),
                            phoneF.getText(), idF.getText(), Double.parseDouble(salaryF.getText()),
                            specialtyF.getText()));
                    JOptionPane.showMessageDialog(frame, "Chef added successfully!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid input: age and salary must be numbers", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        removeChefBtn.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(frame, "Enter Chef Employee ID to remove:");
            if (id != null && !id.isEmpty()) {
                boolean removed = manager.removeChef(id);
                if (removed) {
                    JOptionPane.showMessageDialog(frame, "Chef removed successfully!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Chef not found", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        setChefSalaryBtn.addActionListener(e -> {
            JTextField idF = new JTextField();
            JTextField salaryF = new JTextField();
            Object[] fields = {"Chef Employee ID:", idF, "New Salary:", salaryF};
            int result = JOptionPane.showConfirmDialog(frame, fields, "Set Chef Salary", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                try {
                    manager.setChefSalary(idF.getText(), Double.parseDouble(salaryF.getText()));
                    JOptionPane.showMessageDialog(frame, "Salary updated successfully!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid salary input", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        addWaiterBtn.addActionListener(e -> {
            JTextField nameF = new JTextField();
            JTextField ageF = new JTextField();
            JTextField phoneF = new JTextField();
            JTextField idF = new JTextField();
            JTextField salaryF = new JTextField();
            Object[] fields = {
                "Name:", nameF, "Age:", ageF, "Phone:", phoneF,
                "Employee ID:", idF, "Salary:", salaryF
            };
            int result = JOptionPane.showConfirmDialog(frame, fields, "Add Waiter", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                try {
                    manager.addWaiter(new Waiter(nameF.getText(), Integer.parseInt(ageF.getText()),
                            phoneF.getText(), idF.getText(), Double.parseDouble(salaryF.getText())));
                    JOptionPane.showMessageDialog(frame, "Waiter added successfully!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid input: age and salary must be numbers", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        removeWaiterBtn.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(frame, "Enter Waiter Employee ID to remove:");
            if (id != null && !id.isEmpty()) {
                boolean removed = manager.removeWaiter(id);
                if (removed) {
                    JOptionPane.showMessageDialog(frame, "Waiter removed successfully!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Waiter not found", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        setWaiterSalaryBtn.addActionListener(e -> {
            JTextField idF = new JTextField();
            JTextField salaryF = new JTextField();
            Object[] fields = {"Waiter Employee ID:", idF, "New Salary:", salaryF};
            int result = JOptionPane.showConfirmDialog(frame, fields, "Set Waiter Salary", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                try {
                    manager.setWaiterSalary(idF.getText(), Double.parseDouble(salaryF.getText()));
                    JOptionPane.showMessageDialog(frame, "Salary updated successfully!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid salary input", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        saveOrdersBtn.addActionListener(e -> {
            manager.saveOrdersToFile("orders.ser");
            JOptionPane.showMessageDialog(frame, "Orders saved successfully!");
        });

        displayInfoBtn.addActionListener(e -> {
            String info = "Manager: " + manager.getName() + "\n"
                        + "ID: " + manager.getEmployeeID() + "\n"
                        + "Restaurant: " + manager.getRestaurantName() + "\n"
                        + "Salary: " + manager.getSalary();
            RestaurantGUI.showResultsFrame("Manager Info", info);
        });

        backBtn.addActionListener(e -> frame.dispose());

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}