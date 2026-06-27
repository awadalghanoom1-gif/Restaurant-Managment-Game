package phase1;

import java.util.Scanner;

public class ResturantGame {

    static Scanner input = new Scanner(System.in);
    static Manager manager = new Manager("Khalid", 45, "0501111111", "10000", 15000, "the Restaurant", 20, 5, 5);
    static Chef chef = new Chef("Ahmad", 35, "0501234567", "12345", 8000, "Italian");
    static Waiter waiter = new Waiter("Salem", 25, "0507654321", "12346", 5000, 10);
    static Customer customer = new Customer("Ali", 22, "0509876543", "C001", 5);

    public static void main(String[] args) {

        // Setup
        manager.addChef(chef);
        manager.addWaiter(waiter);

        // Add some default dishes
        manager.getMenu().addDish(new Dish("D001", "Pasta", 35.0, "Main course", "Pasta, Tomato, Cheese"));
        manager.getMenu().addDish(new Dish("D002", "Burger", 25.0, "Main course", "Beef, Bread, Lettuce"));
        manager.getMenu().addDish(new Dish("D003", "Salad", 15.0, "Appetizer", "Lettuce, Tomato, Cucumber"));
        manager.getMenu().addDish(new Dish("D004", "Ice Cream", 12.0, "Dessert", "Milk, Sugar, Vanilla"));

        // Add some default tables
        Table t1 = new Table(1, 4);
        Table t2 = new Table(2, 2);
        waiter.assignTable(t1);
        waiter.assignTable(t2);

        System.out.println("\n  Welcome to " + manager.getRestaurantName());
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            System.out.println("\nWho would you play as.");
            System.out.println("1. Manager");
            System.out.println("2. Chef");
            System.out.println("3. Waiter");
            System.out.println("4. Customer");
            System.out.println("5. Exit");
            System.out.print("Your choice: ");
            int role = input.nextInt();

            switch (role) {
                case 1:
                    managerMenu();
                    break;
                case 2:
                    chefMenu();
                    break;
                case 3:
                    waiterMenu();
                    break;
                case 4:
                    customerMenu();
                    break;
                case 5:
                    System.out.println("Exiting the game");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again");
            }
        }
    }

    // the manager's menu:
    static void managerMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\nManager menu:");
            System.out.println("1. View all chefs");
            System.out.println("2. Add a chef");
            System.out.println("3. Remove a chef");
            System.out.println("4. Set chef salary");
            System.out.println("5. View all waiters");
            System.out.println("6. Add a waiter");
            System.out.println("7. Remove a waiter");
            System.out.println("8. Set waiter salary");
            System.out.println("9. View menu");
            System.out.println("10. Display my info");
            System.out.println("11. Back");
            System.out.print("Your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                	System.out.println();
                    manager.displayAllChefs();
                    break;
                case 2:
                    System.out.print("\nName: ");
                    String chefName = input.nextLine();
                    System.out.print("Age: ");
                    int chefAge = input.nextInt();
                    input.nextLine();
                    System.out.print("Phone: ");
                    String chefPhone = input.nextLine();
                    System.out.print("Employee ID: ");
                    String chefID = input.nextLine();
                    System.out.print("Salary: ");
                    double chefSalary = input.nextDouble();
                    input.nextLine();
                    System.out.print("Specialty: ");
                    String chefSpecialty = input.nextLine();
                    manager.addChef(new Chef(chefName, chefAge, chefPhone, chefID, chefSalary, chefSpecialty));
                    break;
                case 3:
                    System.out.print("\nEnter the chef employee ID to remove: ");
                    String removeChefID = input.nextLine();
                    manager.removeChef(removeChefID);
                    break;
                case 4:
                    System.out.print("\nEnter chef employee ID: ");
                    String setChefID = input.nextLine();
                    System.out.print("Enter new salary: ");
                    double newChefSalary = input.nextDouble();
                    input.nextLine();
                    manager.setChefSalary(setChefID, newChefSalary);
                    break;
                case 5:
                	System.out.println();
                    manager.displayAllWaiters();
                    break;
                case 6:
                    System.out.print("\nName: ");
                    String wName = input.nextLine();
                    System.out.print("Age: ");
                    int wAge = input.nextInt();
                    input.nextLine();
                    System.out.print("Phone: ");
                    String wPhone = input.nextLine();
                    System.out.print("Employee ID: ");
                    String wID = input.nextLine();
                    System.out.print("Salary: ");
                    double wSalary = input.nextDouble();
                    input.nextLine();
                    System.out.print("Max tables: ");
                    int wTables = input.nextInt();
                    input.nextLine();
                    manager.addWaiter(new Waiter(wName, wAge, wPhone, wID, wSalary, wTables));
                    break;
                case 7:
                    System.out.print("\nEnter waiter employee ID to remove: ");
                    String removeWaiterID = input.nextLine();
                    manager.removeWaiter(removeWaiterID);
                    break;
                case 8:
                    System.out.print("\nEnter waiter employee ID: ");
                    String setWaiterID = input.nextLine();
                    System.out.print("Enter the new salary: ");
                    double newWaiterSalary = input.nextDouble();
                    input.nextLine();
                    manager.setWaiterSalary(setWaiterID, newWaiterSalary);
                    break;
                case 9:
                	System.out.println();
                    manager.getMenu().displayMenu();
                    break;
                case 10:
                	System.out.println();
                    manager.displayInfo();
                    break;
                case 11:
                    inMenu = false;
                    break;
                default:
                    System.out.println("\nInvalid choice, try again");
            }
        }
    }

    // the chef menu:
    static void chefMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\nChef menu");
            System.out.println("1. View all orders");
            System.out.println("2. Prepare an order");
            System.out.println("3. Manage dish ingredients");
            System.out.println("4. Display my info");
            System.out.println("5. Back");
            System.out.print("Your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                	System.out.println();
                    chef.viewOrders(manager);
                    break;
                case 2:
                    System.out.print("\nEnter Order ID to prepare: ");
                    String orderID = input.nextLine();
                    Order order = manager.searchOrder(orderID);
                    if (order != null) {
                        chef.prepareOrder(order);
                    }
                    break;
                case 3:
                    System.out.print("\nEnter Dish ID: ");
                    String dID = input.nextLine();
                    Dish dish = manager.getMenu().searchDish(dID);
                    if (dish != null) {
                        System.out.print("\nEnter new ingredients: ");
                        String newIngredients = input.nextLine();
                        chef.manageIngredients(dish, newIngredients);
                    }
                    break;
                case 4:
                	System.out.println();
                    chef.displayInfo();
                    break;
                case 5:
                    inMenu = false;
                    break;
                default:
                    System.out.println("\nInvalid choice, try again");
            }
        }
    }

    // the waiter menu:
    static void waiterMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\nWaiter menu:");
            System.out.println("1. Take order");
            System.out.println("2. Deliver order");
            System.out.println("3. View my tables");
            System.out.println("4. Generate bill");
            System.out.println("5. Display my info");
            System.out.println("6. Back");
            System.out.print("Your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                	System.out.println();
                    manager.getMenu().displayMenu();
                    System.out.print("How many dishes? ");
                    int numDishes = input.nextInt();
                    input.nextLine();
                    if (numDishes <= 0) {
                        System.out.println("You must order at least one dish");
                        break;
                    }
                    Dish[] dishes = new Dish[numDishes];
                    for (int i = 0; i < numDishes; i++) {
                        System.out.print("Enter Dish ID: ");
                        String dID = input.nextLine();
                        Dish d = manager.getMenu().searchDish(dID);
                        if (d != null) {
                            dishes[i] = d;
                        }
                    }
                    Order newOrder = waiter.takeOrder(customer, dishes);
                    manager.addOrder(newOrder);
                    break;
                case 2:
                    System.out.print("\nEnter Order ID to deliver: ");
                    String orderID = input.nextLine();
                    Order order = manager.searchOrder(orderID);
                    if (order != null) {
                        waiter.deliverOrder(order);
                    }
                    break;
                case 3:
                	System.out.println();
                    waiter.viewTables();
                    break;
                case 4:
                    System.out.print("\nEnter Order ID: ");
                    String billOrderID = input.nextLine();
                    Order billOrder = manager.searchOrder(billOrderID);
                    if (billOrder != null) {
                        waiter.generateBill(billOrder);
                    }
                    break;
                case 5:
                	System.out.println();
                    waiter.displayInfo();
                    break;
                case 6:
                    inMenu = false;
                    break;
                default:
                    System.out.println("\nInvalid choice, try again");
            }
        }
    }

    // the customer menu:
    static void customerMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\nCustomer menu:");
            System.out.println("1. Browse menu");
            System.out.println("2. Place an order");
            System.out.println("3. Pay bill");
            System.out.println("4. Leave a review");
            System.out.println("5. Display my info");
            System.out.println("6. Exit customer menu");
            System.out.print("Your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                	System.out.println();
                    customer.browseMenu(manager.getMenu());
                    break;
                case 2:
                	System.out.println();
                    manager.getMenu().displayMenu();
                    System.out.print("How many dishes? ");
                    int numDishes = input.nextInt();
                    input.nextLine();
                    if (numDishes <= 0) {
                        System.out.println("You must order at least one dish");
                        break;
                    }
                    Dish[] dishes = new Dish[numDishes];
                    for (int i = 0; i < numDishes; i++) {
                        System.out.print("Enter Dish ID: ");
                        String dID = input.nextLine();
                        Dish d = manager.getMenu().searchDish(dID);
                        if (d != null) {
                            dishes[i] = d;
                        }
                    }
                    Order newOrder = customer.placeOrder(dishes);
                    manager.addOrder(newOrder);
                    break;
                case 3:
                    System.out.print("\nEnter Order ID: ");
                    String orderID = input.nextLine();
                    Order order = manager.searchOrder(orderID);
                    if (order != null) {
                        customer.payBill(order);
                    }
                    break;
                case 4:
                    System.out.println("\nWhat would you like to review?");
                    System.out.println("1. Leave a personal review");
                    System.out.println("2. Review a dish");
                    System.out.print("Your choice: ");
                    int reviewChoice = input.nextInt();
                    input.nextLine();
                    if (reviewChoice == 1) {
                        System.out.print("Enter your review: ");
                        String review = input.nextLine();
                        customer.leaveReview(review);
                    } else if (reviewChoice == 2) {
                        System.out.print("Enter Dish ID: ");
                        String dID = input.nextLine();
                        Dish dish = manager.getMenu().searchDish(dID);
                        if (dish != null) {
                            System.out.print("Enter your review: ");
                            String review = input.nextLine();
                            dish.leaveReview(review);
                        }
                    }
                    break;
                case 5:
                	System.out.println();
                    customer.displayInfo();
                    break;
                case 6:
                    inMenu = false;
                    break;
                default:
                    System.out.println("\nInvalid choice, try again");
            }
        }
    }
}