package com.pluralsight.models;

import com.pluralsight.interfaces.MenuItem;

import java.util.ArrayList;

public class Sandwich implements MenuItem {
    private int size;
    private String bread;
    private boolean toasted;

    private ArrayList<Meat> meats;
    private ArrayList<Cheese> cheeses;
    private ArrayList<String> regularToppings;
    private ArrayList<String> sauces;
    private ArrayList<String> sides;

    public Sandwich(int size, String bread, boolean toasted) {
        this.size = size;
        this.bread = bread;
        this.toasted = toasted;

        meats = new ArrayList<>();
        cheeses = new ArrayList<>();
        regularToppings = new ArrayList<>();
        sauces = new ArrayList<>();
        sides = new ArrayList<>();
    }

    @Override
    public double getPrice() {
        return 0;
    }

}
