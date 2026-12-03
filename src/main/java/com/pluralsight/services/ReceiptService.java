package com.pluralsight.services;
import com.pluralsight.models.Order;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/*
  * Generates and saved receipts for completed orders
  * Creates the time receipt file in the receipts folder
 */
public class ReceiptService {

    /*
     * Builds a formatted receipt displaying all purchased items
     * along with the subtotal, tax and final total
     */
    public String buildReceipt(Order theOrder) {
        double subtotal = theOrder.getTotalPrice();
        double taxRate = 0.0825; // Dallas sales tax example
        double tax = subtotal * taxRate;
        double total = subtotal + tax;

        StringBuilder receipt = new StringBuilder();
        receipt.append("""
                =========================================
                         LAZIZ DELI RECIEPT
                ========================================= 
                
                ITEMS:       
                """);
        theOrder.getItems().forEach(item ->
                receipt.append(item)
                        .append("\n")
                        .append("-----------------------------------")
        );
        receipt.append(String.format("""
                        
                        ==========================================
                        Subtotal:         $%.2f
                        Tax:              $%.2f
                        Total:            $%.2f
                        ==========================================
                        
                        Thank you for dining with Laziz Deli !!
                        """, subtotal,
                tax,
                total));
        return receipt.toString();

    }
    /*
     * Saved the completed order receipt to a text file
     * The file name uses the current date and time:
     * yyyMMdd-HHmmss.txt
     */

    public void saveReceipt(Order theOrder) {
        try {
            File receiptFolder = new File("receipts");
            if (!receiptFolder.exists()) {
                receiptFolder.mkdirs();
            }

            String fileName = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyMMdd-Hmmss")) +
                    ".txt";

            File recieptFile = new File(receiptFolder, fileName);

            BufferedWriter writer = new BufferedWriter(new FileWriter(recieptFile));

            writer.write(buildReceipt(theOrder));
            writer.close();

            System.out.println("Receipt saved successfully!");

        } catch (IOException e) {
            System.out.println("Unable to save receipt.");
            e.printStackTrace();
        }

    }
}
