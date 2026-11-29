
package ui;

import java.awt.*;
import javax.swing.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Stock Trading Dashboard");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Welcome heading
        JLabel heading = new JLabel(
            "Welcome to Stock Trading Platform",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 26));

        // Wallet balance
        JLabel balance = new JLabel(
            "Virtual Wallet Balance: Rs. 1,00,000",
            SwingConstants.CENTER
        );

        balance.setFont(new Font("Arial", Font.BOLD, 20));

        // Main panel
        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 20));

        panel.add(heading);
        panel.add(balance);

        add(panel);

        setVisible(true);
    }
}
