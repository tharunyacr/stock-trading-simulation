package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class ProfitLossFrame extends JFrame {

    private final Color NAVY = new Color(15, 25, 45);
    private final Color BLUE = new Color(45, 110, 245);
    private final Color BG = new Color(242, 246, 252);
    private final Color GREEN = new Color(16, 160, 115);
    private final Color RED = new Color(220, 70, 85);

    public ProfitLossFrame() {

        setTitle("STOCKX - Profit & Loss Report");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("Profit & Loss Report");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        header.add(title, BorderLayout.WEST);

        mainPanel.add(header, BorderLayout.NORTH);

        // Content
        JPanel content = new JPanel(new BorderLayout(20, 25));
        content.setBackground(BG);
        content.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Summary cards
        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 0));
        cards.setBackground(BG);

        cards.add(createCard("TOTAL INVESTMENT", "Rs. 40,500", BLUE));
        cards.add(createCard("CURRENT VALUE", "Rs. 41,650", BLUE));
        cards.add(createCard("TOTAL PROFIT", "+ Rs. 1,150", GREEN));

        content.add(cards, BorderLayout.NORTH);

        // Table
        String[] columns = {
            "Stock Name", "Symbol", "Quantity",
            "Avg. Buy Price", "Current Price",
            "Investment", "Current Value", "Profit/Loss"
        };

        Object[][] data = {
            {"Tata Motors", "TATAMOTORS", 10, 700, 750, 7000, 7500, "+500"},
            {"Infosys", "INFY", 15, 1400, 1450, 21000, 21750, "+750"},
            {"Wipro", "WIPRO", 20, 350, 320, 7000, 6400, "-600"},
            {"Reliance", "RELIANCE", 5, 1100, 1200, 5500, 6000, "+500"}
        };

        DefaultTableModel model = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(45);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 12)
        );
        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);

        table.setGridColor(new Color(225, 230, 240));
        table.setSelectionBackground(new Color(220, 235, 255));

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value,
                    boolean selected, boolean focused,
                    int row, int column) {

                Component component = super.getTableCellRendererComponent(
                    table, value, selected, focused, row, column
                );

                if (!selected && column == 7) {
                    String result = value.toString();

                    component.setForeground(
                        result.startsWith("+") ? GREEN : RED
                    );

                    setFont(new Font("Segoe UI", Font.BOLD, 13));

                } else if (!selected) {
                    component.setForeground(NAVY);
                    setFont(new Font("Segoe UI", Font.PLAIN, 13));
                }

                return component;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(
            BorderFactory.createTitledBorder("Stock-wise Profit & Loss")
        );
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        content.add(tablePanel, BorderLayout.CENTER);

        // Back button
        JButton backButton = new JButton("Back to Dashboard");
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(BLUE);
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setPreferredSize(new Dimension(190, 42));

        backButton.addActionListener(e -> {
            new DashboardFrame();
            dispose();
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(BG);
        bottomPanel.add(backButton);

        content.add(bottomPanel, BorderLayout.SOUTH);

        mainPanel.add(content, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private JPanel createCard(String heading, String value, Color valueColor) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel headingLabel = new JLabel(heading);
        headingLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        headingLabel.setForeground(Color.GRAY);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 23));
        valueLabel.setForeground(valueColor);

        card.add(headingLabel);
        card.add(valueLabel);

        return card;
    }
}