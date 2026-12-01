package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class TransactionHistoryFrame extends JFrame {

    private final Color NAVY = new Color(15, 25, 45);
    private final Color BLUE = new Color(45, 110, 245);
    private final Color BG = new Color(242, 246, 252);
    private final Color TEXT = new Color(35, 45, 65);
    private final Color GREEN = new Color(16, 160, 115);
    private final Color RED = new Color(220, 70, 85);

    public TransactionHistoryFrame() {

        setTitle("STOCKX - Transaction History");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("TRANSACTION HISTORY");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JButton backButton = new JButton("Back to Dashboard");
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        backButton.setBackground(BLUE);
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        backButton.addActionListener(e -> {
            new DashboardFrame();
            dispose();
        });

        header.add(title, BorderLayout.WEST);
        header.add(backButton, BorderLayout.EAST);

        // Content
        JPanel content = new JPanel(new BorderLayout(15, 20));
        content.setBackground(BG);
        content.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel heading = new JLabel("Your Recent Transactions");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(TEXT);

        JLabel subtitle = new JLabel(
                "View your stock buying and selling activity."
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setBackground(BG);
        headingPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(subtitle);

        // Table
        String[] columns = {
                "Stock Name",
                "Symbol",
                "Type",
                "Quantity",
                "Price (Rs.)",
                "Total (Rs.)",
                "Date"
        };

        Object[][] data = {
                {"Tata Motors", "TATAMOTORS", "BUY", 10, 750, 7500, "01-12-2026"},
                {"Infosys", "INFY", "BUY", 5, 1450, 7250, "30-11-2026"},
                {"Wipro", "WIPRO", "SELL", 10, 320, 3200, "29-11-2026"},
                {"Reliance", "RELIANCE", "BUY", 2, 1200, 2400, "28-11-2026"},
                {"Tata Motors", "TATAMOTORS", "SELL", 5, 750, 3750, "27-11-2026"}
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
        table.setForeground(TEXT);
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(230, 235, 245));
        table.setSelectionBackground(new Color(220, 232, 255));
        table.setSelectionForeground(TEXT);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tableHeader.setBackground(NAVY);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setPreferredSize(new Dimension(100, 45));
        tableHeader.setReorderingAllowed(false);

        table.getColumnModel().getColumn(2).setCellRenderer(
                new javax.swing.table.DefaultTableCellRenderer() {

                    @Override
                    public Component getTableCellRendererComponent(
                            JTable table, Object value,
                            boolean isSelected, boolean hasFocus,
                            int row, int column) {

                        JLabel label = (JLabel) super.getTableCellRendererComponent(
                                table, value, isSelected, hasFocus, row, column
                        );

                        label.setHorizontalAlignment(SwingConstants.CENTER);
                        label.setFont(new Font("Segoe UI", Font.BOLD, 13));

                        if ("BUY".equals(value)) {
                            label.setForeground(GREEN);
                        } else {
                            label.setForeground(RED);
                        }

                        return label;
                    }
                }
        );

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(
                new Color(225, 230, 240)
        ));

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        content.add(headingPanel, BorderLayout.NORTH);
        content.add(tablePanel, BorderLayout.CENTER);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(content, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }
}