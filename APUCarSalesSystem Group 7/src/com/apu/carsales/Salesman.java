package com.apu.carsales;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.util.List;

public class Salesman extends User {
    public Salesman(String username, String email, String password) {
        super(username, email, password, "salesman", "approved");
    }
    
    public void showMenu(String loggedInUsername) {
        JFrame salesmanFrame = new JFrame("Salesman Portal - " + loggedInUsername);
        salesmanFrame.setSize(600, 400);
        salesmanFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        salesmanFrame.setLayout(new GridLayout(0, 1, 10, 10));

        JButton editProfileBtn = new JButton("Edit Your Profile");
        JButton sellCarBtn = new JButton("Sell a Car");
        JButton viewAssignedBtn = new JButton("View Assigned Cars");
        JButton viewAllCarsBtn = new JButton("View All Cars");
        JButton viewSalesBtn = new JButton("View Personal Sales Record");
        JButton logoutBtn = new JButton("Logout");

        // Add action listeners
        editProfileBtn.addActionListener(e -> updateProfileGUI(loggedInUsername, salesmanFrame));
        sellCarBtn.addActionListener(e -> sellCarGUI(loggedInUsername));
        viewAssignedBtn.addActionListener(e -> viewAssignedCarsGUI(loggedInUsername));
        viewAllCarsBtn.addActionListener(e -> Staff.viewCars());
        viewSalesBtn.addActionListener(e -> viewSalesGUI(loggedInUsername));
        logoutBtn.addActionListener(e -> {
            salesmanFrame.dispose();
            Main.main(new String[0]);
        });

        // Add buttons to frame
        salesmanFrame.add(editProfileBtn);
        salesmanFrame.add(sellCarBtn);
        salesmanFrame.add(viewAssignedBtn);
        salesmanFrame.add(viewAllCarsBtn);
        salesmanFrame.add(viewSalesBtn);
        salesmanFrame.add(logoutBtn);

        salesmanFrame.setLocationRelativeTo(null);
        salesmanFrame.setVisible(true);
    }

    private void updateProfileGUI(String loggedInUsername, JFrame parentFrame) {
    JFrame profileFrame = new JFrame("Update Profile");
    profileFrame.setSize(400, 300);
    profileFrame.setLayout(new BorderLayout(10, 10));

    JPanel panel = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.insets = new Insets(5, 5, 5, 5);

    JLabel currentPasswordLabel = new JLabel("Enter Current Password:");
    JPasswordField currentPasswordField = new JPasswordField();

    JLabel currentEmailLabel = new JLabel("Enter Current Email:");
    JTextField currentEmailField = new JTextField();

    JLabel userLabel = new JLabel("New Username:");
    JTextField userField = new JTextField(loggedInUsername);

    JLabel emailLabel = new JLabel("New Email:");
    JTextField emailField = new JTextField();

    JLabel passLabel = new JLabel("New Password:");
    JPasswordField passField = new JPasswordField();

    JButton updateBtn = new JButton("Update");
    JButton cancelBtn = new JButton("Cancel");

    gbc.gridx = 0; gbc.gridy = 0; panel.add(currentPasswordLabel, gbc);
    gbc.gridx = 1; gbc.gridwidth = 2; panel.add(currentPasswordField, gbc);

    gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1; panel.add(currentEmailLabel, gbc);
    gbc.gridx = 1; gbc.gridwidth = 2; panel.add(currentEmailField, gbc);

    gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1; panel.add(userLabel, gbc);
    gbc.gridx = 1; gbc.gridwidth = 2; panel.add(userField, gbc);

    gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1; panel.add(emailLabel, gbc);
    gbc.gridx = 1; gbc.gridwidth = 2; panel.add(emailField, gbc);

    gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 1; panel.add(passLabel, gbc);
    gbc.gridx = 1; gbc.gridwidth = 2; panel.add(passField, gbc);

    gbc.gridx = 1; gbc.gridy = 5; panel.add(updateBtn, gbc);
    gbc.gridx = 2; panel.add(cancelBtn, gbc);

    updateBtn.addActionListener(e -> {
        String currentPassword = new String(currentPasswordField.getPassword()).trim();
        String currentEmail = currentEmailField.getText().trim();
        String newUsername = userField.getText().trim();
        String newEmail = emailField.getText().trim();
        String newPassword = new String(passField.getPassword()).trim();

        if (!isCorrectPassword(loggedInUsername, currentPassword)) {
            JOptionPane.showMessageDialog(profileFrame, "Incorrect current password!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!isCorrectEmail(loggedInUsername, currentEmail)) {
            JOptionPane.showMessageDialog(profileFrame, "Incorrect current email!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (newUsername.isEmpty() || newEmail.isEmpty() || newPassword.isEmpty()) {
            JOptionPane.showMessageDialog(profileFrame, "Fields cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String currentRole = getUserRole(loggedInUsername);

        // Only update the fields that have changed
        if (!newUsername.equals(loggedInUsername)) {
            FileHandler.updateUser(loggedInUsername, "username", newUsername);
        }
        if (!newEmail.equals(currentEmail)) {
            FileHandler.updateUser(newUsername, "email", newEmail);
        }
        if (!newPassword.equals(currentPassword)) {
            FileHandler.updateUser(newUsername, "password", newPassword);
        }

        // Role should not change unless explicitly intended
        FileHandler.updateUser(newUsername, "role", currentRole);

        JOptionPane.showMessageDialog(profileFrame, "Profile updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        profileFrame.dispose();
        parentFrame.dispose();

        String email = "";
        List<String> users = FileHandler.readFromFile("users.txt");
        for (String line : users) {
            String[] parts = line.split(",");
            if (parts.length >= 2 && parts[0].equals(newUsername)) {
                email = parts[1];
                break;
            }
        }

        new Salesman(newUsername, email, newPassword).showMenu(newUsername);
    });

    cancelBtn.addActionListener(e -> profileFrame.dispose());
    profileFrame.add(panel, BorderLayout.CENTER);
    profileFrame.setLocationRelativeTo(parentFrame);
    profileFrame.setVisible(true);
}


    private boolean isCorrectPassword(String username, String enteredPassword) {
        List<String> users = FileHandler.readFromFile("users.txt");
        for (String line : users) {
            String[] parts = line.split(",");
            if (parts.length >= 3 && parts[0].equals(username) && parts[2].equals(enteredPassword)) {
                return true;
            }
        }
        return false;
    }

    private boolean isCorrectEmail(String username, String enteredEmail) {
        List<String> users = FileHandler.readFromFile("users.txt");
        for (String line : users) {
            String[] parts = line.split(",");
            if (parts.length >= 2 && parts[0].equals(username) && parts[1].equals(enteredEmail)) {
                return true;
            }
        }
        return false;
    }

    private String getUserRole(String username) {
        List<String> users = FileHandler.readFromFile("users.txt");
        for (String line : users) {
            String[] parts = line.split(",");
            if (parts.length >= 4 && parts[0].equals(username)) {
                return parts[3];
            }
        }
        return "salesman";
    }


private void sellCarGUI(String salesmanUsername) {
    // Create frame with better title
    JFrame sellFrame = new JFrame("Car Sales Transaction - " + salesmanUsername);
    sellFrame.setSize(600, 400);
    sellFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    
    // Main panel with border layout
    JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
    mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    
    // Form panel with grid layout for input fields
    JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 15));
    formPanel.setBorder(BorderFactory.createTitledBorder("Car Sale Details"));
    
    // Form components
    JLabel carIdLabel = new JLabel("Car ID:");
    carIdLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
    JTextField carIdField = new JTextField();
    
    JLabel customerLabel = new JLabel("Customer Name:");
    customerLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
    JTextField customerField = new JTextField();
    
    JLabel statusLabel = new JLabel("Availability Status:");
    statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
    JComboBox<String> statusCombo = new JComboBox<>(new String[]{"not available", "available"});
    statusCombo.setSelectedIndex(1);
    
    JLabel paymentLabel = new JLabel("Payment Status:");
    paymentLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
    JComboBox<String> paymentCombo = new JComboBox<>(new String[]{"yes", "no"});
    statusCombo.setSelectedIndex(0);
    
    JLabel commentLabel = new JLabel("Sales Notes:");
    commentLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
    JTextArea commentArea = new JTextArea(3, 20);
    JScrollPane commentScroll = new JScrollPane(commentArea);
    
    // Add components to form panel
    formPanel.add(carIdLabel);
    formPanel.add(carIdField);
    formPanel.add(customerLabel);
    formPanel.add(customerField);
    formPanel.add(statusLabel);
    formPanel.add(statusCombo);
    formPanel.add(paymentLabel);
    formPanel.add(paymentCombo);
    formPanel.add(commentLabel);
    formPanel.add(commentScroll);
    
    // Button panel
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
    JButton submitBtn = new JButton("Complete Sale");
    submitBtn.setBackground(new Color(50, 120, 60)); // Green color
    submitBtn.setForeground(Color.WHITE);
    submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
    
    JButton cancelBtn = new JButton("Cancel");
    cancelBtn.setBackground(new Color(150, 40, 40)); // Red color
    cancelBtn.setForeground(Color.WHITE);
    cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
    
    // Button actions
    submitBtn.addActionListener(e -> {
        String carId = carIdField.getText().trim();
        String customerName = customerField.getText().trim();
        String status = (String) statusCombo.getSelectedItem();
        String payment = (String) paymentCombo.getSelectedItem();
        String comment = commentArea.getText().trim();

        if (carId.isEmpty() || customerName.isEmpty()) {
            JOptionPane.showMessageDialog(sellFrame, 
                "Please fill in all required fields (Car ID and Customer Name)", 
                "Missing Information", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(sellFrame,
            "Confirm sale of car " + carId + " to " + customerName + "?",
            "Confirm Sale",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            updateCarSale(carId, customerName, payment, status, comment, salesmanUsername);
            sellFrame.dispose();
            JOptionPane.showMessageDialog(null, 
                "Sale recorded successfully!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    });

    cancelBtn.addActionListener(e -> sellFrame.dispose());
    
    buttonPanel.add(cancelBtn);
    buttonPanel.add(submitBtn);
    
    // Assemble main panel
    mainPanel.add(formPanel, BorderLayout.CENTER);
    mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    
    // Final frame setup
    sellFrame.add(mainPanel);
    sellFrame.setLocationRelativeTo(null);
    sellFrame.setVisible(true);
}

    private void updateCarSale(String carId, String customerName, String payment, String status, String comment, String salesman) {
        List<String> cars = FileHandler.readFromFile("cars.txt");
        boolean found = false;

        for (int i = 0; i < cars.size(); i++) {
            String[] carDetails = cars.get(i).split(",");

            if (carDetails[0].equals(carId)) {
                // Make sure carDetails array has at least 12 elements (index 11)
                if (carDetails.length < 12) {
                    String[] newDetails = new String[12];
                    System.arraycopy(carDetails, 0, newDetails, 0, carDetails.length);
                    // Fill missing fields with empty string
                    for (int j = carDetails.length; j < 12; j++) {
                        newDetails[j] = "";
                    }
                    carDetails = newDetails;
                }

                carDetails[7] = status;       // Availability
                carDetails[9] = customerName; // Customer Name
                carDetails[11] = comment;     // Sales Comment
                carDetails[8] = salesman;     // Sales PIC
                carDetails[5] = payment;      // Payment

                cars.set(i, String.join(",", carDetails));
                found = true;
                break;
            }
        }

        if (found) {
            FileHandler.overwriteToFile("cars.txt", String.join("\n", cars));
            JOptionPane.showMessageDialog(null, "Car sale updated successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Car ID not found.");
        }
    }

    private void viewAssignedCarsGUI(String salesmanUsername) {
        List<String> cars = FileHandler.readFromFile("cars.txt");
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Car ID");
        model.addColumn("Model");
        model.addColumn("Brand");
        model.addColumn("Year");
        model.addColumn("Price");
        model.addColumn("Customer");
        model.addColumn("Status");

        for (String car : cars) {
            String[] carDetails = car.split(",");
            if (carDetails.length >= 10 && carDetails[8].equals(salesmanUsername)) {
                model.addRow(new Object[]{
                    carDetails[0], carDetails[1], carDetails[2], carDetails[3],
                    carDetails[4], carDetails[9], carDetails[7]
                });
            }
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        
        JFrame frame = new JFrame("Your Assigned Cars");
        frame.add(scrollPane);
        frame.setSize(800, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void viewSalesGUI(String salesmanUsername) {
    List<Car> cars = FileHandler.readCarsFromFile("cars.txt");
    DefaultTableModel model = new DefaultTableModel();
    
    // Set up table columns
    model.addColumn("Car ID");
    model.addColumn("Model");
    model.addColumn("Price");
    model.addColumn("Customer");
    model.addColumn("Status");

    int totalSales = 0;
    double totalAmount = 0;

    for (Car car : cars) {
        if (car.getSalesPIC().equalsIgnoreCase(salesmanUsername)&&
        !car.getCustomername().isEmpty() &&
        car.getPaymentStatus().equalsIgnoreCase("yes")) {  // Added status check
            model.addRow(new Object[]{
                car.getId(),
                car.getModel(),
                String.format("RM %s", car.getPrice()),  // Formatted currency
                car.getCustomername(),
                car.getAvailability(),
                ""  // Placeholder for sale date if available
            });
            totalSales++;
            totalAmount += car.getPrice();
        }
    }

    // Create and configure table
    JTable table = new JTable(model);
    table.setAutoCreateRowSorter(true);  // Enable sorting
    table.setFillsViewportHeight(true);
    
    // Custom renderer for price column
    table.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, 
                    isSelected, hasFocus, row, column);
            ((JLabel)c).setHorizontalAlignment(SwingConstants.RIGHT);
            return c;
        }
    });

    JScrollPane scrollPane = new JScrollPane(table);
    
    // Create summary panel with better formatting
    JPanel summaryPanel = new JPanel(new GridLayout(2, 2, 10, 5));
    summaryPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    
    summaryPanel.add(new JLabel("Total Completed Sales:", SwingConstants.RIGHT));
    summaryPanel.add(new JLabel(String.valueOf(totalSales), SwingConstants.LEFT));
    
    summaryPanel.add(new JLabel("Total Revenue:", SwingConstants.RIGHT));
    summaryPanel.add(new JLabel(String.format("RM %,.2f", totalAmount), SwingConstants.LEFT));
    
    // Main panel with better spacing
    JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
    mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    mainPanel.add(scrollPane, BorderLayout.CENTER);
    mainPanel.add(summaryPanel, BorderLayout.SOUTH);
    
    // Frame setup
    JFrame frame = new JFrame("Sales Performance - " + salesmanUsername);
    frame.add(mainPanel);
    frame.setPreferredSize(new Dimension(900, 500));
    frame.pack();
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);

    // Show message if no sales found
    if (totalSales == 0) {
        JOptionPane.showMessageDialog(frame,
            "No completed sales found (paid status)",
            "Sales Record",
            JOptionPane.INFORMATION_MESSAGE);
    }
}
}    
