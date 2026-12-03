
package service;

public class TradingTest {

    private static void check(boolean condition, String testName) {
        if (condition) {
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName);
            throw new AssertionError(testName);
        }
    }

    public static void main(String[] args) {

        WalletService wallet = new WalletService(10000);
        TradingService trading = new TradingService(wallet);

        System.out.println("===== STOCKX TRADING TESTS =====");
        System.out.println("Starting Balance: Rs. " + wallet.getBalance());

        // Test 1: Successful purchase
        check(trading.buyStock("Tata Motors", 750, 5),
                "Successful stock purchase");

        check(wallet.getBalance() == 6250,
                "Wallet balance after buying");

        // Test 2: Insufficient wallet balance
        check(!trading.buyStock("Tata Motors", 1000, 10),
                "Insufficient wallet balance rejected");

        // Test 3: Invalid stock name
        check(!trading.buyStock("", 100, 1),
                "Invalid stock name rejected");

        // Test 4: Invalid stock price
        check(!trading.buyStock("Tata Motors", -100, 1),
                "Invalid stock price rejected");

        // Test 5: Invalid quantity
        check(!trading.buyStock("Tata Motors", 100, 0),
                "Invalid quantity rejected");

        // Test 6: Successful sale
        check(trading.sellStock("Tata Motors", 800, 2),
                "Successful stock sale");

        check(wallet.getBalance() == 7850,
                "Wallet balance after selling");

        // Test 7: Insufficient shares
        check(!trading.sellStock("Tata Motors", 800, 10),
                "Insufficient shares rejected");

        System.out.println("\n===== FINAL RESULTS =====");

        System.out.println("Final Balance: Rs. " + wallet.getBalance());

        trading.showHoldings();
        trading.showTransactionHistory();

        System.out.println("\nAll trading tests completed!");
    }
}
