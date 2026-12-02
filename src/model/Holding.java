
// Encapsulation
package model;

public class Holding {

    private Trader trader;
    private Stock stock;
    private int quantity;
    private double averagePrice;

    public Holding(Trader trader, Stock stock,
                   int quantity, double averagePrice) {

        this.trader = trader;
        this.stock = stock;
        this.quantity = quantity;
        this.averagePrice = averagePrice;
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

    public double getAveragePrice() {
        return averagePrice;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setAveragePrice(double averagePrice) {
        this.averagePrice = averagePrice;
    }

    public void displayHoldingDetails() {
        System.out.println("Trader: " + trader.getName());
        System.out.println("Stock: " + stock.getStockName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Average Price: " + averagePrice);
    }
}
