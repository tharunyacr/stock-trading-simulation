package service;

import ui.UserStore;

public class TradingSession {

	// One shared session for the running application
	private static TradingSession currentSession;

	private WalletService wallet;
	private TradingService tradingService;

	private TradingSession() {
		// Load the logged-in user's wallet from the database
		wallet = WalletService.forUser(UserStore.userId);

		// Connect trading service to this wallet
		tradingService = new TradingService(wallet);
	}

	// Get the current session
	public static TradingSession getCurrent() {
		if (currentSession == null) {
			currentSession = new TradingSession();
		}

		return currentSession;
	}

	public WalletService getWallet() {
		return wallet;
	}

	public TradingService getTradingService() {
		return tradingService;
	}
}
