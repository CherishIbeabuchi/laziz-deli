package com.pluralsight.models;

import com.pluralsight.interfaces.MenuItem;
 /*
 * Represents a bag of chips that can be added to a customer order
 * Chips have a fixed price regardless of flavor
 */

public class Chips implements MenuItem {
    private String chipType;

    public Chips(String chipType) {
        // Returns the chip flavor /type
        this.chipType = chipType;
    }

    public String getChipType() {
        return chipType;
    }
    // Returns the fixed price of the chips
    @Override
    public double getPrice() {
        return 1.50;
    }

    @Override
    public String toString() {
        return  chipType + "Chips";
    }
}
