package ui;

import database.DatabaseConnection;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class PortfolioFrame extends JFrame {

	private final JLabel stockCountLabel;
	private final JLabel totalSharesLabel;
	private final JLabel walletBalanceLabel;
	private final DefaultTableModel model;

	public PortfolioFrame() {
		setTitle("My Portfolio - Stock Trading Simulator");
		setSize(1000, 700);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		JPanel navBar = new JPanel(new BorderLayout());
		navBar.setBackground(new Color(15, 32, 65));
		navBar.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

		JLabel title = new JLabel("MY PORTFOLIO");
		title.setForeground(Color.WHITE);
		title.setFont(new Font("Arial", Font.BOLD, 22));
		JButton backButton = new JButton("Back to Dashboard");
		navBar.add(title, BorderLayout.WEST);
		navBar.add(backButton, BorderLayout.EAST);
		add(navBar, BorderLayout.NORTH);

		JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
		mainPanel.setBackground(new Color(240, 244, 250));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

		JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 20, 0));
		summaryPanel.setOpaque(false);
		JPanel stockCard = createCard("STOCKS OWNED", "0");
		JPanel sharesCard = createCard("TOTAL SHARES", "0");
		JPanel walletCard = createCard("WALLET BALANCE", "Rs. 0.00");
		stockCountLabel = (JLabel) stockCard.getComponent(1);
		totalSharesLabel = (JLabel) sharesCard.getComponent(1);
		walletBalanceLabel = (JLabel) walletCard.getComponent(1);
		summaryPanel.add(stockCard);
		summaryPanel.add(sharesCard);
		summaryPanel.add(walletCard);
		mainPanel.add(summaryPanel, BorderLayout.NORTH);

		String[] columns = {"Stock Name", "Quantity Owned"};
		model = new DefaultTableModel(columns, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		JTable table = new JTable(model);
		table.setRowHeight(40);
		table.setFont(new Font("Arial", Font.PLAIN, 13));
		table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
		table.getTableHeader().setBackground(new Color(15, 32, 65));
		table.getTableHeader().setForeground(Color.WHITE);

		JPanel tablePanel = new JPanel(new BorderLayout(0, 15));
		tablePanel.setOpaque(false);
		JLabel heading = new JLabel("MY STOCK HOLDINGS");
		heading.setFont(new Font("Arial", Font.BOLD, 18));
		tablePanel.add(heading, BorderLayout.NORTH);
		tablePanel.add(new JScrollPane(table), BorderLayout.CENTER);
		mainPanel.add(tablePanel, BorderLayout.CENTER);
		add(mainPanel, BorderLayout.CENTER);

		loadPortfolio();
		backButton.addActionListener(e -> {
			new DashboardFrame();
			dispose();
		});
		setVisible(true);
	}

	private JPanel createCard(String heading, String value) {
		JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
		card.setBackground(Color.WHITE);
		card.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

		JLabel title = new JLabel(heading);
		title.setFont(new Font("Arial", Font.BOLD, 12));
		title.setForeground(Color.GRAY);
		JLabel amount = new JLabel(value);
		amount.setFont(new Font("Arial", Font.BOLD, 21));
		amount.setForeground(new Color(20, 80, 150));
		card.add(title);
		card.add(amount);
		return card;
	}

	private void loadPortfolio() {
		if (UserStore.userId <= 0) {
			JOptionPane.showMessageDialog(this,
					"Please login to view your portfolio.",
					"Login Required", JOptionPane.WARNING_MESSAGE);
			dispose();
			return;
		}

		String holdingsSql = "SELECT stock_name, quantity FROM holdings "
				+ "WHERE user_id = ? AND quantity > 0";
		String walletSql = "SELECT balance FROM wallets WHERE user_id = ?";
		int stockCount = 0;
		int totalShares = 0;

		try (Connection connection = DatabaseConnection.getConnection()) {
			try (PreparedStatement statement = connection.prepareStatement(holdingsSql)) {
				statement.setInt(1, UserStore.userId);
				try (ResultSet result = statement.executeQuery()) {
					while (result.next()) {
						String stockName = result.getString("stock_name");
						int quantity = result.getInt("quantity");
						model.addRow(new Object[]{stockName, quantity});
						stockCount++;
						totalShares += quantity;
					}
				}
			}

			double balance = 0.0;
			try (PreparedStatement statement = connection.prepareStatement(walletSql)) {
				statement.setInt(1, UserStore.userId);
				try (ResultSet result = statement.executeQuery()) {
					if (result.next()) {
						balance = result.getDouble("balance");
					}
				}
			}

			stockCountLabel.setText(String.valueOf(stockCount));
			totalSharesLabel.setText(String.valueOf(totalShares));
			walletBalanceLabel.setText(String.format("Rs. %.2f", balance));
			if (stockCount == 0) {
				model.addRow(new Object[]{"No stocks purchased yet", 0});
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this,
					"Could not load portfolio: " + e.getMessage(),
					"Database Error", JOptionPane.ERROR_MESSAGE);
		}
	}
}
