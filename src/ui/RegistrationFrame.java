
package ui;

import java.awt.*;
import javax.swing.*;

public class RegistrationFrame extends JFrame {

    public RegistrationFrame() {

        setTitle("Create Account");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Heading
        JLabel heading = new JLabel(
            "Create Your Account",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        // Input fields
        JLabel nameLabel = new JLabel("Full Name:");
        JTextField nameField = new JTextField(15);

        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField(15);

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField(15);

        // Register button
        JButton registerButton = new JButton("Register");

        // Form panel
        JPanel formPanel = new JPanel(
            new GridLayout(4, 2, 10, 15)
        );

        formPanel.add(nameLabel);
        formPanel.add(nameField);

        formPanel.add(usernameLabel);
        formPanel.add(usernameField);

        formPanel.add(passwordLabel);
        formPanel.add(passwordField);

        formPanel.add(new JLabel(""));
        formPanel.add(registerButton);

        // Button action
        registerButton.addActionListener(e -> {

            String name = nameField.getText();
            String username = usernameField.getText();
            String password = new String(
                passwordField.getPassword()
            );

            if (name.isEmpty() || username.isEmpty()
                    || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields"
                );

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Registration button is working!"
                );
            }
        });

        // Add components
        add(heading, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
