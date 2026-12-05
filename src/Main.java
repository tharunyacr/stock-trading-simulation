
import database.DatabaseInitializer;
import ui.LoginFrame;

public class Main {

    public static void main(String[] args) {

        // Initialize database before opening the application
        DatabaseInitializer.initialize();

        // Open login screen
        new LoginFrame();
    }
}
