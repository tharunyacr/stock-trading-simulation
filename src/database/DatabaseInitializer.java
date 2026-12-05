package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

	public static void initialize() {
		try (Connection connection = DatabaseConnection.getConnection();
			 Statement statement = connection.createStatement()) {

			statement.execute("""
				CREATE TABLE IF NOT EXISTS users (
					id INTEGER PRIMARY KEY AUTOINCREMENT,
					full_name TEXT NOT NULL,
					username TEXT NOT NULL UNIQUE,
					password_hash TEXT NOT NULL
				)
				""");

			statement.execute("""
				CREATE TABLE IF NOT EXISTS wallets (
					user_id INTEGER PRIMARY KEY,
					balance REAL NOT NULL DEFAULT 10000,
					FOREIGN KEY (user_id) REFERENCES users(id)
				)
				""");

			statement.execute("""
				CREATE TABLE IF NOT EXISTS holdings (
					id INTEGER PRIMARY KEY AUTOINCREMENT,
					user_id INTEGER NOT NULL,
					stock_name TEXT NOT NULL,
					quantity INTEGER NOT NULL DEFAULT 0,
					UNIQUE(user_id, stock_name),
					FOREIGN KEY (user_id) REFERENCES users(id)
				)
				""");

			statement.execute("""
				CREATE TABLE IF NOT EXISTS transactions (
					id INTEGER PRIMARY KEY AUTOINCREMENT,
					user_id INTEGER NOT NULL,
					stock_name TEXT NOT NULL,
					order_type TEXT NOT NULL,
					quantity INTEGER NOT NULL,
					price REAL NOT NULL,
					total REAL NOT NULL,
					transaction_date DATETIME DEFAULT CURRENT_TIMESTAMP,
					FOREIGN KEY (user_id) REFERENCES users(id)
				)
				""");

statement.execute("""
    CREATE TABLE IF NOT EXISTS stocks (
        stock_id INTEGER PRIMARY KEY AUTOINCREMENT,
        symbol TEXT NOT NULL UNIQUE,
        stock_name TEXT NOT NULL,
        price REAL NOT NULL CHECK(price >= 0),
        created_at DATETIME DEFAULT CURRENT_TIMESTAMP
    )
    """);


			System.out.println("STOCKX database initialized!");
			System.out.println("All tables created successfully!");
		} catch (SQLException e) {
			System.out.println("Database initialization failed!");
			e.printStackTrace();
		}
	}
}
