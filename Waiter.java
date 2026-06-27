package phase1;

public class Waiter extends Employee {

    private MyLinkedList<Table> assignedTables;
    private double tips;

    public Waiter(String name, int age, String phoneNumber, String employeeID, double salary) {
        super(name, age, phoneNumber, employeeID, salary);
        this.assignedTables = new MyLinkedList<>();
        this.tips = 0;
    }

    public double getTips() {
        return tips;
    }

    public void setTips(double tips) {
        if (tips < 0) {
            System.out.println("Tips cannot be negative");
        } else {
            this.tips += tips;
        }
    }

    public void assignTable(Table table) {
        assignedTables.add(table);
        System.out.println("Table " + table.getTableNumber() + " assigned to " + getName());
    }

    public MyLinkedList<Table> getAssignedTables() {
        return assignedTables;
    }

    public Order takeOrder(Customer customer, MyLinkedList<Dish> dishes) throws InvalidOrderException {
        if (dishes == null || dishes.getSize() == 0) {
            throw new InvalidOrderException("Order must have at least one dish");
        }
        Order order = new Order("ORD" + customer.getCustomerID(), customer);
        for (int i = 0; i < dishes.getSize(); i++) {
            try {
                order.addDish(dishes.get(i));
            } catch (InvalidOrderException e) {
                System.out.println("Skipping invalid dish: " + e.getMessage());
            }
        }
        System.out.println("Order taken for " + customer.getName());
        return order;
    }

    public void deliverOrder(Order order) {
        order.setStatus("Delivered");
        System.out.println("Order " + order.getOrderID() + " delivered!");
    }

    public void viewTables() {
        if (assignedTables.isEmpty()) {
            System.out.println("No tables assigned");
            return;
        }
        for (int i = 0; i < assignedTables.getSize(); i++) {
            assignedTables.get(i).displayTable();
        }
    }

    public double generateBill(Order order) {
        double total = order.calculateTotal();
        System.out.println("Bill for order " + order.getOrderID() + ": " + total + " SAR");
        return total;
    }

    @Override
    public void displayInfo() {
        System.out.println("Waiter: " + getName());
        System.out.println("ID: " + getEmployeeID());
        System.out.println("Tips: " + tips + " SAR");
        System.out.println("Salary: " + getSalary());
    }
}