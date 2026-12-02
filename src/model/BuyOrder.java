
// Inheritance and Polymorphism
package model;

public class BuyOrder extends Order {

    public BuyOrder(String orderId, Trader trader, Stock stock,
                    int quantity, double price) {

        super(orderId, trader, stock, quantity, price);
    }

    @Override
    public String getOrderType() {
        return "BUY";
    }
}
