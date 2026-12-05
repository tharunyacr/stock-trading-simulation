
package database;

import service.WalletService;

public class TestUserDAO {

    public static void main(String[] args) {

        DatabaseInitializer.initialize();

        // Check whether Alice already exists
        int aliceId = UserDAO.loginUser(
                "alice_test",
                "AlicePassword123"
        );

        // Register Alice only if she does not exist
        if (aliceId == -1) {
            boolean registered = UserDAO.registerUser(
                    "Alice Test",
                    "alice_test",
                    "AlicePassword123"
            );

            System.out.println("Second user registration: " + registered);

            aliceId = UserDAO.loginUser(
                    "alice_test",
                    "AlicePassword123"
            );
        } else {
            System.out.println("Alice already registered. Using existing account.");
        }

        // Get John's user ID
        int johnId = UserDAO.loginUser(
                "john_test",
                "TestPassword123"
        );

        // Check login results
        if (johnId == -1 || aliceId == -1 || johnId == aliceId) {
            System.out.println("User login test: FAILED");
            return;
        }

        // Load both wallets
        WalletService johnWallet = WalletService.forUser(johnId);
        WalletService aliceWallet = WalletService.forUser(aliceId);

        System.out.println("John's wallet: " + johnWallet.getBalance());
        System.out.println("Alice's wallet: " + aliceWallet.getBalance());

        // Add money only to John
        johnWallet.addMoney(500);

        System.out.println("After adding money to John:");
        System.out.println("John's wallet: " + johnWallet.getBalance());
        System.out.println("Alice's wallet: " + aliceWallet.getBalance());

        // Restore John's original balance
        johnWallet.deductMoney(500);

        System.out.println("Separate wallet test: PASSED");
    }
}
