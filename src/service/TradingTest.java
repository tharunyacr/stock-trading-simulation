package service;

public class TradingTest {

	public static void main(String[] args) {
		WalletService wallet = new WalletService(10000);
		TradingService trading = new TradingService(wallet);

		System.out.println("Starting Balance: " + wallet.getBalance());

		// Buy 5 Tata Motors shares
		trading.buyStock("Tata Motors", 750, 5);
		System.out.println("Balance after buying: " + wallet.getBalance());

		// Sell 2 Tata Motors shares
		trading.sellStock("Tata Motors", 800, 2);
		System.out.println("Balance after selling: " + wallet.getBalance());

		// Try selling more shares than owned
		trading.sellStock("Tata Motors", 800, 10);

		trading.showHoldings();
		trading.showTransactionHistory();
	}
}
