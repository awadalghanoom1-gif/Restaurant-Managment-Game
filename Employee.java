package phase1;

public abstract class Employee extends Person {

    private String employeeID;
    private double salary;

    public Employee(String name, int age, String phoneNumber, String employeeID, double salary) {
        super(name, age, phoneNumber);
        this.employeeID = employeeID;
        this.salary = salary;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(String employeeID) {
        if (employeeID.length() != 5 || !employeeID.matches("[0-5]+")) {
            System.out.println("Invalid ID, employee ID must consist of 5 digits from 0-5");
        } else {
            this.employeeID = employeeID;
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary <= 0) {
            System.out.println("Invalid, employee salary must be greater than 0");
        } else {
            this.salary = salary;
        }
    }

    public abstract void displayInfo();
}