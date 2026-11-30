package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class RegistrationFrame extends JFrame {

    public RegistrationFrame() {

        setTitle("Create Account - Stock Trading Simulator");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Background
        JPanel background = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(5, 15, 40),
                    getWidth(), getHeight(), new Color(20, 75, 145)
                );

                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Decorative graph
                g2.setColor(new Color(255, 255, 255, 35));
                g2.setStroke(new BasicStroke(2));

                int[] x = {0, 100, 200, 300, 400, 500, 650, 800, 950};
                int[] y = {450, 400, 420, 330, 360, 250, 280, 150, 180};

                for (int i = 0; i < x.length - 1; i++) {
                    g2.drawLine(x[i], y[i], x[i + 1], y[i + 1]);
                }

                g2.dispose();
            }
        };

        // Registration card
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(35, 45, 35, 45));
        card.setPreferredSize(new Dimension(420, 530));

        JLabel title = new JLabel("CREATE ACCOUNT");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(new Color(25, 55, 100));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Join our Stock Trading Simulator");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Full name
        JLabel nameLabel = new JLabel("Full Name");
        JTextField nameField = new JTextField();

        // Username
        JLabel userLabel = new JLabel("Username");
        JTextField usernameField = new JTextField();

        // Password
        JLabel passLabel = new JLabel("Password");
        JPasswordField passwordField = new JPasswordField();

        // Style fields
        styleLabel(nameLabel);
        styleLabel(userLabel);
        styleLabel(passLabel);

        styleField(nameField);
        styleField(usernameField);
        styleField(passwordField);

        // Register button
        JButton registerButton = new JButton("CREATE ACCOUNT");
        registerButton.setMaximumSize(new Dimension(320, 45));
        registerButton.setBackground(new Color(25, 75, 150));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerButton.setFocusPainted(false);
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Back button
        JButton backButton = new JButton("Back to Login");
        backButton.setMaximumSize(new Dimension(320, 38));
        backButton.setFont(new Font("Arial", Font.PLAIN, 13));
        backButton.setForeground(new Color(25, 75, 150));
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add components
        card.add(title);
        card.add(Box.createVerticalStrut(8));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(30));

        card.add(nameLabel);
        card.add(Box.createVerticalStrut(7));
        card.add(nameField);
        card.add(Box.createVerticalStrut(18));

        card.add(userLabel);
        card.add(Box.createVerticalStrut(7));
        card.add(usernameField);
        card.add(Box.createVerticalStrut(18));

        card.add(passLabel);
        card.add(Box.createVerticalStrut(7));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(28));

        card.add(registerButton);
        card.add(Box.createVerticalStrut(12));
        card.add(backButton);

        // Registration action
        registerButton.addActionListener(e -> {

            String name = nameField.getText();
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (name.trim().isEmpty()
                    || username.trim().isEmpty()
                    || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields."
                );

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Registration button is working!"
                );
            }
        });

        backButton.addActionListener(e -> dispose());

        background.add(card);

        setContentPane(background);
        setVisible(true);
    }

    private void styleLabel(JLabel label) {
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleField(JTextField field) {
        field.setMaximumSize(new Dimension(320, 40));
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }
}