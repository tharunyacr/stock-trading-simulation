package database;

public class TestStockDAO {

	public static void main(String[] args) {

		DatabaseInitializer.initialize();

		StockDAO stockDAO = new StockDAO();

		// Add a stock
		boolean added = stockDAO.addStock(
				"AAPL",
				"Apple Inc.",
				230.50
		);

		System.out.println("Stock added: " + added);

		// Display all stocks
		System.out.println("\nAll Stocks:");
		stockDAO.getAllStocks();

		// Update stock price
		boolean updated = stockDAO.updateStockPrice(
				"AAPL",
				235.75
		);

		System.out.println("\nStock updated: " + updated);

		// Display stocks after update
		System.out.println("\nStocks after update:");
		stockDAO.getAllStocks();

		// Delete stock
		boolean deleted = stockDAO.deleteStock("AAPL");

		System.out.println("\nStock deleted: " + deleted);

		// Display stocks after deletion
		System.out.println("\nStocks after deletion:");
		stockDAO.getAllStocks();
	}
}
