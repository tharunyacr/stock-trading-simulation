package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import model.Stock;
import model.StockStore;
import service.TradingSession;
import service.TradingService;
public class BuySellFrame extends JFrame {

    private final Color NAVY = new Color(15, 25, 45);
    private final Color BLUE = new Color(45, 110, 245);
    private final Color BG = new Color(242, 246, 252);
    private final Color TEXT = new Color(35, 45, 65);
    private final Color GREEN = new Color(16, 160, 115);
    private final Color RED = new Color(220, 70, 85);

    private JComboBox<String> stockBox;
    private JTextField quantityField;
    private JLabel priceLabel;
    private JLabel totalLabel;

    private JRadioButton buyButton;
    private JRadioButton sellButton;

    private double stockPrice = 750.00;

    // Default constructor

    public BuySellFrame() {
        this("BUY");
    }

    // Constructor with order type

    public BuySellFrame(String orderType) {

        setTitle("STOCKX - Buy / Sell Stocks");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(BG);

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("STOCKX");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        JButton backButton = new JButton("Back to Dashboard");
        backButton.setFont(new Font("Arial", Font.BOLD, 13));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(BLUE);
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        backButton.addActionListener(e -> {
            new DashboardFrame();
            dispose();
        });

        header.add(title, BorderLayout.WEST);
        header.add(backButton, BorderLayout.EAST);

        // ================= MAIN PANEL =================

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BG);
        mainPanel.setBorder(new EmptyBorder(30, 50, 30, 50));

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(35, 45, 35, 45));
        card.setPreferredSize(new Dimension(600, 560));

        // HEADING

        JLabel heading = new JLabel("Buy / Sell Stocks");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(NAVY);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Place your stock order");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // STOCK SELECTION

        JLabel stockText = createLabel("Select Stock");

        String[] stocks = new String[StockStore.stocks.length];

        for (int i = 0; i < StockStore.stocks.length; i++) {
            stocks[i] = StockStore.stocks[i].getStockName();
        }

        stockBox = new JComboBox<>(stocks);
        stockBox.setFont(new Font("Arial", Font.PLAIN, 15));
        stockBox.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 42)
        );

        // STOCK PRICE

        JLabel priceText = createLabel("Current Stock Price");

        priceLabel = new JLabel("Rs. 750.00");
        priceLabel.setFont(new Font("Arial", Font.BOLD, 20));
        priceLabel.setForeground(BLUE);
        priceLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // BUY / SELL OPTIONS

        JLabel orderText = createLabel("Order Type");

        buyButton = new JRadioButton("BUY", true);
        sellButton = new JRadioButton("SELL");

        buyButton.setFont(new Font("Arial", Font.BOLD, 14));
        sellButton.setFont(new Font("Arial", Font.BOLD, 14));

        buyButton.setForeground(GREEN);
        sellButton.setForeground(RED);

        buyButton.setBackground(Color.WHITE);
        sellButton.setBackground(Color.WHITE);

        ButtonGroup orderGroup = new ButtonGroup();
        orderGroup.add(buyButton);
        orderGroup.add(sellButton);

        if ("SELL".equalsIgnoreCase(orderType)) {
            sellButton.setSelected(true);
        } else {
            buyButton.setSelected(true);
        }

        JPanel orderPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 20, 5)
        );

        orderPanel.setBackground(Color.WHITE);
        orderPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        orderPanel.add(buyButton);
        orderPanel.add(sellButton);

        // QUANTITY

        JLabel quantityText = createLabel("Quantity");

        quantityField = new JTextField("1");
        quantityField.setFont(new Font("Arial", Font.PLAIN, 15));
        quantityField.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 42)
        );

        // TOTAL AMOUNT

        JLabel totalText = createLabel("Total Amount");

        totalLabel = new JLabel("Rs. 750.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 25));
        totalLabel.setForeground(GREEN);
        totalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // CONFIRM BUTTON

        JButton confirmButton = new JButton("Confirm Order");
        confirmButton.setFont(new Font("Arial", Font.BOLD, 16));
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setBackground(BLUE);
        confirmButton.setFocusPainted(false);
        confirmButton.setBorderPainted(false);
        confirmButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        confirmButton.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 48)
        );

        confirmButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        // ================= ADD COMPONENTS =================

        card.add(heading);
        card.add(Box.createVerticalStrut(8));
        card.add(subtitle);

        card.add(Box.createVerticalStrut(25));
        card.add(stockText);
        card.add(Box.createVerticalStrut(8));
        card.add(stockBox);

        card.add(Box.createVerticalStrut(18));
        card.add(priceText);
        card.add(Box.createVerticalStrut(8));
        card.add(priceLabel);

        card.add(Box.createVerticalStrut(18));
        card.add(orderText);
        card.add(orderPanel);

        card.add(Box.createVerticalStrut(15));
        card.add(quantityText);
        card.add(Box.createVerticalStrut(8));
        card.add(quantityField);

        card.add(Box.createVerticalStrut(22));
        card.add(totalText);
        card.add(Box.createVerticalStrut(8));
        card.add(totalLabel);

        card.add(Box.createVerticalStrut(30));
        card.add(confirmButton);

        mainPanel.add(card);

        background.add(header, BorderLayout.NORTH);
        background.add(mainPanel, BorderLayout.CENTER);

        add(background);

        // ================= EVENT LISTENERS =================

        stockBox.addActionListener(e -> {
            updateStockPrice();
            calculateTotal();
        });

        quantityField.getDocument().addDocumentListener(
                new DocumentListener() {

                    public void insertUpdate(DocumentEvent e) {
                        calculateTotal();
                    }

                    public void removeUpdate(DocumentEvent e) {
                        calculateTotal();
                    }

                    public void changedUpdate(DocumentEvent e) {
                        calculateTotal();
                    }
                }
        );

        buyButton.addActionListener(e -> calculateTotal());
        sellButton.addActionListener(e -> calculateTotal());

        confirmButton.addActionListener(e -> confirmOrder());

        // Load initial stock price

        updateStockPrice();
        calculateTotal();

        setVisible(true);
    }

    // ================= CREATE LABEL =================

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // ================= UPDATE STOCK PRICE =================

    private void updateStockPrice() {

        String selectedStock = (String) stockBox.getSelectedItem();

        for (Stock stock : StockStore.stocks) {

            if (stock.getStockName().equals(selectedStock)) {

                stockPrice = stock.getPrice();

                priceLabel.setText(
                        String.format("Rs. %.2f", stockPrice)
                );

                return;
            }
        }
    }

    // ================= CALCULATE TOTAL =================

    private void calculateTotal() {

        try {

            int quantity = Integer.parseInt(
                    quantityField.getText().trim()
            );

            if (quantity <= 0) {
                totalLabel.setText("Invalid quantity");
                return;
            }

            double total = stockPrice * quantity;

            totalLabel.setText(
                    String.format("Rs. %.2f", total)
            );

        } catch (NumberFormatException e) {

            totalLabel.setText("Enter valid quantity");
        }
    }

    // ================= CONFIRM ORDER =================

    private void confirmOrder() {
    try {
        int quantity = Integer.parseInt(quantityField.getText().trim());

        if (quantity <= 0) {
            JOptionPane.showMessageDialog(this,
                    "Quantity must be greater than zero!");
            return;
        }

        String orderType = buyButton.isSelected() ? "BUY" : "SELL";
        String stock = (String) stockBox.getSelectedItem();

        TradingService trading =
                TradingSession.getCurrent().getTradingService();

        boolean success;

        if (orderType.equals("BUY")) {
            success = trading.buyStock(stock, stockPrice, quantity);
        } else {
            success = trading.sellStock(stock, stockPrice, quantity);
        }

        if (success) {
            double balance =
                    TradingSession.getCurrent().getWallet().getBalance();

            JOptionPane.showMessageDialog(this,
                    orderType + " order successful!\n\n"
                    + "Stock: " + stock + "\n"
                    + "Quantity: " + quantity + "\n"
                    + "Price: Rs. " + stockPrice + "\n"
                    + "Total: Rs. " + (stockPrice * quantity) + "\n"
                    + "Remaining Wallet Balance: Rs. " + balance);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Order failed! Check your wallet balance "
                    + "or available shares.");
        }

       } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "Please enter a valid quantity!");
    }
    } // End of confirmOrder()

} // End of BuySellFrame class