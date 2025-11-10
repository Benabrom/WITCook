import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class FinalLoginMain implements ActionListener {
    JFrame frame = new JFrame("Login");
    JButton loginButton = new JButton("LOGIN");
    JButton resetButton = new JButton("RESET");
    JTextField userIDField = new JTextField();
    JPasswordField userPasswordField = new JPasswordField();
    JLabel userIDLabel = new JLabel("User ID:");
    JLabel userPasswordLabel = new JLabel("Password:");
    JLabel titleLabel1 = new JLabel("Welcome to", SwingConstants.CENTER); // First row
    JLabel titleLabel2 = new JLabel("WITCook!", SwingConstants.CENTER); // Second row
    JLabel messageLabel = new JLabel("", SwingConstants.CENTER);
    HashMap<String, String> loginInfo = new HashMap<>();

    FinalLoginMain(HashMap<String, String> loginInfoOriginal) {
        loginInfo = loginInfoOriginal;

        // Frame settings
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(35, 31, 32)); // Dark background
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        // Title Labels
        titleLabel1.setBounds(50, 30, 300, 40);  // First line: Welcome to
        titleLabel1.setFont(new Font("Brush Script MT", Font.BOLD, 28)); // Jazzy handwritten-style font
        titleLabel1.setForeground(new Color(255, 203, 5)); // Wentworth gold

        titleLabel2.setBounds(50, 70, 300, 40);  // Second line: WITCook
        titleLabel2.setFont(new Font("Impact", Font.BOLD, 38)); // Bold Impact font for "WITCook"
        titleLabel2.setForeground(new Color(255, 203, 5)); // Wentworth gold

        // Labels
        userIDLabel.setBounds(50, 120, 100, 25);
        userIDLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        userIDLabel.setForeground(Color.WHITE); // White text

        userPasswordLabel.setBounds(50, 180, 100, 25);
        userPasswordLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        userPasswordLabel.setForeground(Color.WHITE); // White text

        // Input fields
        userIDField.setBounds(50, 150, 280, 30);
        userIDField.setFont(new Font("SansSerif", Font.PLAIN, 14));

        userPasswordField.setBounds(50, 210, 280, 30);
        userPasswordField.setFont(new Font("SansSerif", Font.PLAIN, 14));

        // Message Label (For login feedback)
        messageLabel.setBounds(50, 260, 280, 30);
        messageLabel.setFont(new Font("SansSerif", Font.ITALIC, 14));
        messageLabel.setForeground(Color.RED);

        // Buttons
        loginButton.setBounds(50, 320, 280, 40);
        styleButton(loginButton, new Color(255, 203, 5)); // Wentworth gold

        resetButton.setBounds(50, 380, 280, 40);
        styleButton(resetButton, new Color(200, 50, 50)); // Red button

        loginButton.addActionListener(this);
        resetButton.addActionListener(this);

        // Add components
        frame.add(titleLabel1);
        frame.add(titleLabel2);
        frame.add(userIDLabel);
        frame.add(userPasswordLabel);
        frame.add(messageLabel);
        frame.add(userIDField);
        frame.add(userPasswordField);
        frame.add(loginButton);
        frame.add(resetButton);
        frame.setVisible(true);
    }

    // Button Styling Method
    private void styleButton(JButton button, Color bgColor) {
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == resetButton) {
            userIDField.setText("");
            userPasswordField.setText("");
            messageLabel.setText("");
        }

        if (e.getSource() == loginButton) {
            String userID = userIDField.getText();
            String password = String.valueOf(userPasswordField.getPassword());

            if (loginInfo.containsKey(userID)) {
                if (loginInfo.get(userID).equals(password)) {
                    frame.dispose();
                    new FinalWelcomeMain(userID, password);
                } else {
                    messageLabel.setForeground(Color.RED);
                    messageLabel.setText("Wrong password!");
                }
            } else {
                messageLabel.setForeground(Color.RED);
                messageLabel.setText("Username not found!");
            }
        }
    }
}
