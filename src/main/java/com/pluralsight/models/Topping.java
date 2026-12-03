package com.pluralsight.models;

//? Parent class for all Premium sandwich toppings
public abstract class Topping {
    private String name;
    private boolean extra;

    //? Constructor - Creates a topping with a name and extra topping option
    public Topping(String name, boolean extra) {
        this.extra = extra;
        this.name = name;
    }

    // Returns true if the topping is an extra portion
    public boolean isExtra() {
        return extra;
    }

    // Returns the name of the topping portion
    public String getName() {
        return name;
    }

    //? Each topping type calculates its own price
    public abstract double getPrice(int size);

    @Override
    public String toString() {
        return extra
                ? name + "(Extra)"
                : name;

    }
}

