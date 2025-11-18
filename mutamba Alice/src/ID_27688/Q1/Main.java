package ID_27688.Q1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
 * Main driver to demonstrate the Stock Management System.
 * It prompts the user to enter a few items and then prints a StockReport.
 *
 * All printed outputs are concatenated with student ID: 27688
 */
public class Main {
    private static final String STUDENT_ID = "27688";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Stock Management System - Q1 (IntelliJ friendly). Student ID: " + STUDENT_ID);

            // Basic warehouse/category/supplier defaults for demo
            System.out.print("Enter warehouse name: ");
            String whName = sc.nextLine().trim();
            System.out.print("Enter warehouse location: ");
            String whLocation = sc.nextLine().trim();
            System.out.print("Enter warehouse contact (10 digits): ");
            String whPhone = sc.nextLine().trim();

            // We'll create a StockReport object with placeholder product info (hierarchy requires values).
            System.out.print("Enter category name: ");
            String catName = sc.nextLine().trim();
            System.out.print("Enter category code (>=3 alnum): ");
            String catCode = sc.nextLine().trim();

            System.out.print("Enter supplier name: ");
            String supName = sc.nextLine().trim();
            System.out.print("Enter supplier email: ");
            String supEmail = sc.nextLine().trim();
            System.out.print("Enter supplier phone (10 digits): ");
            String supPhone = sc.nextLine().trim();

            System.out.print("Enter product name (for baseline object): ");
            String productName = sc.nextLine().trim();
            System.out.print("Enter unit price (double): ");
            double unitPrice = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Enter stock limit (int): ");
            int stockLimit = Integer.parseInt(sc.nextLine().trim());

            // Make a baseline StockReport object (the hierarchy requires many params).
            LocalDate now = LocalDate.now();

            // Create a StockReport instance (it extends Inventory and provides generateReport)
            StockReport report = new StockReport(
                    1, now, now,
                    whName, whLocation, whPhone,
                    catName, catCode,
                    supName, supEmail, supPhone,
                    productName, unitPrice, stockLimit,
                    0, 0,
                    now, 1, supName,      // purchasedQuantity >= 1
                    now, 1, "N/A",        // soldQuantity >= 1  (IMPORTANT FIX)
                    now, "Auto-generated report"
            );


            // Now prompt user to enter multiple stock items (loop)
            System.out.print("How many different stock items do you want to enter? ");
            int nItems = Integer.parseInt(sc.nextLine().trim());
            List<StockItem> items = new ArrayList<>();
            int totalSold = 0;
            for (int i = 0; i < nItems; i++) {
                System.out.println("--- Item " + (i+1) + " ---");
                System.out.print("Enter item id (int >0): ");
                int id = Integer.parseInt(sc.nextLine().trim());
                System.out.print("Enter item product name: ");
                String pName = sc.nextLine().trim();
                System.out.print("Enter unit price (double): ");
                double up = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Enter stock limit (int >=0): ");
                int sl = Integer.parseInt(sc.nextLine().trim());
                System.out.print("Enter quantity available (int >=0): ");
                int qty = Integer.parseInt(sc.nextLine().trim());
                System.out.print("Enter reorder level (int >=0): ");
                int rl = Integer.parseInt(sc.nextLine().trim());

                StockItem si = new StockItem(
                        id, now, now,
                        whName, whLocation, whPhone,
                        catName, catCode,
                        supName, supEmail, supPhone,
                        pName, up, sl,
                        qty, rl
                );
                items.add(si);

                // optional sale for this item?
                System.out.print("Did you sell any units of this item? (y/n): ");
                String soldAns = sc.nextLine().trim();
                if (soldAns.equalsIgnoreCase("y")) {
                    System.out.print("Enter sold quantity (int >0 and <= available): ");
                    int sold = Integer.parseInt(sc.nextLine().trim());
                    // perform a sale: create Sale instance (reduces stock)
                    // We will create Sale based on this item data by using the Sale constructor.
                    try {
                        Sale s = new Sale(
                                id+1000, now, now,
                                whName, whLocation, whPhone,
                                catName, catCode,
                                supName, supEmail, supPhone,
                                pName, up, sl,
                                qty, rl,
                                now, 0, supName, // purchase fields minimal
                                now, sold, "Customer"
                        );
                        // After successful creation, get updated quantity from s
                        int updatedQty = s.getQuantityAvailable();
                        // Update the StockItem to reflect new qty
                        si.setQuantityAvailable(updatedQty);
                        totalSold += sold;
                        System.out.println("Sale recorded for item. New quantity: " + updatedQty + " " + STUDENT_ID);
                    } catch (IllegalArgumentException ex) {
                        System.out.println("Sale failed: " + ex.getMessage() + " " + STUDENT_ID);
                    }
                }
            }

            // Generate report using the report object
            report.generateReport(items, totalSold);

            // Also print inserted data as required (display all inserted data)
            System.out.println("--- All inserted items (showing quantity and unit price) " + STUDENT_ID + " ---");
            for (StockItem it : items) {
                System.out.printf("ItemID: %d | Name: %s | Qty: %d | UnitPrice: %.2f %s%n",
                        it.getId(), it.getProductName(), it.getQuantityAvailable(), it.getUnitPrice(), STUDENT_ID);
            }

            System.out.println("End of Q1 demo. " + STUDENT_ID);

        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage() + " " + STUDENT_ID);
            ex.printStackTrace();
        } finally {
            sc.close();
        }
    }
}
