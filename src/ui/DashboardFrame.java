
package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Stock Trading Simulator");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 244, 250));

        // 1. Navigation Bar
        JPanel navPanel = new JPanel(new BorderLayout());
        navPanel.setBackground(new Color(15, 35, 70));
        navPanel.setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel appTitle = new JLabel("STOCK TRADING SIMULATOR");
        appTitle.setFont(new Font("Arial", Font.BOLD, 22));
        appTitle.setForeground(Color.WHITE);

        JButton portfolioButton = new JButton("MY PORTFOLIO");
        JButton logoutButton = new JButton("Logout");

        JPanel navButtons = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 15, 0)
        );
        navButtons.setOpaque(false);

        navButtons.add(portfolioButton);
        navButtons.add(logoutButton);

        navPanel.add(appTitle, BorderLayout.WEST);
        navPanel.add(navButtons, BorderLayout.EAST);

        // 2. Dashboard Content
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(
            new BoxLayout(contentPanel, BoxLayout.Y_AXIS)
        );
        contentPanel.setBackground(new Color(240, 244, 250));
        contentPanel.setBorder(
            new EmptyBorder(25, 35, 25, 35)
        );

        JLabel welcomeLabel = new JLabel(
            "Welcome to Your Dashboard"
        );
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 25));
        welcomeLabel.setForeground(new Color(20, 40, 80));
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Monitor your virtual stock investments"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // 3. Wallet Card
        JPanel walletCard = new JPanel(new BorderLayout());
        walletCard.setBackground(new Color(30, 90, 170));
        walletCard.setBorder(
            new EmptyBorder(20, 25, 20, 25)
        );
        walletCard.setMaximumSize(new Dimension(900, 110));
        walletCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel walletTitle = new JLabel(
            "VIRTUAL WALLET BALANCE"
        );
        walletTitle.setFont(new Font("Arial", Font.BOLD, 14));
        walletTitle.setForeground(Color.WHITE);

        JLabel balance = new JLabel("Rs. 1,00,000");
        balance.setFont(new Font("Arial", Font.BOLD, 28));
        balance.setForeground(Color.WHITE);

        JPanel walletText = new JPanel();
        walletText.setLayout(
            new BoxLayout(walletText, BoxLayout.Y_AXIS)
        );
        walletText.setOpaque(false);

        walletText.add(walletTitle);
        walletText.add(Box.createVerticalStrut(8));
        walletText.add(balance);

        walletCard.add(walletText, BorderLayout.WEST);

        // 4. Stock Market Heading
        JLabel stockHeading = new JLabel("Stock Market");
        stockHeading.setFont(new Font("Arial", Font.BOLD, 21));
        stockHeading.setForeground(new Color(20, 40, 80));
        stockHeading.setAlignmentX(Component.LEFT_ALIGNMENT);

        // 5. Stock Table
        String[] columns = {
            "Stock Name", "Symbol", "Price (Rs.)"
        };

        String[][] data = {
            {"Tata Motors", "TATAMOTORS", "750.00"},
            {"Infosys", "INFY", "1450.00"},
            {"Wipro", "WIPRO", "320.00"},
            {"Reliance", "RELIANCE", "1200.00"},
            {"HDFC Bank", "HDFCBANK", "1650.00"}
        };

        JTable stockTable = new JTable(data, columns);

        stockTable.setRowHeight(38);
        stockTable.setFont(new Font("Arial", Font.PLAIN, 14));
        stockTable.setSelectionBackground(
            new Color(190, 215, 245)
        );
        stockTable.setGridColor(new Color(220, 225, 235));

        JTableHeader tableHeader = stockTable.getTableHeader();
        tableHeader.setBackground(new Color(25, 55, 100));
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setFont(new Font("Arial", Font.BOLD, 14));
        tableHeader.setPreferredSize(
            new Dimension(100, 40)
        );

        JScrollPane scrollPane = new JScrollPane(stockTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollPane.setMaximumSize(
            new Dimension(900, 250)
        );

        // 6. Buy and Sell Buttons
        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 15, 10)
        );
        buttonPanel.setBackground(new Color(240, 244, 250));
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton buyButton = new JButton("BUY STOCK");
        JButton sellButton = new JButton("SELL STOCK");

        buyButton.setBackground(new Color(20, 145, 95));
        buyButton.setForeground(Color.WHITE);

        sellButton.setBackground(new Color(200, 65, 65));
        sellButton.setForeground(Color.WHITE);

        buyButton.setFont(new Font("Arial", Font.BOLD, 14));
        sellButton.setFont(new Font("Arial", Font.BOLD, 14));

        buyButton.setPreferredSize(new Dimension(150, 42));
        sellButton.setPreferredSize(new Dimension(150, 42));

        buyButton.setFocusPainted(false);
        sellButton.setFocusPainted(false);

        buttonPanel.add(buyButton);
        buttonPanel.add(sellButton);

        // Temporary Buy/Sell Actions
        buyButton.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Buy functionality will be added later."
            )
        );

        sellButton.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Sell functionality will be added later."
            )
        );

        // 7. Add Components to Content Panel
        contentPanel.add(welcomeLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(subtitle);
        contentPanel.add(Box.createVerticalStrut(25));
        contentPanel.add(walletCard);
        contentPanel.add(Box.createVerticalStrut(30));
        contentPanel.add(stockHeading);
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(scrollPane);
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(buttonPanel);

        // 8. Portfolio Navigation
        portfolioButton.addActionListener(e -> {
            new PortfolioFrame();
            dispose();
        });

        // 9. Logout Action
        logoutButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        // 10. Add Panels to Frame
        mainPanel.add(navPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }
}