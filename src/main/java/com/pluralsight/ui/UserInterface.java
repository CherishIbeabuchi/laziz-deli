package com.pluralsight.ui;
import com.pluralsight.models.Chips;
import com.pluralsight.models.Drink;
import com.pluralsight.models.Order;
import com.pluralsight.services.ReceiptService;

import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private ReceiptService receiptService;

    public UserInterface()  {
        scanner = new Scanner(System.in);
        receiptService = new ReceiptService();
    }
    public void displayHomeScreen() {
        while (true) {

            System.out.println("\n===== DELI-cious =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            ///screen..
        int userChoice = scanner.nextInt();
        scanner.nextLine();

        switch (userChoice) {
            case 1:
            Order order = new Order();
            displayOrderScreen(order);
            break;
            case 0:
                System.out.println("Goodbye!");
                return;
            default:
                System.out.println("Invalid option");

        }
        }

    }
    public void displayOrderScreen(Order theOrder) {
        while (true) {
            System.out.println("\n===== ORDER MENU =====");
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            ////
        int userChoice = scanner.nextInt();
        scanner.nextLine();

        switch (userChoice) {
            case 1:
                addSandwich(theOrder);
                break;
            case 2:
                addDrink(theOrder);
                break;
            case 3:
                addChips(theOrder);
                break;
            case 4:
                checkout(theOrder);
                return;
            case 0:
                System.out.println("Order Cancelled.");
                return;
            default:
                System.out.println("Invalid option.");
        }
        }

    }
    public void addSandwich(Order theOrder) {



    }
    public void addDrink(Order theOrder) {
        System.out.println("Enter drink size (Small, Medium, Large: ");
        String drinkSize = scanner.nextLine();

        System.out.println("Enter drink flavor: ");
        String drinkFlavor = scanner.nextLine();

        theOrder.addDrink(new Drink(drinkSize,drinkFlavor));

        System.out.println("Drink added.");

    }
    public void addChips(Order theOrder) {
        System.out.println("Enter chips type: ");
        String chipsType = scanner.nextLine();

        theOrder.addChips(new Chips(chipsType));
        System.out.println("Chips added.");


    }
    public void checkout(Order theOrder) {
        if (theOrder.isEmpty()){
            System.out.println("Order is empty. ");
            return;
        }
        System.out.println(receiptService.(theOrder));

        System.out.println("Confirm Order? (yes/no): ");
        String userChoice = scanner.nextLine();

        if (userChoice.equalsIgnoreCase("yes")) {
            receiptService.saveReceipt(theOrder);
            System.out.println("Order completed successfully!");

        } else {
            System.out.println("Order cancelled");
        }

    }
}
