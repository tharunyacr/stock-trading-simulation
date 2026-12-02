
// Encapsulation
package model;

public class Stock {

    private String stockName;
    private String symbol;
    private double price;
    private int quantity;

    public Stock(String stockName, String symbol, double price, int quantity) {
        this.stockName = stockName;
        this.symbol = symbol;
        this.price = price;
        this.quantity = quantity;
    }

    public String getStockName() {
        return stockName;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void displayStockDetails() {
        System.out.println("Stock Name: " + stockName);
        System.out.println("Symbol: " + symbol);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }
}
