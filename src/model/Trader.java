
// inheritence
package model;

public class Trader extends User {

    public Trader(String name, String username, String password) {
        super(name, username, password);
    }

    public void displayTraderDetails() {
        System.out.println("Trader Name: " + getName());
        System.out.println("Username: " + getUsername());
    }
}
