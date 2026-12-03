package com.pluralsight.models;
import com.pluralsight.interfaces.MenuItem;
import java.util.ArrayList;
import java.util.List;
 /*
 ? This class Represents the customer's order
 ? Stores all purchased menu items
 ? and calculates the order total
  */
public class Order {
    private List<MenuItem> items;

    /*
     * Creates a new empty order
     */
    public Order() {
        items = new ArrayList<>();
    }
    // Adds a sandwich to the order
    public void addSandwich(Sandwich sandwich) {
        items.add(sandwich);
    }
    // Adds a drink to the order
    public void addDrink(Drink drink) {
        items.add(drink);
    }
    // Adds Chips to the order
    public void addChips(Chips chips) {
        items.add(chips);
    }
    public List<MenuItem> getItems() {
        return items;
    }
    /*

    * This Calculates the total cost of the order
    * Uses polymorphism to call get price ()
    * on each menu item

    */
    public double getTotalPrice() {
        return items.stream()
                .mapToDouble(MenuItem::getPrice)
                .sum();
    }
    // Returns true if the order contains no items
    public boolean isEmpty() {
        return items.isEmpty();
    }
    // Used a stream to count the number of sandwiches in the order
    public long getSandwichCount() {
        return items.stream()
                .filter(item -> item instanceof Sandwich)
                .count();
    }
}
