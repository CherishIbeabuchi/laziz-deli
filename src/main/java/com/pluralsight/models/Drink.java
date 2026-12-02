package com.pluralsight.models;

import com.pluralsight.interfaces.MenuItem;
   /*
    ? Represents drinks that can be added to a customer order
    ? Calculates pricing based of the selected drink size
   */

public class Drink implements MenuItem {
    private String size;
    private String flavor;

    public String getFlavor() {
        return flavor;
    }
    public String getSize() {
        return size;
    }
    public Drink(String size, String flavor) {
        this.flavor = flavor;
        this.size = size;
        
    }
    @Override
    public double getPrice() {
        if(size.equalsIgnoreCase("small")) {
            return 2.00;
        }
        if (size.equalsIgnoreCase("medium")) {
            return 2.50;
        }
        if(size.equalsIgnoreCase("large")) {
            return 3.00;
        }
        return 0;
    }
    @Override
    public String toString() {
        return  size + " " + flavor;

    }
}
