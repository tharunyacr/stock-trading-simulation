
// Inheritance and Polymorphism
package model;

public class SellOrder extends Order {

    public SellOrder(String orderId, Trader trader, Stock stock,
                     int quantity, double price) {

        super(orderId, trader, stock, quantity, price);
    }

    @Override
    public String getOrderType() {
        return "SELL";
    }
}
