package phase1;

import java.io.Serializable;

public class Order implements Serializable {

    private String orderID;
    private MyLinkedList<Dish> dishes;
    private Customer customer;
    private String status;
    private int dishCount;

    public Order(String orderID, Customer customer) {
        this.orderID = orderID;
        this.customer = customer;
        this.dishes = new MyLinkedList<>();
        this.status = "Unpaid";
        this.dishCount = 0;
    }

    public String getOrderID() {
        return orderID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDishCount() {
        return dishCount;
    }

    public void addDish(Dish dish) throws InvalidOrderException {
        if (dish == null) {
            throw new InvalidOrderException("Cannot add a null dish to the order");
        }
        dishes.add(dish);
        dishCount++;
    }

    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < dishes.getSize(); i++) {
            total += dishes.get(i).getPrice();
        }
        return total;
    }

    public void displayOrder() {
        System.out.println("The order:");
        System.out.println("Order ID: " + orderID);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Order status: " + status);
        System.out.println("Items:");
        for (int i = 0; i < dishes.getSize(); i++) {
            System.out.println("  - " + dishes.get(i).getName() + " : " + dishes.get(i).getPrice() + " SAR");
        }
        System.out.println("Total: " + calculateTotal() + " SAR");
        System.out.println("===========================");
    }

    public String getOrderAsString() {
        String result = "";
        result += "Order ID: " + orderID + "\n";
        result += "Customer: " + customer.getName() + "\n";
        result += "Status: " + status + "\n";
        result += "Items:\n";
        for (int i = 0; i < dishes.getSize(); i++) {
            result += "  - " + dishes.get(i).getName()
                   + " : " + dishes.get(i).getPrice() + " SAR\n";
        }
        result += "Total: " + calculateTotal() + " SAR\n";
        result += "===========================\n";
        return result;
    }
}