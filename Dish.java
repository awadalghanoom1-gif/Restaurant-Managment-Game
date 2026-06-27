package phase1;

import java.io.Serializable;

public class Dish implements Reviewable, Serializable {

    private String dishID;
    private String name;
    private double price;
    private String category;
    private String ingredients;
    private String review;

    public Dish(String dishID, String name, double price, String category, String ingredients) {
        this.dishID = dishID;
        this.name = name;
        this.price = price;
        this.category = category;
        this.ingredients = ingredients;
        this.review = "There is no review yet";
    }

    public String getDishID() {
        return dishID;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            System.out.println("Price must be greater than 0");
        } else {
            this.price = price;
        }
    }

    @Override
    public void leaveReview(String review) {
        this.review = review;
        System.out.println("Review added for " + name + ": " + review);
    }

    public void displayInfo() {
        System.out.println("Dish: " + name);
        System.out.println("ID: " + dishID);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price + " SAR");
        System.out.println("Ingredients: " + ingredients);
        System.out.println("Review: " + review);
    }

    @Override
    public String toString() {
        return name + " (" + dishID + ") - " + price + " SAR";
    }
}