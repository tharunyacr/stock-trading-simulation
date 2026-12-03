package service;

import database.DatabaseConnection;
import ui.UserStore;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TradingService {

	private WalletService wallet;

	// Stores stock name and quantity owned for in-memory testing
	private Map<String, Integer> holdings = new HashMap<>();

	// Stores successful transactions for in-memory testing
	private List<String> transactionHistory = new ArrayList<>();

	public TradingService(WalletService wallet) {
		this.wallet = wallet;
	}

	// BUY operation
	public boolean buyStock(String stock, double price, int quantity) {

		if (stock == null || stock.trim().isEmpty()
				|| price <= 0 || quantity <= 0) {
			System.out.println("Invalid order details!");
			return false;
		}

		stock = stock.trim();
		double total = price * quantity;

		// Database-backed account
		if (UserStore.userId > 0) {
			String walletSql =
					"UPDATE wallets SET balance = balance - ? "
					+ "WHERE user_id = ? AND balance >= ?";

			String holdingSql =
					"INSERT INTO holdings (user_id, stock_name, quantity) "
					+ "VALUES (?, ?, ?) "
					+ "ON CONFLICT(user_id, stock_name) "
					+ "DO UPDATE SET quantity = quantity + excluded.quantity";

			try (Connection connection = DatabaseConnection.getConnection()) {
				connection.setAutoCommit(false);

				try {
					// Deduct money
					try (PreparedStatement statement =
							connection.prepareStatement(walletSql)) {
						statement.setDouble(1, total);
						statement.setInt(2, UserStore.userId);
						statement.setDouble(3, total);

						if (statement.executeUpdate() == 0) {
							connection.rollback();
							System.out.println("Insufficient balance!");
							return false;
						}
					}

					// Add shares to holdings
					try (PreparedStatement statement =
							connection.prepareStatement(holdingSql)) {
						statement.setInt(1, UserStore.userId);
						statement.setString(2, stock);
						statement.setInt(3, quantity);
						statement.executeUpdate();
					}

					// Save transaction record
					saveTransaction(connection, stock, "BUY",
							quantity, price, total);

					connection.commit();
					wallet.getBalance();

					System.out.println("Stock bought successfully!");
					return true;

				} catch (SQLException e) {
					connection.rollback();
					System.out.println("Buy failed: " + e.getMessage());
					return false;
				}

			} catch (SQLException e) {
				System.out.println("Database error: " + e.getMessage());
				return false;
			}
		}

		// Original in-memory behaviour
		if (!wallet.deductMoney(total)) {
			return false;
		}

		int currentQuantity = holdings.getOrDefault(stock, 0);
		holdings.put(stock, currentQuantity + quantity);

		transactionHistory.add(
				"BOUGHT " + quantity + " shares of " + stock
				+ " for Rs. " + total
		);

		System.out.println("Stock bought successfully!");
		return true;
	}

	// SELL operation
	public boolean sellStock(String stock, double price, int quantity) {

		if (stock == null || stock.trim().isEmpty()
				|| price <= 0 || quantity <= 0) {
			System.out.println("Invalid order details!");
			return false;
		}

		stock = stock.trim();
		double total = price * quantity;

		// Database-backed account
		if (UserStore.userId > 0) {
			String holdingSql =
					"UPDATE holdings SET quantity = quantity - ? "
					+ "WHERE user_id = ? AND stock_name = ? AND quantity >= ?";

			String walletSql =
					"UPDATE wallets SET balance = balance + ? "
					+ "WHERE user_id = ?";

			try (Connection connection = DatabaseConnection.getConnection()) {
				connection.setAutoCommit(false);

				try {
					// Remove shares only if enough are owned
					try (PreparedStatement statement =
							connection.prepareStatement(holdingSql)) {
						statement.setInt(1, quantity);
						statement.setInt(2, UserStore.userId);
						statement.setString(3, stock);
						statement.setInt(4, quantity);

						if (statement.executeUpdate() == 0) {
							connection.rollback();
							System.out.println("Not enough shares to sell!");
							return false;
						}
					}

					// Remove holding row if quantity becomes zero
					String deleteSql =
							"DELETE FROM holdings "
							+ "WHERE user_id = ? AND stock_name = ? AND quantity <= 0";

					try (PreparedStatement statement =
							connection.prepareStatement(deleteSql)) {
						statement.setInt(1, UserStore.userId);
						statement.setString(2, stock);
						statement.executeUpdate();
					}

					// Add sale money to wallet
					try (PreparedStatement statement =
							connection.prepareStatement(walletSql)) {
						statement.setDouble(1, total);
						statement.setInt(2, UserStore.userId);

						if (statement.executeUpdate() == 0) {
							connection.rollback();
							System.out.println("Wallet not found!");
							return false;
						}
					}

					// Save transaction record
					saveTransaction(connection, stock, "SELL",
							quantity, price, total);

					connection.commit();
					wallet.getBalance();

					System.out.println("Stock sold successfully!");
					return true;

				} catch (SQLException e) {
					connection.rollback();
					System.out.println("Sell failed: " + e.getMessage());
					return false;
				}

			} catch (SQLException e) {
				System.out.println("Database error: " + e.getMessage());
				return false;
			}
		}

		// Original in-memory behaviour
		int ownedQuantity = holdings.getOrDefault(stock, 0);

		if (quantity > ownedQuantity) {
			System.out.println("Not enough shares to sell!");
			return false;
		}

		holdings.put(stock, ownedQuantity - quantity);
		wallet.addMoney(total);

		transactionHistory.add(
				"SOLD " + quantity + " shares of " + stock
				+ " for Rs. " + total
		);

		System.out.println("Stock sold successfully!");
		return true;
	}

	// Save a transaction inside the current database transaction
	private void saveTransaction(Connection connection, String stock,
			String orderType, int quantity, double price, double total)
			throws SQLException {

		String sql =
				"INSERT INTO transactions "
				+ "(user_id, stock_name, order_type, quantity, price, total, transaction_date) "
				+ "VALUES (?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, UserStore.userId);
			statement.setString(2, stock);
			statement.setString(3, orderType);
			statement.setInt(4, quantity);
			statement.setDouble(5, price);
			statement.setDouble(6, total);
			statement.executeUpdate();
		}
	}

	// Display holdings
	public void showHoldings() {
		System.out.println("\nYour Holdings:");

		if (UserStore.userId > 0) {
			String sql =
					"SELECT stock_name, quantity FROM holdings "
					+ "WHERE user_id = ? AND quantity > 0";

			try (Connection connection = DatabaseConnection.getConnection();
				 PreparedStatement statement = connection.prepareStatement(sql)) {

				statement.setInt(1, UserStore.userId);

				try (ResultSet result = statement.executeQuery()) {
					boolean found = false;

					while (result.next()) {
						found = true;
						System.out.println(
								result.getString("stock_name") + " : "
								+ result.getInt("quantity") + " shares"
						);
					}

					if (!found) {
						System.out.println("No stocks in your portfolio.");
					}
				}

			} catch (SQLException e) {
				System.out.println("Could not load holdings: " + e.getMessage());
			}

			return;
		}

		for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
			if (entry.getValue() > 0) {
				System.out.println(
						entry.getKey() + " : " + entry.getValue() + " shares"
				);
			}
		}
	}

	// Display transaction history
	public void showTransactionHistory() {
		System.out.println("\nTransaction History:");

		if (UserStore.userId > 0) {
			String sql =
					"SELECT stock_name, order_type, quantity, total, transaction_date "
					+ "FROM transactions WHERE user_id = ? "
					+ "ORDER BY id DESC";

			try (Connection connection = DatabaseConnection.getConnection();
				 PreparedStatement statement = connection.prepareStatement(sql)) {

				statement.setInt(1, UserStore.userId);

				try (ResultSet result = statement.executeQuery()) {
					boolean found = false;

					while (result.next()) {
						found = true;
						System.out.println(
								result.getString("order_type") + " "
								+ result.getInt("quantity") + " shares of "
								+ result.getString("stock_name")
								+ " for Rs. " + result.getDouble("total")
								+ " on " + result.getString("transaction_date")
						);
					}

					if (!found) {
						System.out.println("No transactions yet.");
					}
				}

			} catch (SQLException e) {
				System.out.println("Could not load transaction history: "
						+ e.getMessage());
			}

			return;
		}

		for (String transaction : transactionHistory) {
			System.out.println(transaction);
		}
	}
}
