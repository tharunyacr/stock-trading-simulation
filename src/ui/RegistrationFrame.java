
package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import database.UserDAO;


public class RegistrationFrame extends JFrame {

    private JTextField nameField;
    private JTextField usernameField;
    private JPasswordField passwordField;

    private JButton registerButton;
    private JButton backButton;

    private final Color NAVY = new Color(15, 25, 45);
    private final Color BLUE = new Color(45, 110, 245);
    private final Color TEXT = new Color(35, 45, 65);
    private final Color BG = new Color(242, 246, 252);

    public RegistrationFrame() {

        setTitle("Create Account - STOCKX");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // LEFT BRANDING PANEL
        GradientPanel leftPanel = new GradientPanel();
        leftPanel.setLayout(new BorderLayout());
        leftPanel.setBorder(new EmptyBorder(45, 45, 35, 45));

        // LOGO
        JPanel logoPanel = new JPanel();
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        logoPanel.setOpaque(false);

        JLabel logo = new JLabel("STOCKX");
        logo.setFont(new Font("Arial", Font.BOLD, 34));
        logo.setForeground(Color.WHITE);

        JLabel logoTag = new JLabel("SMART VIRTUAL TRADING");
        logoTag.setFont(new Font("Arial", Font.PLAIN, 10));
        logoTag.setForeground(new Color(190, 210, 245));

        logoPanel.add(logo);
        logoPanel.add(Box.createVerticalStrut(5));
        logoPanel.add(logoTag);

        // BRANDING TEXT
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
                "<html>START YOUR<br>TRADING JOURNEY.</html>"
        );
        heading.setFont(new Font("Arial", Font.BOLD, 34));
        heading.setForeground(Color.WHITE);

        JLabel description = new JLabel(
                "<html>Create your account and explore<br>" +
                "the world of stock trading with<br>" +
                "virtual money and smart decisions.</html>"
        );
        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setForeground(new Color(205, 220, 245));

        brandingText.add(badge);
        brandingText.add(Box.createVerticalStrut(28));
        brandingText.add(heading);
        brandingText.add(Box.createVerticalStrut(20));
        brandingText.add(description);

        // DECORATIVE CHART
        ChartPanel chartPanel = new ChartPanel();
        chartPanel.setPreferredSize(new Dimension(450, 180));

        JPanel centerPanel = new JPanel(new BorderLayout(0, 25));
        centerPanel.setOpaque(false);
        centerPanel.add(brandingText, BorderLayout.NORTH);
        centerPanel.add(chartPanel, BorderLayout.CENTER);

        JLabel footer = new JLabel(
                "SIMULATE. LEARN. INVEST WITH CONFIDENCE."
        );
        footer.setFont(new Font("Arial", Font.BOLD, 10));
        footer.setForeground(new Color(175, 200, 235));

        leftPanel.add(logoPanel, BorderLayout.NORTH);
        leftPanel.add(centerPanel, BorderLayout.CENTER);
        leftPanel.add(footer, BorderLayout.SOUTH);

        // RIGHT PANEL
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(BG);

        // REGISTRATION CARD
        RoundedPanel formPanel = new RoundedPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(new EmptyBorder(38, 38, 35, 38));
        formPanel.setPreferredSize(new Dimension(420, 560));

        // TITLE
        JLabel title = new JLabel("Create Account");
        title.setFont(new Font("Arial", Font.BOLD, 29));
        title.setForeground(TEXT);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Join STOCKX and start your journey"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(new Color(125, 137, 155));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // NAME
        JLabel nameLabel = createLabel("FULL NAME");
        nameField = createTextField();

        // USERNAME
        JLabel usernameLabel = createLabel("USERNAME");
        usernameField = createTextField();

        // PASSWORD
        JLabel passwordLabel = createLabel("PASSWORD");

        passwordField = new JPasswordField();
        stylePasswordField(passwordField);

        // REGISTER BUTTON
        registerButton = new JButton("CREATE ACCOUNT");
        stylePrimaryButton(registerButton);

        // BACK BUTTON
        backButton = new JButton("Already have an account? Login");
        backButton.setFont(new Font("Arial", Font.BOLD, 12));
        backButton.setForeground(BLUE);
        backButton.setBackground(Color.WHITE);
        backButton.setContentAreaFilled(false);
        backButton.setBorderPainted(false);
        backButton.setFocusPainted(false);
        backButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // DIVIDER
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(230, 235, 243));
        separator.setMaximumSize(new Dimension(340, 1));

        JLabel note = new JLabel("VIRTUAL TRADING | DEMO ACCESS");
        note.setFont(new Font("Arial", Font.BOLD, 10));
        note.setForeground(new Color(145, 155, 175));
        note.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ADD COMPONENTS
        formPanel.add(title);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(subtitle);

        formPanel.add(Box.createVerticalStrut(28));

        formPanel.add(nameLabel);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(nameField);

        formPanel.add(Box.createVerticalStrut(17));

        formPanel.add(usernameLabel);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(usernameField);

        formPanel.add(Box.createVerticalStrut(17));

        formPanel.add(passwordLabel);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(passwordField);

        formPanel.add(Box.createVerticalStrut(25));
        formPanel.add(registerButton);

        formPanel.add(Box.createVerticalStrut(18));
        formPanel.add(separator);

        formPanel.add(Box.createVerticalStrut(15));
        formPanel.add(backButton);

        formPanel.add(Box.createVerticalStrut(17));
        formPanel.add(note);

        rightPanel.add(formPanel);

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);

        // REGISTRATION BUTTON ACTION
        
// REGISTRATION BUTTON ACTION
registerButton.addActionListener(e -> {

    String name = nameField.getText().trim();
    String username = usernameField.getText().trim();
    String password = new String(passwordField.getPassword());

    if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please fill in all fields.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
        );

    } else {

        boolean registered = UserDAO.registerUser(
                name, username, password
        );

        if (registered) {

            JOptionPane.showMessageDialog(
                    this,
                    "Account created successfully!\n"
                    + "Your virtual wallet has ₹10,000.\n"
                    + "Please login.",
                    "Registration Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            new LoginFrame();
            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Registration failed!\n"
                    + "This username may already exist.\n"
                    + "Please try another username.",
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
});

// BACK TO LOGIN
        backButton.addActionListener(e -> {
            new LoginFrame();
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

    // TEXT FIELD DESIGN
    private JTextField createTextField() {

        JTextField field = new JTextField();

        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setForeground(TEXT);
        field.setBackground(new Color(247, 249, 253));

        field.setPreferredSize(new Dimension(340, 44));
        field.setMaximumSize(new Dimension(340, 44));

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(215, 225, 240)),
                new EmptyBorder(10, 13, 10, 13)
        ));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        return field;
    }

    // PASSWORD FIELD DESIGN
    private void stylePasswordField(JPasswordField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setForeground(TEXT);
        field.setBackground(new Color(247, 249, 253));

        field.setPreferredSize(new Dimension(340, 44));
        field.setMaximumSize(new Dimension(340, 44));

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(215, 225, 240)),
                new EmptyBorder(10, 13, 10, 13)
        ));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // PRIMARY BUTTON DESIGN
    private void stylePrimaryButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(BLUE);

        button.setPreferredSize(new Dimension(340, 46));
        button.setMaximumSize(new Dimension(340, 46));

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
    }

    // ROUNDED CARD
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

    // GRADIENT BACKGROUND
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

            g2.setColor(new Color(255, 255, 255, 12));
            g2.fillOval(getWidth() - 150, 40, 220, 220);
            g2.fillOval(-100, getHeight() - 180, 240, 240);

            g2.dispose();
        }
    }

    // DECORATIVE STOCK CHART
    class ChartPanel extends JPanel {

        public ChartPanel() {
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

            int[] x = {
                    10, 55, 95, 135, 175, 220, 265, 310, 360
            };

            int[] y = {
                    110, 85, 100, 60, 75, 35, 55, 20, 5
            };

            g2.setColor(new Color(110, 175, 255));
            g2.setStroke(new BasicStroke(
                    3,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
            ));

            for (int i = 0; i < x.length - 1; i++) {
                g2.drawLine(
                        x[i], y[i],
                        x[i + 1], y[i + 1]
                );
            }

            for (int i = 0; i < x.length; i++) {
                g2.setColor(Color.WHITE);
                g2.fillOval(x[i] - 4, y[i] - 4, 8, 8);
            }

            g2.dispose();
        }
    }
}
