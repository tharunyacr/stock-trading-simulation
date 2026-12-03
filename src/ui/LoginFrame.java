
package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import database.UserDAO;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    // Dashboard-matching colours
    private final Color NAVY = new Color(15, 25, 45);
    private final Color BLUE = new Color(45, 110, 245);
    private final Color TEXT = new Color(35, 45, 65);
    private final Color BG = new Color(242, 246, 252);

    public LoginFrame() {

        setTitle("STOCKX - Trading Simulator");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // LEFT BRANDING SECTION
        GradientPanel leftPanel = new GradientPanel();
        leftPanel.setLayout(new BorderLayout());
        leftPanel.setBorder(new EmptyBorder(38, 45, 30, 45));

        JLabel logo = new JLabel("STOCKX");
        logo.setFont(new Font("Arial", Font.BOLD, 32));
        logo.setForeground(Color.WHITE);

        JLabel logoTag = new JLabel("  SMART VIRTUAL TRADING");
        logoTag.setFont(new Font("Arial", Font.PLAIN, 10));
        logoTag.setForeground(new Color(190, 210, 245));

        JPanel logoPanel = new JPanel();
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        logoPanel.setOpaque(false);
        logoPanel.add(logo);
        logoPanel.add(Box.createVerticalStrut(4));
        logoPanel.add(logoTag);

        // MAIN BRANDING TEXT
        JPanel brandingText = new JPanel();
        brandingText.setLayout(new BoxLayout(brandingText, BoxLayout.Y_AXIS));
        brandingText.setOpaque(false);

        JLabel badge = new JLabel("  ●  YOUR VIRTUAL MARKETPLACE  ");
        badge.setFont(new Font("Arial", Font.BOLD, 10));
        badge.setForeground(new Color(220, 235, 255));
        badge.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(100, 155, 245)),
                new EmptyBorder(8, 8, 8, 8)
        ));

        JLabel heading = new JLabel(
                "<html>TRADE SMART.<br>GROW CONFIDENTLY.</html>"
        );
        heading.setFont(new Font("Arial", Font.BOLD, 35));
        heading.setForeground(Color.WHITE);

        JLabel description = new JLabel(
                "<html>Discover the world of stock trading.<br>" +
                "Practice your strategies and manage your<br>" +
                "virtual investments with STOCKX.</html>"
        );
        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setForeground(new Color(205, 220, 245));

        brandingText.add(badge);
        brandingText.add(Box.createVerticalStrut(28));
        brandingText.add(heading);
        brandingText.add(Box.createVerticalStrut(18));
        brandingText.add(description);

        // CHART SECTION
        ChartPanel chart = new ChartPanel();
        chart.setPreferredSize(new Dimension(450, 190));

        // BOTTOM INFORMATION
        JLabel footer = new JLabel(
                "SIMULATE. LEARN. INVEST WITH CONFIDENCE."
        );
        footer.setFont(new Font("Arial", Font.BOLD, 10));
        footer.setForeground(new Color(175, 200, 235));

        JPanel centerBrand = new JPanel(new BorderLayout(0, 15));
        centerBrand.setOpaque(false);
        centerBrand.add(brandingText, BorderLayout.NORTH);
        centerBrand.add(chart, BorderLayout.CENTER);

        leftPanel.add(logoPanel, BorderLayout.NORTH);
        leftPanel.add(centerBrand, BorderLayout.CENTER);
        leftPanel.add(footer, BorderLayout.SOUTH);

        // RIGHT LOGIN SECTION
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(BG);

        RoundedPanel loginCard = new RoundedPanel();
        loginCard.setLayout(new BoxLayout(loginCard, BoxLayout.Y_AXIS));
        loginCard.setBackground(Color.WHITE);
        loginCard.setBorder(new EmptyBorder(42, 38, 38, 38));
        loginCard.setPreferredSize(new Dimension(420, 500));

        // LOGIN HEADING
        JLabel welcome = new JLabel("Welcome Back!");
        welcome.setFont(new Font("Arial", Font.BOLD, 29));
        welcome.setForeground(TEXT);
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Enter your details to access your account."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(new Color(125, 137, 155));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // USERNAME
        JLabel usernameLabel = createLabel("USERNAME");

        usernameField = new JTextField();
        styleField(usernameField);

        // PASSWORD
        JLabel passwordLabel = createLabel("PASSWORD");

        passwordField = new JPasswordField();
        styleField(passwordField);

        // LOGIN BUTTON
        JButton loginButton = new JButton("LOGIN TO ACCOUNT");
        styleButton(loginButton);

        // REGISTER BUTTON
        JButton registerButton = new JButton("Create New Account");
        registerButton.setFont(new Font("Arial", Font.BOLD, 13));
        registerButton.setForeground(BLUE);
        registerButton.setContentAreaFilled(false);
        registerButton.setBorderPainted(false);
        registerButton.setFocusPainted(false);
        registerButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // DIVIDER
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(230, 235, 243));
        separator.setMaximumSize(new Dimension(340, 1));

        JLabel accountText = new JLabel("New to STOCKX?");
        accountText.setFont(new Font("Arial", Font.PLAIN, 12));
        accountText.setForeground(Color.GRAY);
        accountText.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel note = new JLabel("VIRTUAL TRADING | DEMO ACCESS");
        note.setFont(new Font("Arial", Font.BOLD, 10));
        note.setForeground(new Color(145, 155, 175));
        note.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ADD COMPONENTS TO CARD
        loginCard.add(welcome);
        loginCard.add(Box.createVerticalStrut(9));
        loginCard.add(subtitle);

        loginCard.add(Box.createVerticalStrut(35));

        loginCard.add(usernameLabel);
        loginCard.add(Box.createVerticalStrut(9));
        loginCard.add(usernameField);

        loginCard.add(Box.createVerticalStrut(23));

        loginCard.add(passwordLabel);
        loginCard.add(Box.createVerticalStrut(9));
        loginCard.add(passwordField);

        loginCard.add(Box.createVerticalStrut(30));
        loginCard.add(loginButton);

        loginCard.add(Box.createVerticalStrut(25));
        loginCard.add(separator);

        loginCard.add(Box.createVerticalStrut(20));
        loginCard.add(accountText);
        loginCard.add(Box.createVerticalStrut(5));
        loginCard.add(registerButton);

        loginCard.add(Box.createVerticalStrut(22));
        loginCard.add(note);

        rightPanel.add(loginCard);

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);

        // LOGIN VALIDATION
       
        // LOGIN VALIDATION
        loginButton.addActionListener(e -> {

            String username = usernameField.getText().trim();

            String password = new String(
                    passwordField.getPassword()
            );

            if (username.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter username and password.",
                        "Missing Information",
                        JOptionPane.WARNING_MESSAGE
                );

            } else {

                int userId = UserDAO.loginUser(username, password);

                if (userId != -1) {

                    // Save the logged-in user's database ID
                    UserStore.userId = userId;
                    UserStore.username = username;

                    JOptionPane.showMessageDialog(
                            this,
                            "Login successful!",
                            "STOCKX",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    new DashboardFrame();
                    dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid username or password.",
                            "Login Failed",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        // REGISTRATION NAVIGATION
        registerButton.addActionListener(e -> {
            new RegistrationFrame();
            dispose();
        });

        setVisible(true);
    }

    // LABEL DESIGN
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(new Color(75, 90, 115));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // INPUT FIELD DESIGN
    private void styleField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setForeground(TEXT);
        field.setBackground(new Color(247, 249, 253));

        field.setPreferredSize(new Dimension(340, 46));
        field.setMaximumSize(new Dimension(340, 46));

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(215, 225, 240)
                ),
                new EmptyBorder(10, 13, 10, 13)
        ));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // LOGIN BUTTON DESIGN
    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(BLUE);

        button.setPreferredSize(new Dimension(340, 48));
        button.setMaximumSize(new Dimension(340, 48));

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
    }

    // ROUNDED LOGIN CARD
    class RoundedPanel extends JPanel {

        RoundedPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(new Color(220, 228, 242));
            g2.fillRoundRect(
                    3, 4, getWidth() - 6, getHeight() - 6, 25, 25
            );

            g2.setColor(getBackground());
            g2.fillRoundRect(
                    0, 0, getWidth() - 6, getHeight() - 8, 25, 25
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // GRADIENT BRANDING BACKGROUND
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
                    NAVY,
                    getWidth(), getHeight(),
                    new Color(35, 75, 145)
            );

            g2.setPaint(gradient);
            g2.fillRect(0, 0, getWidth(), getHeight());

            // Decorative circles
            g2.setColor(new Color(255, 255, 255, 12));
            g2.fillOval(getWidth() - 150, 40, 220, 220);
            g2.fillOval(-100, getHeight() - 180, 240, 240);

            g2.dispose();
        }
    }

    // DECORATIVE STOCK CHART
    class ChartPanel extends JPanel {

        ChartPanel() {
            setOpaque(false);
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

            // Chart background
            g2.setColor(new Color(255, 255, 255, 15));
            g2.fillRoundRect(
                    0, 10, width, height - 20, 18, 18
            );

            // Grid lines
            g2.setColor(new Color(255, 255, 255, 25));

            for (int i = 1; i <= 3; i++) {
                int y = i * height / 4;
                g2.drawLine(15, y, width - 15, y);
            }

            int[] values = {
                    145, 125, 155, 100, 120,
                    75, 95, 55, 70, 30
            };

            int[] x = new int[values.length];
            int[] y = new int[values.length];

            for (int i = 0; i < values.length; i++) {
                x[i] = 15 + i * (width - 30) / (values.length - 1);
                y[i] = values[i];
            }

            // Chart line
            g2.setColor(new Color(110, 175, 255));
            g2.setStroke(new BasicStroke(
                    3,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
            ));

            for (int i = 0; i < x.length - 1; i++) {
                g2.drawLine(x[i], y[i], x[i + 1], y[i + 1]);
            }

            // Chart points
            for (int i = 0; i < x.length; i++) {
                g2.setColor(Color.WHITE);
                g2.fillOval(x[i] - 4, y[i] - 4, 8, 8);
            }

            // Chart caption
            g2.setFont(new Font("Arial", Font.BOLD, 11));
            g2.setColor(new Color(200, 220, 250));
            g2.drawString(
                    "SAMPLE MARKET TREND",
                    15,
                    height - 5
            );

            g2.dispose();
        }
    }
}
