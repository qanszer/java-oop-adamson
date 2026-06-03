/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermprojectattempt3;

import static midtermprojectattempt3.MidtermProjectAttempt3.now;

/**
 *
 * @author steven
 */
public class Product {
    String name, createdDate, createdBy;
    int quantity;
    boolean isActive;

    public Product (String name, int quantity, String createdBy) {
        this.name = name;
        this.quantity = quantity;
        this.isActive = true;
        this.createdDate = now;
        this.createdBy = createdBy;
    }
}
