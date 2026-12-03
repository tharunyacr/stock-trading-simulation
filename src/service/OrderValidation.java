package service;

public class OrderValidation {

	public static boolean validateOrder(
			String stock, double price, int quantity) {

		if (stock == null || stock.trim().isEmpty()) {
			System.out.println("Invalid stock name!");
			return false;
		}

		if (price <= 0) {
			System.out.println("Invalid stock price!");
			return false;
		}

		if (quantity <= 0) {
			System.out.println("Invalid quantity!");
			return false;
		}

		return true;
	}

	public static boolean validateBalance(
			double balance, double total) {

		if (total <= 0) {
			System.out.println("Invalid order amount!");
			return false;
		}

		if (total > balance) {
			System.out.println("Insufficient wallet balance!");
			return false;
		}

		return true;
	}

	public static boolean validateShares(
			int ownedQuantity, int sellQuantity) {

		if (sellQuantity <= 0) {
			System.out.println("Invalid selling quantity!");
			return false;
		}

		if (sellQuantity > ownedQuantity) {
			System.out.println("Not enough shares to sell!");
			return false;
		}

		return true;
	}
}
