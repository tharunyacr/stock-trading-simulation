package service;

public class WalletTest {

	public static void main(String[] args) {

		WalletService wallet = new WalletService(10000);

		System.out.println("Initial Balance: " + wallet.getBalance());

		wallet.addMoney(5000);

		System.out.println("After Adding Money: " + wallet.getBalance());

		wallet.deductMoney(3000);

		System.out.println("After Deduction: " + wallet.getBalance());

		wallet.deductMoney(20000);

		System.out.println("Final Balance: " + wallet.getBalance());
	}
}
