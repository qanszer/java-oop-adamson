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
public class UserActions {
    static void order(String orderedBy) {
        System.out.println("""
                           
                           ---
                           
                           PRODUCTS LIST
                           """);
        int ctr = 1;
        for (Product product : DataStore.products) {
            System.out.println(ctr + ". Product Name: " + product.name);
            System.out.println("   Quantity: " + product.quantity);
            System.out.println("   Available: " + product.isActive);
            System.out.println("   Date Created: " + product.createdDate);
            System.out.println("   Created By: " + product.createdBy + "\n");
            ctr++;
        }
        
        System.out.print("Choose your product by number: ");
        try {
            int choice = Integer.parseInt(scanner.nextLine());

            if (1 > choice || choice > DataStore.products.size()) {
                System.out.println("\nERROR! Enter a valid number range.");
                return;
            }

            Product chosenProduct = DataStore.products.get(choice - 1);

            if (chosenProduct.quantity < 1) {
                System.out.println("\nERROR! Chosen product is out of stock.");
                return;
            }
            
            int qty;
            while (true) {
                System.out.print("Quantity of order: ");
                qty = Integer.parseInt(scanner.nextLine());
                if (chosenProduct.quantity < qty) {
                    System.out.println("\nERROR! "
                        + "Enter a number within the product's quantity.\n");
                }
                else if (qty < 1) {
                    System.out.println("\nERROR! Enter a positive number.\n");
                }
                else {
                    chosenProduct.quantity -= qty;
                    break;
                }
            }
            
            // Marks product availability as false when it reaches zero
            if (chosenProduct.quantity == 0) chosenProduct.isActive = false;
            
            Order currentOrder = new Order(chosenProduct.name,
                                 qty, 
                                 orderedBy);
            DataStore.orders.add(currentOrder);
            
            ctr = 1;
            System.out.println("""
                               
                               NOTICE! Order has been successfully created.
                               
                               ---
                               
                               ORDER DETAILS
                               """);
            System.out.println("Product Name: " + chosenProduct.name);
            System.out.println("Quantity: " + qty);
            System.out.println("Date Created: " + chosenProduct.createdDate);
            
        } catch (NumberFormatException e) {
            System.out.println("\nERROR! Enter a valid number.");
        }
    }
    
    static void displayOrders(String orderedByUser) {
        System.out.println("""
                           
                           ---
                           
                           YOUR ORDERS
                           """);
        int orderCounter = 0;
        for (Order order : DataStore.orders) {
            if (order.orderedBy.equals(orderedByUser)) orderCounter++;
        }
        if (orderCounter == 0) 
            System.out.println("You do not have any orders.");
        else {
            int ctr = 1;
            for (Order order : DataStore.orders) {
                if (order.orderedBy.equals(orderedByUser)) {
                    System.out.println(ctr + ". Product Name: " + order.productName);
                    System.out.println("   Quantity: " + order.quantity);
                    System.out.println("   Ordered By: " + orderedByUser + "\n");
                    ctr++;
                }
            }
        }
    }
}
