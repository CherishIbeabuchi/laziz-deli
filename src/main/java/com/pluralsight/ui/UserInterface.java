package com.pluralsight.ui;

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

    }
    public void displayOrderScreen(Order theOrder) {

    }
    public void addSandwich(Order theOrder) {

    }
    public void addDrink(Order theOrder) {

    }
    public void addChips(Order theOrder) {

    }
}
