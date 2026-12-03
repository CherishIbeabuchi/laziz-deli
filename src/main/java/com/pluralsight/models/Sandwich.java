package com.pluralsight.models;
import com.pluralsight.interfaces.MenuItem;
import java.util.ArrayList;

 /*
   * This class Represents a customizable sandwich order
   * A sandwich has a size, bread type, toppings,
   * sauces, sides, and an optional toasted option.
   *
   * Implements MenuItem so it can be added to an Order
   * and prices like other menu products
 */
public class Sandwich implements MenuItem {
    // Sandwich info
    private int size;
    private String bread;
    private boolean toasted;

    // Premium toppings
    private ArrayList<Meat> meats;
    private ArrayList<Cheese> cheeses;
    private ArrayList<String> regularToppings;
    private ArrayList<String> sauces;
    private ArrayList<String> sides;

    /*
    * Creates a sandwich with the selected variety of choice
    * bread type, and toasted option
    * Initializes all topping collections.
     */

    public Sandwich(int size, String bread, boolean toasted) {
        this.size = size;
        this.bread = bread;
        this.toasted = toasted;

        this.meats = new ArrayList<>();
        this.cheeses = new ArrayList<>();
        this.regularToppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.sides = new ArrayList<>();
    }
    // Returns the sandwich size
    public int getSize() {
        return size;
    }
     // Check whether the sandwich is toasted
    public boolean isToasted() {
        return toasted;
    }
    // Returns bread type
    public String getBread() {
        return bread;
    }
    // Returns all selected meats
    public ArrayList<Meat> getMeats() {
        return meats;
    }
    // Returns all selected cheeses
    public ArrayList<Cheese> getCheeses () {
        return cheeses;
    }
    // Returns all regular toppings
    public ArrayList<String> getRegularToppings() {
        return regularToppings;
    }
    // Returns all sauces
    public ArrayList<String> getSauces() {
        return sauces;
    }
    // Returns all sides
    public ArrayList<String> getSides () {
        return sides;
    }
    // Adds a meat topping to the sandwich
    public void addMeat(Meat meat) {
        meats.add(meat);
    }
    // Adds a cheese topping to the sandwich
    public void addCheese(Cheese cheese) {
        cheeses.add(cheese);
    }
    // Adds a regular topping to the sandwich
    public void addRegularTopping(String topping) {
        regularToppings.add(topping);
    }
    // Adds a sauce
    public void addSauce(String sauce) {
        sauces.add(sauce);
    }
    // Adds a side item to the sandwich
    public void addSide(String side) {
        sides.add(side);
    }

    @Override
    public double getPrice() {
        // Find out the base sandwich price
        double price = switch (size) {
            case 4 -> 5.50;
            case 8 -> 7.00;
            case 12 -> 8.50;
            default -> 0;
        };

        //Add all meat prices
        price += meats.stream().
                mapToDouble(meat -> meat.getPrice(size))
                .sum();

        // Add all cheese prices
        price += cheeses.stream()
                .mapToDouble(cheese -> cheese.getPrice(size))
                .sum();
        return price;
    }
    /*
     ? Returns a formatted description of the sandwich
     ? When displaying orders
     */
    @Override
    public String toString() {
        return """
                Sandwich:
                Size: %d
                Bread: %s
                Toasted: %s
                Meats: %s
                Cheeses: %s
                Toppings: %s
                Sauces: %s
                Sides: %s
                Price: $%.2f
                """.formatted(size,
                bread,
                toasted ? "Yes" : "No", meats,
                cheeses,
                regularToppings,
                sauces,sides,getPrice());
    }
}
