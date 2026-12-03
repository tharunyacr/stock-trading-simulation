package database;

import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class UserDAO {

	private static String hashPassword(String password) throws Exception {
		byte[] salt = new byte[16];
		new SecureRandom().nextBytes(salt);

		KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 120000, 256);
		byte[] hash = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
				.generateSecret(spec).getEncoded();

		return Base64.getEncoder().encodeToString(salt)
				+ ":" + Base64.getEncoder().encodeToString(hash);
	}

	private static boolean verifyPassword(String password, String storedPassword)
			throws Exception {
		String[] parts = storedPassword.split(":");
		byte[] salt = Base64.getDecoder().decode(parts[0]);
		byte[] expectedHash = Base64.getDecoder().decode(parts[1]);

		KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 120000, 256);
		byte[] actualHash = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
				.generateSecret(spec).getEncoded();

		if (actualHash.length != expectedHash.length) {
			return false;
		}

		int difference = 0;
		for (int i = 0; i < actualHash.length; i++) {
			difference |= actualHash[i] ^ expectedHash[i];
		}
		return difference == 0;
	}

	public static boolean registerUser(String fullName, String username, String password) {
		String sql = "INSERT INTO users (full_name, username, password_hash) VALUES (?, ?, ?)";

		try (Connection connection = DatabaseConnection.getConnection();
			 PreparedStatement statement = connection.prepareStatement(
					 sql, Statement.RETURN_GENERATED_KEYS)) {

			statement.setString(1, fullName);
			statement.setString(2, username);
			statement.setString(3, hashPassword(password));
			statement.executeUpdate();

			try (ResultSet keys = statement.getGeneratedKeys()) {
				if (keys.next()) {
					int userId = keys.getInt(1);
					try (PreparedStatement wallet = connection.prepareStatement(
							"INSERT INTO wallets (user_id, balance) VALUES (?, ?)")) {
						wallet.setInt(1, userId);
						wallet.setDouble(2, 10000.0);
						wallet.executeUpdate();
					}
				}
			}
			return true;
		} catch (Exception e) {
			System.out.println("Registration failed: " + e.getMessage());
			return false;
		}
	}

	public static int loginUser(String username, String password) {
		String sql = "SELECT id, password_hash FROM users WHERE username = ?";

		try (Connection connection = DatabaseConnection.getConnection();
			 PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, username);

			try (ResultSet result = statement.executeQuery()) {
				if (result.next()) {
					String storedHash = result.getString("password_hash");
					if (verifyPassword(password, storedHash)) {
						return result.getInt("id");
					}
				}
			}
		} catch (Exception e) {
			System.out.println("Login failed: " + e.getMessage());
		}
		return -1;
	}
}
