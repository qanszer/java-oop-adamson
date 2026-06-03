/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermprojectattempt3;

import java.util.ArrayList;

/**
 *
 * @author steven
 */
public class DataStore {
    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Product> products = new ArrayList<>();
    static ArrayList<Order> orders = new ArrayList<>();
    
    static void addDefaultUsers() {
        //                  Username   |  Password    |       Role
        users.add(new User("admin",       "admin",       User.Role.ADMIN));
        users.add(new User("warehouse",   "warehouse",   User.Role.WAREHOUSE));
        users.add(new User("user",        "user",        User.Role.USER));
        
        User inactiveUser = new User("extra", "extra", User.Role.WAREHOUSE);
        inactiveUser.isActive = false;
        users.add(inactiveUser);
    }
    
    static void addDefaultProducts() {
        //                       ProductName  | Quantity  |  CreatedBy
        products.add(new Product("keyboard",      5,        "warehouse"));
        products.add(new Product("mouse",         30,       "warehouse"));
        products.add(new Product("tumbler",       10,       "warehouse"));
        products.add(new Product("alarm clock",   42,       "admin"));
    }
    
    static ArrayList<User> getActiveUsers() {
        ArrayList<User> activeUsers = new ArrayList<>();
        for (User aUser: DataStore.users) {
            if (aUser.isActive) activeUsers.add(aUser);
        }
        return activeUsers;
    }
}
