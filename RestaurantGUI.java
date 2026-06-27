package phase1;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class RestaurantGUI {

    static Manager manager = new Manager("Khalid", 45, "0501111111", "10000", 15000, "The Restaurant");
    static Chef chef = new Chef("Ahmad", 35, "0501234567", "12345", 8000, "Italian");
    static Waiter waiter = new Waiter("Salem", 25, "0507654321", "12346", 5000);
    static Customer customer = new Customer("Ali", 22, "0509876543", "C001");

    public static void main(String[] args) {

        manager.addChef(chef);
        manager.addWaiter(waiter);

        manager.getMenu().addDish(new Dish("D001", "Pasta", 35.0, "Main course", "Pasta, Tomato, Cheese"));
        manager.getMenu().addDish(new Dish("D002", "Burger", 25.0, "Main course", "Beef, Bread, Lettuce"));
        manager.getMenu().addDish(new Dish("D003", "Salad", 15.0, "Appetizer", "Lettuce, Tomato, Cucumber"));
        manager.getMenu().addDish(new Dish("D004", "Ice Cream", 12.0, "Dessert", "Milk, Sugar, Vanilla"));

        waiter.assignTable(new Table(1, 4));
        waiter.assignTable(new Table(2, 2));

        try {
            manager.loadOrdersFromFile("orders.ser");
        } catch (IOException e) {
            System.out.println("No saved orders found, starting fresh");
        }

        SwingUtilities.invokeLater(() -> showMainFrame());
    }

    static void showMainFrame() {
        JFrame mainFrame = new JFrame("The Restaurant");
        mainFrame.setSize(400, 350);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Welcome to " + manager.getRestaurantName(), SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        mainFrame.add(titleLabel, BorderLayout.NORTH);

        JLabel chooseLabel = new JLabel("Who would you play as?", SwingConstants.CENTER);
        chooseLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton managerBtn = new JButton("Manager");
        JButton chefBtn = new JButton("Chef");
        JButton waiterBtn = new JButton("Waiter");
        JButton customerBtn = new JButton("Customer");

        managerBtn.setPreferredSize(new Dimension(150, 40));
        chefBtn.setPreferredSize(new Dimension(150, 40));
        waiterBtn.setPreferredSize(new Dimension(150, 40));
        customerBtn.setPreferredSize(new Dimension(150, 40));

        managerBtn.addActionListener(e -> new ManagerGUI(manager).show());
        chefBtn.addActionListener(e -> new ChefGUI(chef, manager).show());
        waiterBtn.addActionListener(e -> new WaiterGUI(waiter, manager, customer).show());
        customerBtn.addActionListener(e -> new CustomerGUI(customer, manager).show());

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 80, 20, 80));
        buttonPanel.add(managerBtn);
        buttonPanel.add(chefBtn);
        buttonPanel.add(waiterBtn);
        buttonPanel.add(customerBtn);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(chooseLabel, BorderLayout.NORTH);
        centerPanel.add(buttonPanel, BorderLayout.CENTER);

        mainFrame.add(centerPanel, BorderLayout.CENTER);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
    }

    public static void showResultsFrame(String title, String content) {
        JFrame resultsFrame = new JFrame(title);
        resultsFrame.setSize(500, 400);
        resultsFrame.setLayout(new BorderLayout());

        JTextArea textArea = new JTextArea(content);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        textArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(textArea);
        resultsFrame.add(scrollPane, BorderLayout.CENTER);

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> resultsFrame.dispose());
        JPanel btnPanel = new JPanel();
        btnPanel.add(closeBtn);
        resultsFrame.add(btnPanel, BorderLayout.SOUTH);

        resultsFrame.setLocationRelativeTo(null);
        resultsFrame.setVisible(true);
    }
}