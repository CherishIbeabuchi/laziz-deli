package com.pluralsight.models;

import com.pluralsight.interfaces.MenuItem;
 /*
 * Represents chips that can be added to a customer order
 * Chips have a fixed price regardless of type
 */

public class Chips implements MenuItem {
    private String chipType;

    public Chips(String chipType) {
        this.chipType = chipType;
    }

    public String getChipType() {
        return chipType;
    }

    @Override
    public double getPrice() {
        return 1.50;
    }

    @Override
    public String toString() {
        return  chipType;
    }
}
