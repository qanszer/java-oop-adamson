/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermprojectattempt3;

import static midtermprojectattempt3.MidtermProjectAttempt3.scanner;

/**
 *
 * @author steven
 */
public class WarehouseActions {
    static void addProducts(String createdBy) {
        System.out.println("""
                               
                               ---
                               
                               ADD PRODUCTS
                               """);
        System.out.print("Enter the number of DataStore.products to add: ");
        int count;
        try {
            count = Integer.parseInt(scanner.nextLine());
            if (1 > count) {
                System.out.print("\nERROR! Enter a valid number.\n");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.print("\nERROR! Enter a digit.");
            return;
        }
        
        for (int ctr = 1; ctr <= count; ctr++) {
            System.out.println("\nPRODUCT " + ctr);
            
            System.out.print("Product Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Quantity: ");
            int qty;
            try {
                qty = Integer.parseInt(scanner.nextLine());
                if (1 > qty) {
                    System.out.println("\nERROR! Enter a valid quantity.");
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.print("\nERROR! Enter a digit.");
                return;
            }
            
            DataStore.products.add(new Product(name, qty, createdBy));
        }
        
        if (count == 1)
            System.out.println("\nProduct created successfully. "
                    + "Check the DataStore.products list for further details.");
        else
            System.out.println("\nProducts created successfully. "
                    + "Check the DataStore.products list for further details.");
    }
}
