package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StockDAO {

	// Add a new stock
	public boolean addStock(String symbol, String stockName, double price) {
		String sql = "INSERT INTO stocks (symbol, stock_name, price) VALUES (?, ?, ?)";

		try (Connection connection = DatabaseConnection.getConnection();
			 PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, symbol);
			statement.setString(2, stockName);
			statement.setDouble(3, price);
			return statement.executeUpdate() > 0;
		} catch (SQLException e) {
			System.out.println("Error adding stock: " + e.getMessage());
			return false;
		}
	}

	// Display all stocks
	public void getAllStocks() {
		String sql = "SELECT * FROM stocks";

		try (Connection connection = DatabaseConnection.getConnection();
			 PreparedStatement statement = connection.prepareStatement(sql);
			 ResultSet result = statement.executeQuery()) {
			while (result.next()) {
				System.out.println("Stock ID: " + result.getInt("stock_id"));
				System.out.println("Symbol: " + result.getString("symbol"));
				System.out.println("Stock Name: " + result.getString("stock_name"));
				System.out.println("Price: " + result.getDouble("price"));
				System.out.println("------------------------");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// Update stock price
	public boolean updateStockPrice(String symbol, double newPrice) {
		String sql = "UPDATE stocks SET price = ? WHERE symbol = ?";

		try (Connection connection = DatabaseConnection.getConnection();
			 PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setDouble(1, newPrice);
			statement.setString(2, symbol);
			return statement.executeUpdate() > 0;
		} catch (SQLException e) {
			System.out.println("Error updating stock: " + e.getMessage());
			return false;
		}
	}

	// Delete a stock
	public boolean deleteStock(String symbol) {
		String sql = "DELETE FROM stocks WHERE symbol = ?";

		try (Connection connection = DatabaseConnection.getConnection();
			 PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, symbol);
			return statement.executeUpdate() > 0;
		} catch (SQLException e) {
			System.out.println("Error deleting stock: " + e.getMessage());
			return false;
		}
	}
}
