
// Inheritance

package model;

public class Admin extends User {
    public Admin(String name, String username, String password) {
        super(name, username, password);
    }

    public void displayAdminDetails() {
        System.out.println("Admin Name: " + getName());
        System.out.println("Username: " + getUsername());
    }
}
