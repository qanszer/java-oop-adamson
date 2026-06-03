/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermprojectattempt3;

/**
 *
 * @author steven
 */
public class User {
    String username, password;
    Role role;
    boolean isActive;
    
    public enum Role {
        ADMIN, WAREHOUSE, USER
    }

    public User (String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.isActive = true;
    }
}
