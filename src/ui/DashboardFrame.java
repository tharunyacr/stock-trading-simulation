
package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;

public class DashboardFrame extends JFrame {

    private final Color NAVY = new Color(15, 25, 45);
    private final Color BLUE = new Color(45, 110, 245);
    private final Color BG = new Color(242, 246, 252);
    private final Color TEXT = new Color(35, 45, 65);
    private final Color GREEN = new Color(16, 160, 115);
    private final Color RED = new Color(220, 70, 85);

    public DashboardFrame() {

        setTitle("STOCKX - Trading Dashboard");
        setSize(1250, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);

        // ================= SIDEBAR =================

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(NAVY);
        sidebar.setPreferredSize(new Dimension(220, 800));
        sidebar.setBorder(new EmptyBorder(30, 20, 25, 20));

        JLabel logo = new JLabel("STOCKX");
        logo.setFont(new Font("Arial", Font.BOLD, 28));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel tagline = new JLabel("TRADE SMART");
        tagline.setFont(new Font("Arial", Font.PLAIN, 11));
        tagline.setForeground(new Color(150, 170, 205));
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(tagline);
        sidebar.add(Box.createVerticalStrut(65));

        JLabel menuTitle = new JLabel("MAIN MENU");
        menuTitle.setForeground(new Color(130, 150, 185));
        menuTitle.setFont(new Font("Arial", Font.BOLD, 11));
        menuTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(menuTitle);
        sidebar.add(Box.createVerticalStrut(18));

        JButton dashboardBtn = sideButton("▦   Dashboard", true);
        JButton portfolioBtn = sideButton("▤   My Portfolio", false);
        JButton historyBtn = sideButton("▤   Transaction History", false);
        JButton profitLossBtn = sideButton("▤   Profit & Loss", false);
        JButton logoutBtn = sideButton("↪   Logout", false);

        sidebar.add(dashboardBtn);
        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(portfolioBtn);
        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(historyBtn);
        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(profitLossBtn);

        sidebar.add(Box.createVerticalGlue());
        sidebar.add(logoutBtn);

        // ================= SIDEBAR ACTIONS =================

        dashboardBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this, "You are already on Dashboard."
                )
        );

        portfolioBtn.addActionListener(e -> {
            new PortfolioFrame();
            dispose();
        });

        historyBtn.addActionListener(e -> {
            new TransactionHistoryFrame();
            dispose();
        });

        profitLossBtn.addActionListener(e -> {
            new ProfitLossFrame();
            dispose();
        });

        logoutBtn.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        // ================= MAIN CONTENT =================

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(BG);
        content.setBorder(new EmptyBorder(28, 32, 30, 32));

        // HEADER

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
        header.setPreferredSize(new Dimension(950, 55));

        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(TEXT);

        JLabel userLabel = new JLabel("Welcome, Trader");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setForeground(new Color(90, 105, 130));

        header.add(heading, BorderLayout.WEST);
        header.add(userLabel, BorderLayout.EAST);

        content.add(header);
        content.add(Box.createVerticalStrut(20));

        // ================= HERO BANNER =================

        GradientPanel banner = new GradientPanel();
        banner.setLayout(new BorderLayout());
        banner.setBorder(new EmptyBorder(25, 28, 25, 28));
        banner.setAlignmentX(Component.LEFT_ALIGNMENT);
        banner.setMaximumSize(new Dimension(Integer.MAX_VALUE, 135));
        banner.setPreferredSize(new Dimension(950, 135));

        JPanel bannerText = new JPanel();
        bannerText.setLayout(new BoxLayout(bannerText, BoxLayout.Y_AXIS));
        bannerText.setOpaque(false);

        JLabel bannerTitle = new JLabel(
                "Make smarter investment decisions."
        );
        bannerTitle.setFont(new Font("Arial", Font.BOLD, 23));
        bannerTitle.setForeground(Color.WHITE);

        JLabel bannerSub = new JLabel(
                "Explore the market, manage your portfolio and track your performance."
        );
        bannerSub.setFont(new Font("Arial", Font.PLAIN, 13));
        bannerSub.setForeground(new Color(225, 235, 255));

        bannerText.add(bannerTitle);
        bannerText.add(Box.createVerticalStrut(12));
        bannerText.add(bannerSub);

        banner.add(bannerText, BorderLayout.CENTER);

        content.add(banner);
        content.add(Box.createVerticalStrut(23));

        // ================= SUMMARY CARDS =================

        JPanel cards = new JPanel(new GridLayout(1, 3, 17, 0));
        cards.setOpaque(false);
        cards.setAlignmentX(Component.LEFT_ALIGNMENT);
        cards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        cards.setPreferredSize(new Dimension(950, 120));

        cards.add(createCard(
                "VIRTUAL WALLET",
                "Rs. 1,00,000",
                "Available balance",
                BLUE,
                "₹"
        ));

        cards.add(createCard(
                "TOTAL INVESTMENT",
                "Rs. 40,500",
                "Sample portfolio value",
                GREEN,
                "↗"
        ));

        cards.add(createCard(
                "TOTAL PROFIT",
                "+ Rs. 1,150",
                "Sample profit",
                GREEN,
                "+"
        ));

        content.add(cards);
        content.add(Box.createVerticalStrut(28));

        // ================= MARKET SECTION =================

        JPanel middle = new JPanel(new GridLayout(1, 2, 18, 0));
        middle.setOpaque(false);
        middle.setAlignmentX(Component.LEFT_ALIGNMENT);
        middle.setMaximumSize(new Dimension(Integer.MAX_VALUE, 250));
        middle.setPreferredSize(new Dimension(950, 250));

        // MARKET TABLE

        JPanel marketPanel = whitePanel();
        marketPanel.setLayout(new BorderLayout(0, 12));
        marketPanel.setBorder(new EmptyBorder(17, 17, 17, 17));

        JLabel marketTitle = sectionTitle("Market Overview");

        String[] columns = {
                "STOCK", "PRICE", "CHANGE"
        };

        String[][] data = {
                {"Tata Motors", "750.00", "+2.4%"},
                {"Infosys", "1450.00", "+1.8%"},
                {"Wipro", "320.00", "-1.2%"},
                {"Reliance", "1200.00", "+3.1%"},
                {"HDFC Bank", "1650.00", "+0.9%"}
        };

        JTable table = new JTable(data, columns);

        table.setRowHeight(32);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setForeground(TEXT);
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(235, 239, 245));
        table.setShowVerticalLines(false);
        table.setSelectionBackground(new Color(225, 235, 255));

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 11));
        tableHeader.setForeground(new Color(100, 115, 140));
        tableHeader.setBackground(new Color(247, 249, 253));
        tableHeader.setPreferredSize(new Dimension(100, 30));
        tableHeader.setReorderingAllowed(false);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createEmptyBorder());

        marketPanel.add(marketTitle, BorderLayout.NORTH);
        marketPanel.add(tableScroll, BorderLayout.CENTER);

        // MARKET CHART

        JPanel chartPanel = whitePanel();
        chartPanel.setLayout(new BorderLayout(0, 10));
        chartPanel.setBorder(new EmptyBorder(17, 17, 17, 17));

        JLabel chartTitle = sectionTitle("Market Performance");

        JLabel chartSubtitle = new JLabel("Sample market trend");
        chartSubtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        chartSubtitle.setForeground(Color.GRAY);

        JPanel chartHeading = new JPanel();
        chartHeading.setLayout(new BoxLayout(chartHeading, BoxLayout.Y_AXIS));
        chartHeading.setOpaque(false);

        chartHeading.add(chartTitle);
        chartHeading.add(Box.createVerticalStrut(5));
        chartHeading.add(chartSubtitle);

        chartPanel.add(chartHeading, BorderLayout.NORTH);
        chartPanel.add(new MarketChart(), BorderLayout.CENTER);

        middle.add(marketPanel);
        middle.add(chartPanel);

        content.add(middle);
        content.add(Box.createVerticalStrut(22));

        // ================= BUY AND SELL BUTTONS =================

        JPanel actionPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 12, 0)
        );

        actionPanel.setOpaque(false);
        actionPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        actionPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 50)
        );

        JButton buyButton = new JButton("BUY STOCK");
        JButton sellButton = new JButton("SELL STOCK");

        styleActionButton(buyButton, GREEN);
        styleActionButton(sellButton, RED);

        buyButton.addActionListener(e -> {
            new BuySellFrame("BUY");
            dispose();
        });

        sellButton.addActionListener(e -> {
            new BuySellFrame("SELL");
            dispose();
        });

        actionPanel.add(buyButton);
        actionPanel.add(sellButton);

        content.add(actionPanel);

        // ================= SCROLL PANEL =================

        JScrollPane mainScroll = new JScrollPane(content);
        mainScroll.setBorder(BorderFactory.createEmptyBorder());
        mainScroll.getVerticalScrollBar().setUnitIncrement(18);
        mainScroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        mainScroll.getViewport().setBackground(BG);

        root.add(sidebar, BorderLayout.WEST);
        root.add(mainScroll, BorderLayout.CENTER);

        add(root);

        setVisible(true);
    }

    // ================= SIDEBAR BUTTON =================

    private JButton sideButton(String text, boolean active) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(active ? BLUE : NAVY);

        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.setMaximumSize(new Dimension(180, 45));
        button.setPreferredSize(new Dimension(180, 45));

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // ================= SUMMARY CARD =================

    private JPanel createCard(
            String title,
            String value,
            String description,
            Color accent,
            String symbol
    ) {

        JPanel card = whitePanel();

        card.setLayout(new BorderLayout(12, 0));

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                        0, 4, 0, 0, accent
                ),
                new EmptyBorder(15, 17, 15, 12)
        ));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 11));
        titleLabel.setForeground(Color.GRAY);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 20));
        valueLabel.setForeground(TEXT);

        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        descLabel.setForeground(Color.GRAY);

        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(9));
        textPanel.add(valueLabel);
        textPanel.add(Box.createVerticalStrut(6));
        textPanel.add(descLabel);

        JLabel icon = new JLabel(symbol);
        icon.setFont(new Font("Arial", Font.BOLD, 25));
        icon.setForeground(accent);

        card.add(textPanel, BorderLayout.CENTER);
        card.add(icon, BorderLayout.EAST);

        return card;
    }

    // ================= WHITE PANEL =================

    private JPanel whitePanel() {

        JPanel panel = new JPanel();

        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(
                new Color(230, 235, 243)
        ));

        return panel;
    }

    // ================= SECTION TITLE =================

    private JLabel sectionTitle(String text) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("Arial", Font.BOLD, 17));
        label.setForeground(TEXT);

        return label;
    }

    // ================= ACTION BUTTON =================

    private void styleActionButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);

        button.setPreferredSize(new Dimension(150, 42));

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // ================= GRADIENT BANNER =================

    class GradientPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            GradientPaint gradient = new GradientPaint(
                    0, 0,
                    new Color(35, 85, 190),
                    getWidth(), getHeight(),
                    new Color(75, 145, 250)
            );

            g2.setPaint(gradient);

            g2.fillRoundRect(
                    0, 0,
                    getWidth(), getHeight(),
                    20, 20
            );

            g2.dispose();
        }
    }

    // ================= MARKET CHART =================

    class MarketChart extends JPanel {

        private final int[] values = {
                80, 95, 75, 110, 100, 125,
                115, 145, 130, 165, 155, 180
        };

        public MarketChart() {
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int width = getWidth();
            int height = getHeight();

            // GRID LINES

            g2.setColor(new Color(235, 239, 245));

            for (int i = 1; i <= 4; i++) {

                int y = i * height / 5;

                g2.drawLine(0, y, width, y);
            }

            // TREND LINE

            g2.setColor(BLUE);

            g2.setStroke(new BasicStroke(
                    3,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
            ));

            int max = 200;
            int min = 50;

            for (int i = 0; i < values.length - 1; i++) {

                int x1 = i * width / (values.length - 1);
                int x2 = (i + 1) * width / (values.length - 1);

                int y1 = height -
                        ((values[i] - min) * height / (max - min));

                int y2 = height -
                        ((values[i + 1] - min) * height / (max - min));

                g2.drawLine(x1, y1, x2, y2);
            }

            // LAST POINT

            int lastX = width;
            int lastY = height -
                    ((values[values.length - 1] - min) * height / (max - min));

            g2.setColor(GREEN);
            g2.fillOval(lastX - 5, lastY - 5, 10, 10);

            g2.dispose();
        }
    }
}
