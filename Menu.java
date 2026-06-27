package phase1;

public class Menu {

    private MyLinkedList<Dish> dishes;

    public Menu() {
        this.dishes = new MyLinkedList<>();
    }

    public int getSize() {
        return dishes.getSize();
    }

    public boolean addDish(Dish dish) {
        dishes.add(dish);
        System.out.println(dish.getName() + " added to menu");
        return true;
    }

    public boolean removeDish(String dishID) {
        for (int i = 0; i < dishes.getSize(); i++) {
            if (dishes.get(i).getDishID().equals(dishID)) {
                dishes.remove(i);
                System.out.println("Dish removed");
                return true;
            }
        }
        System.out.println("Dish not found");
        return false;
    }

    public Dish searchDish(String dishID) {
        return searchDish(dishID, 0);
    }

    private Dish searchDish(String dishID, int index) {
        if (index >= dishes.getSize()) {
            System.out.println("Dish not found");
            return null;
        }
        if (dishes.get(index).getDishID().equals(dishID)) {
            return dishes.get(index);
        }
        return searchDish(dishID, index + 1);
    }

    public Dish getDish(int index) {
        return dishes.get(index);
    }

    public void displayMenu() {
        if (dishes.isEmpty()) {
            System.out.println("Menu is empty");
            return;
        }
        System.out.println("Restaurant Menu:");
        for (int i = 0; i < dishes.getSize(); i++) {
            dishes.get(i).displayInfo();
            System.out.println("--------------------------");
        }
    }

    public String getMenuAsString() {
        if (dishes.isEmpty()) {
            return "Menu is empty";
        }
        String result = "Restaurant Menu:\n";
        for (int i = 0; i < dishes.getSize(); i++) {
            Dish d = dishes.get(i);
            result += "ID: " + d.getDishID()
                   + " | " + d.getName()
                   + " | " + d.getPrice() + " SAR"
                   + " | " + d.getCategory()
                   + "\n";
        }
        return result;
    }
}