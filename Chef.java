package phase1;

public class Chef extends Employee {

    private String specialty;

    public Chef(String name, int age, String phoneNumber, String employeeID, double salary, String specialty) {
        super(name, age, phoneNumber, employeeID, salary);
        this.specialty = specialty;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public void viewOrders(Manager manager) {
        manager.displayAllOrders();
    }

    public void prepareOrder(Order order) {
        order.setStatus("Ready");
        System.out.println("Order " + order.getOrderID() + " is ready");
    }

    public void manageIngredients(Dish dish, String ingredients) {
        dish.setIngredients(ingredients);
        System.out.println("Ingredients changed for " + dish.getName());
    }

    @Override
    public void displayInfo() {
        System.out.println("Chef: " + getName());
        System.out.println("ID: " + getEmployeeID());
        System.out.println("Specialty: " + specialty);
        System.out.println("Salary: " + getSalary());
    }
}