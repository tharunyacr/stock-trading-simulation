package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        // Window settings
        setTitle("Stock Trading Simulation");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Heading
        JLabel heading = new JLabel(
            "Stock Trading Simulation",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(Color.BLUE);

        // Username
        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField(15);

        // Password
        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField(15);

        // Buttons
        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        // Form panel
        JPanel formPanel = new JPanel(
            new GridLayout(3, 2, 10, 15)
        );

        formPanel.setBorder(
            new EmptyBorder(20, 20, 20, 20)
        );

        formPanel.add(usernameLabel);
        formPanel.add(usernameField);

        formPanel.add(passwordLabel);
        formPanel.add(passwordField);

        formPanel.add(loginButton);
        formPanel.add(registerButton);

        // Center the form
        JPanel centerPanel = new JPanel(
            new GridBagLayout()
        );

        centerPanel.add(formPanel);

        formPanel.setPreferredSize(
            new Dimension(350, 160)
        );

        // Login button action
        loginButton.addActionListener(e -> {

            String username = usernameField.getText();

            String password = new String(
                passwordField.getPassword()
            );

            if (username.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password"
                );

            } else {
                new DashboardFrame();
                dispose();
            }
        });

        // Register button action
        registerButton.addActionListener(e -> {

            new RegistrationFrame();

        });

        // Add components
        add(heading, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}