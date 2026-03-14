package com.apu.carsales;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> showMainGUI());
    }

    public static void showMainGUI() {
        JFrame frame = new JFrame("APU Car Sales System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new GridLayout(4, 1, 10, 10));
        frame.setResizable(false);
        
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register New Customer");
        JButton exitBtn = new JButton("Exit");

        frame.add(loginBtn);
        frame.add(registerBtn);
        frame.add(exitBtn);

        loginBtn.addActionListener(e -> {
            frame.dispose(); 
            showLoginForm();
        });

        registerBtn.addActionListener(e -> {
            frame.dispose();
            showRegisterForm();
        });

        exitBtn.addActionListener(e -> System.exit(0));

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void showLoginForm() {
        JFrame loginFrame = new JFrame("Login");
        loginFrame.setSize(300, 200);
        loginFrame.setLayout(new GridLayout(4, 2, 5, 5));

        JLabel userLbl = new JLabel("Username:");
        JTextField userFld = new JTextField();
        JLabel emailLbl = new JLabel("Email:");
        JTextField emailFld = new JTextField();
        JLabel passLbl = new JLabel("Password:");
        JPasswordField passFld = new JPasswordField();
        JButton backBtn = new JButton("Back");
        JButton loginBtn = new JButton("Login");

        loginFrame.add(userLbl);
        loginFrame.add(userFld);
        loginFrame.add(emailLbl);
        loginFrame.add(emailFld);
        loginFrame.add(passLbl);
        loginFrame.add(passFld);
        loginFrame.add(backBtn);
        loginFrame.add(loginBtn);

        // Back button action
        backBtn.addActionListener(f -> {
            loginFrame.dispose();
            showMainGUI();
        });

        // Login button action
        loginBtn.addActionListener(e -> {
            String username = userFld.getText();
            String email = emailFld.getText();
            String password = new String(passFld.getPassword());

            User user = User.login(username, email, password);
            if (user != null) {
                JOptionPane.showMessageDialog(loginFrame, "Login successful!");
                loginFrame.dispose();

                
                    user.showMenu(user.getUsername());

            } else {
                JOptionPane.showMessageDialog(loginFrame, "Invalid login or not approved.");
            }
        });

        loginFrame.setLocationRelativeTo(null);
        loginFrame.setVisible(true);
    }

    public static void showRegisterForm() {
        JFrame regFrame = new JFrame("Register Customer");
        regFrame.setSize(300, 250); // Increased size to accommodate email field
        regFrame.setLayout(new GridLayout(4, 2, 10, 10)); // Updated grid layout for additional field

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField(); // New field for email
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();
        JButton regBtn = new JButton("Register");
        JButton backBtn = new JButton("Back");

        regFrame.add(userLabel);
        regFrame.add(userField);
        regFrame.add(emailLabel);
        regFrame.add(emailField); // Add email field to form
        regFrame.add(passLabel);
        regFrame.add(passField);
        regFrame.add(backBtn);
        regFrame.add(regBtn);

        regBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText().trim();
                String email = emailField.getText().trim(); // Get email input
                String password = new String(passField.getPassword()).trim();

                if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(regFrame,
                            "Username, email, and password cannot be empty!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Check if username already exists
                List<String> users = FileHandler.readFromFile("users.txt");
                for (String user : users) {
                    String[] parts = user.split(",");
                    if (parts.length > 0 && parts[0].equalsIgnoreCase(username)) {
                        JOptionPane.showMessageDialog(regFrame,
                                "Username already exists. Please choose another.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }

                // This code will be executed in case of success
                FileHandler.writeToFile("users.txt", username + "," + email + "," + password + ",customer,not approved");
                JOptionPane.showMessageDialog(regFrame, "Registered! Wait for Admin approval.");
                regFrame.dispose();
                showMainGUI(); // Return to main menu
            }
        });

        backBtn.addActionListener(e -> {
            regFrame.dispose();
            showMainGUI();
        });

        regFrame.setLocationRelativeTo(null);
        regFrame.setVisible(true);
    }
}


