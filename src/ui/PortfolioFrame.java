package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PortfolioFrame extends JFrame {

    public PortfolioFrame() {

        setTitle("My Portfolio - Stock Trading Simulator");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. Navigation Bar
        JPanel navBar = new JPanel(new BorderLayout());
        navBar.setBackground(new Color(15, 32, 65));
        navBar.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel title = new JLabel("MY PORTFOLIO");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JButton backButton = new JButton("Back to Dashboard");

        navBar.add(title, BorderLayout.WEST);
        navBar.add(backButton, BorderLayout.EAST);

        add(navBar, BorderLayout.NORTH);

        // 2. Main Content
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(new Color(240, 244, 250));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // 3. Portfolio Summary Cards
        JPanel summaryPanel = new JPanel(
            new GridLayout(1, 3, 20, 0)
        );
        summaryPanel.setOpaque(false);

        summaryPanel.add(
            createCard("TOTAL INVESTMENT", "Rs. 40,500")
        );

        summaryPanel.add(
            createCard("CURRENT VALUE", "Rs. 41,650")
        );

        summaryPanel.add(
            createCard("TOTAL PROFIT", "+ Rs. 1,150")
        );

        mainPanel.add(summaryPanel, BorderLayout.NORTH);

        // 4. Stock Holdings Table
        String[] columns = {
            "Company",
            "Symbol",
            "Quantity",
            "Buy Price",
            "Current Price",
            "Profit/Loss"
        };

        Object[][] data = {
            {"Tata Motors", "TATAMOTORS", 10, 700.00, 750.00, "+500"},
            {"Infosys", "INFY", 15, 1400.00, 1450.00, "+750"},
            {"Wipro", "WIPRO", 20, 350.00, 320.00, "-600"},
            {"Reliance", "RELIANCE", 5, 1100.00, 1200.00, "+5000"}
        };

        DefaultTableModel model = new DefaultTableModel(
            data, columns
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(40);
        table.setFont(new Font("Arial", Font.PLAIN, 13));

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        table.getTableHeader().setBackground(
            new Color(15, 32, 65)
        );

        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);

        // 5. Table Heading
        JPanel tablePanel = new JPanel(
            new BorderLayout(0, 15)
        );
        tablePanel.setOpaque(false);

        JLabel heading = new JLabel("MY STOCK HOLDINGS");
        heading.setFont(new Font("Arial", Font.BOLD, 18));

        tablePanel.add(heading, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(tablePanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // 6. Back to Dashboard Action
        backButton.addActionListener(e -> {
            new DashboardFrame();
            dispose();
        });

        setVisible(true);
    }

    // 7. Create Summary Cards
    private JPanel createCard(String heading, String value) {

        JPanel card = new JPanel(
            new GridLayout(2, 1, 5, 5)
        );

        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createEmptyBorder(20, 15, 20, 15)
        );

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
}
