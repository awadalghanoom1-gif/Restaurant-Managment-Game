package phase1;

import java.io.*;

public class Manager extends Employee {

    private Menu menu;
    private MyLinkedList<Order> orders;
    private MyLinkedList<Waiter> waiters;
    private MyLinkedList<Chef> chefs;
    private String restaurantName;

    public Manager(String name, int age, String phoneNumber, String employeeID, double salary, String restaurantName) {
        super(name, age, phoneNumber, employeeID, salary);
        this.restaurantName = restaurantName;
        this.menu = new Menu();
        this.orders = new MyLinkedList<>();
        this.waiters = new MyLinkedList<>();
        this.chefs = new MyLinkedList<>();
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public Menu getMenu() {
        return menu;
    }

    public void addOrder(Order order) {
        if (order == null) {
            throw new InvalidOrderException("Cannot add a null order");
        }
        orders.add(order);
        System.out.println("Order " + order.getOrderID() + " added");
    }

    public boolean removeOrder(String orderID) {
        for (int i = 0; i < orders.getSize(); i++) {
            if (orders.get(i).getOrderID().equals(orderID)) {
                orders.remove(i);
                System.out.println("Order " + orderID + " removed");
                return true;
            }
        }
        System.out.println("Order not found");
        return false;
    }

    public Order searchOrder(String orderID) {
        return searchOrder(orderID, 0);
    }

    private Order searchOrder(String orderID, int index) {
        if (index >= orders.getSize()) {
            System.out.println("Order not found");
            return null;
        }
        if (orders.get(index).getOrderID().equals(orderID)) {
            return orders.get(index);
        }
        return searchOrder(orderID, index + 1);
    }

    public void addWaiter(Waiter waiter) {
        waiters.add(waiter);
        System.out.println(waiter.getName() + " added as waiter");
    }

    public boolean removeWaiter(String employeeID) {
        for (int i = 0; i < waiters.getSize(); i++) {
            if (waiters.get(i).getEmployeeID().equals(employeeID)) {
                waiters.remove(i);
                System.out.println("Waiter removed");
                return true;
            }
        }
        System.out.println("Waiter not found");
        return false;
    }

    public void setWaiterSalary(String employeeID, double salary) {
        for (int i = 0; i < waiters.getSize(); i++) {
            if (waiters.get(i).getEmployeeID().equals(employeeID)) {
                waiters.get(i).setSalary(salary);
                System.out.println("Salary updated for " + waiters.get(i).getName());
                return;
            }
        }
        System.out.println("Waiter not found");
    }

    public void displayAllWaiters() {
        if (waiters.isEmpty()) {
            System.out.println("No waiters yet");
            return;
        }
        for (int i = 0; i < waiters.getSize(); i++) {
            waiters.get(i).displayInfo();
            System.out.println("--------------------------");
        }
    }

    public void addChef(Chef chef) {
        chefs.add(chef);
        System.out.println(chef.getName() + " added as chef");
    }

    public boolean removeChef(String employeeID) {
        for (int i = 0; i < chefs.getSize(); i++) {
            if (chefs.get(i).getEmployeeID().equals(employeeID)) {
                chefs.remove(i);
                System.out.println("Chef removed");
                return true;
            }
        }
        System.out.println("Chef not found");
        return false;
    }

    public void setChefSalary(String employeeID, double salary) {
        for (int i = 0; i < chefs.getSize(); i++) {
            if (chefs.get(i).getEmployeeID().equals(employeeID)) {
                chefs.get(i).setSalary(salary);
                System.out.println("Salary updated for " + chefs.get(i).getName());
                return;
            }
        }
        System.out.println("Chef not found");
    }

    public void displayAllChefs() {
        if (chefs.isEmpty()) {
            System.out.println("No chefs yet");
            return;
        }
        for (int i = 0; i < chefs.getSize(); i++) {
            chefs.get(i).displayInfo();
            System.out.println("--------------------------");
        }
    }

    public void displayAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders yet");
            return;
        }
        for (int i = 0; i < orders.getSize(); i++) {
            orders.get(i).displayOrder();
        }
    }

    public String getAllOrdersAsString() {
        if (orders.isEmpty()) {
            return "No orders yet";
        }
        String result = "";
        for (int i = 0; i < orders.getSize(); i++) {
            result += orders.get(i).getOrderAsString();
        }
        return result;
    }

    public void saveOrdersToFile(String filename) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename));
            oos.writeInt(orders.getSize());
            for (int i = 0; i < orders.getSize(); i++) {
                oos.writeObject(orders.get(i));
            }
            oos.close();
            System.out.println("Orders saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving orders: " + e.getMessage());
        }
    }

    public void loadOrdersFromFile(String filename) throws IOException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename));
        try {
            int size = ois.readInt();
            orders = new MyLinkedList<>();
            for (int i = 0; i < size; i++) {
                Order order = (Order) ois.readObject();
                orders.add(order);
            }
            System.out.println("Orders loaded from " + filename);
        } catch (ClassNotFoundException e) {
            System.out.println("Error loading orders: " + e.getMessage());
        } finally {
            ois.close();
        }
    }

    public MyLinkedList<Order> getOrders() {
        return orders;
    }

    public MyLinkedList<Chef> getChefs() {
        return chefs;
    }

    public MyLinkedList<Waiter> getWaiters() {
        return waiters;
    }

    @Override
    public void displayInfo() {
        System.out.println("Manager: " + getName());
        System.out.println("ID: " + getEmployeeID());
        System.out.println("Restaurant: " + restaurantName);
        System.out.println("Salary: " + getSalary());
    }
}