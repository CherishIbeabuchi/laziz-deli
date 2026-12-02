package com.pluralsight.models;
    /*
     * Represents premium meat toppings available for deli sandwiches
     * Calculates meat pricing based on sandwich size and extra portions
    */
public class Meat extends Topping {

    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public double getPrice(int size) {

        //! USING a TERNARY ( for cleaner code )

        if (size == 4) {
            return isExtra() ? 0.50 : 1.00;

        }
        if (size == 8) {
            return isExtra() ? 1.00 : 2.00;
        }
        if (size == 12) {
            return isExtra() ? 1.50 : 3.00;
        }
        return 0;
    }
}
