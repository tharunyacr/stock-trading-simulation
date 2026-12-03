package service;

import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class WalletService {

	private double balance;
	private int userId = -1;

	// Existing in-memory constructor (for testing)
	public WalletService(double initialBalance) {
		this.balance = initialBalance;
	}

	// Create a wallet connected to a registered user
	private WalletService(int userId, boolean databaseMode) {
		this.userId = userId;
		this.balance = loadBalance();
	}

	// Factory method for logged-in users
	public static WalletService forUser(int userId) {
		return new WalletService(userId, true);
	}

	// Load balance from database
	private double loadBalance() {

		String sql = "SELECT balance FROM wallets WHERE user_id = ?";

		try (Connection connection = DatabaseConnection.getConnection();
			 PreparedStatement statement = connection.prepareStatement(sql)) {

			statement.setInt(1, userId);

			try (ResultSet result = statement.executeQuery()) {
				if (result.next()) {
					return result.getDouble("balance");
				}
			}

		} catch (SQLException e) {
			System.out.println("Could not load wallet: " + e.getMessage());
		}

		return 0.0;
	}

	// Get current balance
	public double getBalance() {

		if (userId != -1) {
			balance = loadBalance();
		}

		return balance;
	}

	// Add virtual money
	public void addMoney(double amount) {

		if (amount <= 0) {
			System.out.println("Invalid amount!");
			return;
		}

		if (userId == -1) {
			balance += amount;
		} else {
			String sql = "UPDATE wallets SET balance = balance + ? WHERE user_id = ?";

			try (Connection connection = DatabaseConnection.getConnection();
				 PreparedStatement statement = connection.prepareStatement(sql)) {

				statement.setDouble(1, amount);
				statement.setInt(2, userId);

				if (statement.executeUpdate() == 0) {
					System.out.println("Wallet not found!");
					return;
				}

				balance = loadBalance();

			} catch (SQLException e) {
				System.out.println("Could not add money: " + e.getMessage());
				return;
			}
		}

		System.out.println("Money added successfully!");
	}

	// Deduct virtual money
	public boolean deductMoney(double amount) {

		if (amount <= 0) {
			System.out.println("Invalid amount!");
			return false;
		}

		if (userId == -1) {

			if (amount > balance) {
				System.out.println("Insufficient balance!");
				return false;
			}

			balance -= amount;

		} else {

			String sql = "UPDATE wallets "
					+ "SET balance = balance - ? "
					+ "WHERE user_id = ? AND balance >= ?";

			try (Connection connection = DatabaseConnection.getConnection();
				 PreparedStatement statement = connection.prepareStatement(sql)) {

				statement.setDouble(1, amount);
				statement.setInt(2, userId);
				statement.setDouble(3, amount);

				if (statement.executeUpdate() == 0) {
					System.out.println("Insufficient balance or wallet not found!");
					return false;
				}

				balance = loadBalance();

			} catch (SQLException e) {
				System.out.println("Could not deduct money: " + e.getMessage());
				return false;
			}
		}

		System.out.println("Money deducted successfully!");
		return true;
	}
}
