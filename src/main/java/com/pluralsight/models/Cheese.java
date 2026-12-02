package com.pluralsight.models;
     /*
      * Represents premium meat toppings available for deli sandwiches
      * Calculates meat pricing based on sandwich size and extra portions
      */
public class Cheese extends Topping {

    public Cheese(String name, boolean extra) {
        super(name, extra);

    }

    @Override
    public double getPrice(int size) {

        //! USING a TERNARY ( for cleaner code )
        if (size == 4) {
            return isExtra() ? 0.30 : 0.75;

        }
        if (size == 8) {
            return isExtra() ? 0.60 : 1.50;
        }

        if (size == 12) {
            return isExtra() ? 0.90 : 2.25;
        }
        return 0;
    }
}
