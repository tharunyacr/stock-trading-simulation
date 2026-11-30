package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Stock Trading Simulator");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Background
        BackgroundPanel background = new BackgroundPanel();
        background.setLayout(new GridBagLayout());

        // Login card
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(40, 45, 40, 45));
        card.setPreferredSize(new Dimension(380, 470));

        // Application title
        JLabel title = new JLabel("STOCK MARKET");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(new Color(25, 55, 100));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("TRADING SIMULATOR");
        subtitle.setFont(new Font("Arial", Font.BOLD, 15));
        subtitle.setForeground(new Color(90, 110, 140));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcome = new JLabel("Welcome Back!");
        welcome.setFont(new Font("Arial", Font.BOLD, 22));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel("Login to access your trading dashboard");
        description.setFont(new Font("Arial", Font.PLAIN, 12));
        description.setForeground(Color.GRAY);
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Username
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField usernameField = new JTextField();
        usernameField.setMaximumSize(new Dimension(290, 40));
        usernameField.setFont(new Font("Arial", Font.PLAIN, 15));

        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Arial", Font.BOLD, 14));
        passLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(290, 40));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 15));

        // Login button
        JButton loginButton = new JButton("LOGIN");
        loginButton.setMaximumSize(new Dimension(290, 45));
        loginButton.setBackground(new Color(25, 75, 150));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 15));
        loginButton.setFocusPainted(false);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Register button
        JButton registerButton = new JButton("Create New Account");
        registerButton.setMaximumSize(new Dimension(290, 38));
        registerButton.setFont(new Font("Arial", Font.BOLD, 13));
        registerButton.setForeground(new Color(25, 75, 150));
        registerButton.setFocusPainted(false);
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add components
        card.add(title);
        card.add(Box.createVerticalStrut(5));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(30));

        card.add(welcome);
        card.add(Box.createVerticalStrut(8));
        card.add(description);
        card.add(Box.createVerticalStrut(30));

        card.add(userLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(usernameField);
        card.add(Box.createVerticalStrut(20));

        card.add(passLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(28));

        card.add(loginButton);
        card.add(Box.createVerticalStrut(12));
        card.add(registerButton);

        // Login action
        loginButton.addActionListener(e -> {

            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (username.trim().isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password."
                );

            } else {

                new DashboardFrame();
                dispose();
            }
        });

        // Registration action
        registerButton.addActionListener(e -> {
            new RegistrationFrame();
        });

        background.add(card);

        setContentPane(background);
        setVisible(true);
    }

    // Custom background with stock-market graphics
    class BackgroundPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            int width = getWidth();
            int height = getHeight();

            // Dark blue gradient
            GradientPaint gradient = new GradientPaint(
                0, 0, new Color(5, 15, 40),
                width, height, new Color(20, 75, 145)
            );

            g2.setPaint(gradient);
            g2.fillRect(0, 0, width, height);

            // Decorative stock-market chart
            g2.setColor(new Color(255, 255, 255, 35));
            g2.setStroke(new BasicStroke(2));

            int[] x = {0, 100, 180, 260, 340, 430, 520, 620, 720, 850, 950};
            int[] y = {430, 390, 420, 330, 360, 250, 290, 180, 220, 100, 130};

            for (int i = 0; i < x.length - 1; i++) {
                g2.drawLine(x[i], y[i], x[i + 1], y[i + 1]);
            }

            // Decorative circles
            g2.setColor(new Color(255, 255, 255, 15));
            g2.fillOval(-100, 50, 300, 300);
            g2.fillOval(750, 400, 300, 300);

            g2.dispose();
        }
    }
}