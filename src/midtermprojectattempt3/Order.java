/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermprojectattempt3;

/**
 *
 * @author steven
 */
public class Order {
    String productName, orderedBy;
    int quantity;

    public Order (String productName, int quantity, String orderedBy) {
        this.productName = productName;
        this.quantity = quantity;
        this.orderedBy = orderedBy;
    }
}
