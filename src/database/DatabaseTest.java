package database;

public class DatabaseTest {

	public static void main(String[] args) {

		DatabaseInitializer.initialize();

		try {
			DatabaseConnection.getConnection().close();

			System.out.println("Database connection successful!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
