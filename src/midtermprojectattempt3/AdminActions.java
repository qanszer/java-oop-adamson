/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermprojectattempt3;

import java.util.ArrayList;
import static midtermprojectattempt3.MidtermProjectAttempt3.scanner;

/**
 *
 * @author steven
 */
public class AdminActions {
    
    static void updatePassword() {
        ArrayList<User> activeUsers = DataStore.getActiveUsers();
        int ctr = 1;
        
        System.out.println("""
                           
                           ---
                           
                           UPDATE PASSWORD
                           
                           Active Users List:""");
        
        for ( User aUser : activeUsers) {
            System.out.println(ctr + ". " + aUser.username);
            ctr++;
        }
        
        System.out.print("\nChoose a user: ");
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            
            if (0 >= choice || choice > activeUsers.size()) {
                System.out.println("\nERROR! Enter a valid number range.");
                return;
            }
            
            User chosenUser = activeUsers.get(choice - 1);
            String newPassword;
            while (true) {
                System.out.print("Enter the new password for "
                    + "user \"" + chosenUser.username + "\": ");
                newPassword = scanner.nextLine();
                if (newPassword.isEmpty())
                    System.out.println("\nERROR! Blank inputs are not allowed.\n");
                else break;
            }
            
            String confirmPassword;
            while (true) {
                System.out.print("Confirm the password: ");
                confirmPassword = scanner.nextLine();
                if (confirmPassword.isEmpty())
                    System.out.println("\nERROR! Blank inputs are not allowed.\n");
                else break;
            }
            
            if (newPassword.equals(confirmPassword)) {
                chosenUser.password = newPassword;
                System.out.println("\nPassword changed successfully.");
            }
            else {
                System.out.println("\nERROR! Passwords did not match.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("\nERROR! Enter a valid number.");
        }
    }
    
    // Requires manual typing of username to avoid risk of wrong input
    static void inactivateUser() {
        System.out.println("""
                           
                           ---
                           
                           INACTIVATE A USER
                           
                           Active Users List:""");
        int ctr = 1;
        for ( User user : DataStore.users) {
            if (user.isActive) {
                System.out.println(ctr + ". " + user.username);
                ctr++;
            }
        }
        System.out.print("\nNOTICE! "
                + "Manually type out the username to inactivate: ");
        String chosenUser = scanner.nextLine();
        for (User user: DataStore.users) {
            if (user.username.equals(chosenUser)) {
                user.isActive = false;
                System.out.println("\nUser \"" 
                        + user.username + "\" is now inactive.");
                return;
            }
        }
        System.out.println("\nERROR! User not found or spelled incorrectly.");
    }
    
    static void addUser() {
        int ctr = 1;
        
        System.out.println("""
                           
                           ---
                           
                           NEW USER CREATION
                           """);
        String username;
        while (true) {
            System.out.print("Enter username: ");
            username = scanner.nextLine();
            
            boolean isTaken = false;
            for (User user : DataStore.users) {
                if (user.username.equals(username)) {
                    isTaken = true;
                    break;
                }
            }
            if (isTaken)
                System.out.println("\nERROR! Username is already taken.\n");
            else if (username.isEmpty())
                System.out.println("\nERROR! Blank inputs are not allowed.\n");
            else break;
        }
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        System.out.print("Enter role number (1 admin, 2 warehouse, 3 user): ");
        try {
            int roleChoice = Integer.parseInt(scanner.nextLine());
            if (1 > roleChoice || roleChoice > 3) {
                System.out.println("\nERROR! Enter a valid number range.");
                return;
            }
            
            User.Role role = parseRole(roleChoice);
            
            DataStore.users.add(new User(username, password, role));
            System.out.println("\nNew user successfully added!");
            
        } catch (NumberFormatException e) {
            System.out.println("\nERROR! Enter a valid number.");
        }
    }
    
    static User.Role parseRole (int roleChoice) {
        return switch (roleChoice) {
            case 1 -> User.Role.ADMIN;
            case 2 -> User.Role.WAREHOUSE;
            case 3 -> User.Role.USER;
            default -> null;
        };
    }
    
    static void displayAllUsers() {
        System.out.println("""
                           
                           ---
                           
                           LIST OF ALL USERS
                           """);
        int ctr = 1;
        for (User user : DataStore.users) {
            String userRole = "";
//            if (user.role == 1) userRole = "Admin";
//            if (user.role == 2) userRole = "Warehouse";
//            if (user.role == 3) userRole = "User";
            
            System.out.println(ctr + ". Username: " + user.username);
            System.out.println("   Role: " + user.role);
            System.out.println("   Active: " + user.isActive + "\n");
            ctr++;
        }
    }
    
    static void displayInactiveUsers() {
        System.out.println("""
                           
                           ---
                           
                           LIST OF ALL INACTIVE USERS
                           """);
        int ctr = 1;
        for ( User user : DataStore.users) {
            if (!user.isActive) {
                String userRole = "";
//                if (user.role == 1) userRole = "Admin";
//                if (user.role == 2) userRole = "Warehouse";
//                if (user.role == 3) userRole = "User";

                System.out.println(ctr + ". Username: " + user.username);
                System.out.println("   Role: " + user.role + "\n");
                ctr++;
            }
            
        }
    }
    
    static void displayActiveUsers() {
        System.out.println("""
                           
                           ---
                           
                           LIST OF ALL ACTIVE USERS
                           """);
        int ctr = 1;
        for ( User user : DataStore.users) {
            if (user.isActive) {
                String userRole = "";
//                if (user.role == 1) userRole = "Admin";
//                if (user.role == 2) userRole = "Warehouse";
//                if (user.role == 3) userRole = "User";

                System.out.println(ctr + ". Username: " + user.username);
                System.out.println("   Role: " + user.role + "\n");
                ctr++;
            }
        }
    }
    
    static void displayProducts() {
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
    }
    
    static void displayAllOrders() {
        System.out.println("""
                           
                           ---
                           
                           ORDER LOGS
                           """);
        int ctr = 1;
        for (Order order: DataStore.orders) {
            System.out.println(ctr + ". Product: " + order.productName);
            System.out.println("   Quantity: " + order.quantity);
            System.out.println("   Ordered By: " + order.orderedBy + "\n");
            ctr++;
        }
    }
}
