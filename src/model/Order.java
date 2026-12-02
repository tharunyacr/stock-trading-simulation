
// Abstraction
package model;

public abstract class Order {

    private String orderId;
    private Trader trader;
    private Stock stock;
    private int quantity;
    private double price;

    public Order(String orderId, Trader trader, Stock stock,
                 int quantity, double price) {

        this.orderId = orderId;
        this.trader = trader;
        this.stock = stock;
        this.quantity = quantity;
        this.price = price;
    }

    public String getOrderId() {
        return orderId;
    }

    public Trader getTrader() {
        return trader;
    }

    public Stock getStock() {
        return stock;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public abstract String getOrderType();

    public void displayOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Trader: " + trader.getName());
        System.out.println("Stock: " + stock.getStockName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);
        System.out.println("Order Type: " + getOrderType());
    }
}
