package phase1;

import java.io.Serializable;

public class Customer extends Person implements Reviewable, Serializable {

    private String customerID;
    private MyLinkedList<String> reviews;

    public Customer(String name, int age, String phoneNumber, String customerID) {
        super(name, age, phoneNumber);
        this.customerID = customerID;
        this.reviews = new MyLinkedList<>();
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public void browseMenu(Menu menu) {
        System.out.println("See the menu");
        menu.displayMenu();
    }

    public Order placeOrder(MyLinkedList<Dish> dishes) throws InvalidOrderException {
        if (dishes == null || dishes.getSize() == 0) {
            throw new InvalidOrderException("Order must have at least one dish");
        }
        Order order = new Order("ORD" + customerID, this);
        for (int i = 0; i < dishes.getSize(); i++) {
            order.addDish(dishes.get(i));
        }
        System.out.println("Order placed by " + getName());
        return order;
    }

    public void payBill(Order order) {
        double total = order.calculateTotal();
        order.setStatus("Paid");
        System.out.println(getName() + " paid " + total + " SAR");
    }

    @Override
    public void leaveReview(String review) {
        reviews.add(review);
        System.out.println("Review was added: " + review);
    }

    public void displayReviews() {
        if (reviews.isEmpty()) {
            System.out.println("There are no reviews yet");
            return;
        }
        for (int i = 0; i < reviews.getSize(); i++) {
            System.out.println((i + 1) + ". " + reviews.get(i));
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Customer: " + getName());
        System.out.println("ID: " + customerID);
        System.out.println("Phone: " + getPhoneNumber());
    }
}