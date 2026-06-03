package midtermprojectattempt3;

import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// @author steven

public class MidtermProjectAttempt3 {
    static Scanner scanner = new Scanner(System.in);
    static String now = LocalDateTime.now()
                           .format(DateTimeFormatter
                           .ofPattern("M/d/yyyy h:mm a"));
    
    public static void main(String[] args) {
        // Initalization of example users and products
        DataStore.addDefaultUsers();
        DataStore.addDefaultProducts();
        
        while (true) {
            System.out.println("""
                               
                            ===

                            WAREHOUSE SYSTEM MIDTERM PROJECT

                            Instruction: To choose, input your option's number.
                            """);
            int roleChoice = promptRole();
            
            // Starts again from the top if user input is incorrect
            if (roleChoice == -1) continue;
            
            promptLogin(roleChoice);
        }
    }
    
    static int promptRole () {
        System.out.println("""
                           
                           USER ROLES:
                           
                           1. Admin
                           2. Warehouse
                           3. User
                           """);
        System.out.print("Choose a role: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            
            if (choice < 1 || choice > 3) {
                System.out.println("\nERROR! Invalid role.");
                return -1; // -1 for the if statement on main
            }
            return choice;
        } catch (NumberFormatException e) {
            System.out.println("\nERROR! Enter a valid number.");
            return -1;
        }
    }
    
    static User findUser(String username, User.Role role) {
        for (User user : DataStore.users) {
            if (username.equals(user.username) && role == user.role) {
                return user;
            }
        }
        return null;
    }
    
    static void promptLogin (int role) {
        User.Role chosenRole = AdminActions.parseRole(role);
        
        String username;
        while (true) {
            System.out.print("Username: ");
            username = scanner.nextLine();
            if (username.isEmpty())
                System.out.println("\nERROR! Blank inputs are not allowed.\n");
            else break;
        }
        
        String password;
        while (true) {
            System.out.print("Password: ");
            password = scanner.nextLine();
            if (password.isEmpty())
                System.out.println("\nERROR! Blank inputs are not allowed.\n");
            else break;
        }
        
        User found = findUser(username, chosenRole);
        if (found == null) 
            System.out.println("\nERROR! Username not found for this role.");
        else if (!found.password.equals(password))
            System.out.println("\nERROR! Incorrect password.");
        else if (!found.isActive)
            System.out.println("\nERROR! This account is inactive.");
        else {
            System.out.println("\nLogin successful.");
            directUserToRole(role, found);
        }
    }
    
    static void directUserToRole(int role, User loggedInUser) {
        switch (role) {
            case 1 -> promptAdminMenu();
            case 2 -> promptWarehouseMenu(loggedInUser);
            case 3 -> promptUserMenu(loggedInUser);
        }
    }
    
    static void promptAdminMenu () {
        while (true) {
            System.out.println("""
                               
                               ===
                               
                               ADMIN ROLE
                               
                               1. Update Password
                               2. Inactivate User
                               3. Add User
                               4. Display All Users
                               5. Display Inactive Users
                               6. Display Active Users
                               7. Display Products
                               8. Display Orders
                               9. Logout
                               """);
            System.out.print("Choose an action: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> AdminActions.updatePassword();
                    case 2 -> AdminActions.inactivateUser();
                    case 3 -> AdminActions.addUser();
                    case 4 -> AdminActions.displayAllUsers();
                    case 5 -> AdminActions.displayInactiveUsers();
                    case 6 -> AdminActions.displayActiveUsers();
                    case 7 -> AdminActions.displayProducts();
                    case 8 -> AdminActions.displayAllOrders();
                    case 9 -> {
                        return;
                    }
                    default -> {
                        System.out.println("\nERROR! Choose a valid number.");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("\nERROR! Enter a valid number.");
            }
        }
    }
    
    static void promptWarehouseMenu (User loggedInUser) {
        while (true) {
            System.out.println("""
                               
                               ===
                               
                               WAREHOUSE ROLE
                               
                               1. Add Products
                               2. Display Products
                               3. Logout
                               """);
            System.out.print("Choose an action: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> WarehouseActions.addProducts(loggedInUser.username);
                    case 2 -> AdminActions.displayProducts();
                    case 3 -> {
                        return;
                    }
                    default -> {
                        System.out.println("\nERROR! Choose a valid number.");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("\nERROR! Enter a valid number.");
            }
        }
    }
    
    static void promptUserMenu(User loggedInUser) {
        while (true) {
            System.out.println("""
                               
                               ===
                               
                               USER ROLE
                               
                               1. Order
                               2. Display Orders
                               3. Logout
                               """);
            System.out.print("Choose an action: ");
          
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> UserActions.order(loggedInUser.username);
                    case 2 -> UserActions.displayOrders(loggedInUser.username);
                    case 3 -> {
                        return;
                    }
                    default -> {
                        System.out.println("\nERROR! Choose a valid number.");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("\nERROR! Enter a valid number.");
            }
        }
    }
}
