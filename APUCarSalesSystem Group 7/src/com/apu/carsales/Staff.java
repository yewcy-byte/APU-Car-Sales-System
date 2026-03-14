package com.apu.carsales;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Scanner;


public class Staff extends User {
    public Staff(String username,String email, String password) {
        super(username, email, password, "staff", "approved");
    }

    
    public void showMenu(String loggedInUsername) {
        // Create main staff frame
        JFrame staffFrame = new JFrame("Staff Management - " + loggedInUsername);
        staffFrame.setSize(900, 600);
        staffFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        staffFrame.setLayout(new BorderLayout());

        // Create button panel
        JPanel buttonPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Create buttons for all menu options
        String[] buttonLabels = {
            "Add Car", "Delete Car", "View all Cars", "Add Staff",
            "Add Salesman", "View All Users", "Delete Users", "Edit All Users' Info", "Edit Car Details",
            "Search Car", "Search Users", "Approve Users", "Create Report", "Logout"
        };

        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.addActionListener(createStaffActionListener(label, loggedInUsername, staffFrame));
            buttonPanel.add(button);
        }

        // Add components to frame
        staffFrame.add(new JLabel("Staff Management System", JLabel.CENTER), BorderLayout.NORTH);
        staffFrame.add(buttonPanel, BorderLayout.CENTER);
        staffFrame.setLocationRelativeTo(null);
        staffFrame.setVisible(true);
    }

    private ActionListener createStaffActionListener(String action, String username, JFrame parentFrame) {
        return e -> {
            switch (action) {
                case "Add Car":
                    showAddCarDialog();
                    break;
                case "Delete Car":
                    showDeleteCarDialog();
                    break;
                case "View all Cars":
                    viewCars();
                    break;
                case "Add Staff":
                    showAddUserDialog("staff");
                    break;
                case "Add Salesman":
                    showAddUserDialog("salesman");
                    break;
                case "View All Users":
                    viewAllUsers();
                    break;
                    
                case "Delete Users":
                    deleteUser();
                    break;
                case "Edit All Users' Info":
                   EditUsersGUI gui = new EditUsersGUI();
                   gui.setVisible(true);
                    break;
                    
                case "Edit Car Details":
                    editCar();
                    break;
                case "Search Car":
                    showSearchCarGUI();
                    break;
                case "Search Users":
                    showSearchUserGUI();
                    break;
                case "Approve Users":
                    showApproveUserGUI();
                    break;
                case "Create Report":
                    showSalesReport();
                    break;
                case "Logout":
                    parentFrame.dispose();
                    Main.main(new String[0]);
                    break;
            }
        };
    }

 private void showAddCarDialog() {
    JFrame frame = new JFrame("Add New Car");
    frame.setSize(500, 400);
    frame.setLayout(new GridLayout(0, 2, 10, 10));

    // Create form fields
    JTextField idField = new JTextField();
    JTextField modelField = new JTextField();
    JTextField brandField = new JTextField();
    JTextField yearField = new JTextField();
    JTextField priceField = new JTextField();
    JComboBox<String> paymentCombo = new JComboBox<>(new String[]{"no", "yes"});
    JComboBox<String> availCombo = new JComboBox<>(new String[]{"available", "not available"});
    JTextField feedbackField = new JTextField("N/A");
    JComboBox<String> customerCombo = new JComboBox<>(new String[]{});
    JComboBox<String> ratingCombo = new JComboBox<>(new String[]{"N/A", "1", "2", "3", "4", "5"});
    JTextField commentField = new JTextField("N/A");
    JComboBox<String> salesPICCombo = new JComboBox<>(new String[]{});
        customerCombo.addItem("N/A");
    // Populate customer and salesman combo boxes
    List<String> users = FileHandler.readFromFile("users.txt");
    for (String user : users) {
        String[] parts = user.split(",");
        if (parts.length > 3) {
            if (parts[3].trim().equalsIgnoreCase("customer")) {
                customerCombo.addItem(parts[0]); // ID or parts[1] for name
            } else if (parts[3].trim().equalsIgnoreCase("salesman")) {
                salesPICCombo.addItem(parts[0]); // ID or parts[1] for name
            }
        }
        
    }


    // Add components to frame
    frame.add(new JLabel("Car ID:")); frame.add(idField);
    frame.add(new JLabel("Model:")); frame.add(modelField);
    frame.add(new JLabel("Brand:")); frame.add(brandField);
    frame.add(new JLabel("Year:")); frame.add(yearField);
    frame.add(new JLabel("Price:")); frame.add(priceField);
    frame.add(new JLabel("Payment Status:")); frame.add(paymentCombo);
    frame.add(new JLabel("Feedback:")); frame.add(feedbackField);
    frame.add(new JLabel("Availability:")); frame.add(availCombo);
    frame.add(new JLabel("Sales PIC:")); frame.add(salesPICCombo);
    frame.add(new JLabel("Customer:")); frame.add(customerCombo);
    frame.add(new JLabel("Rating (1 - 5):")); frame.add(ratingCombo);
    frame.add(new JLabel("Sales Comment:")); frame.add(commentField);

    // Submit button
    JButton submitBtn = new JButton("Submit");
    submitBtn.addActionListener(e -> {
        if (idField.getText().isEmpty() || modelField.getText().isEmpty() || brandField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Car ID, Model, and Brand are required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Integer.parseInt(idField.getText());
            Integer.parseInt(yearField.getText());
            Integer.parseInt(priceField.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter valid integers for Car ID, Year, and Price.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        StringBuilder data = new StringBuilder();
        data.append(idField.getText()).append("\n");
        data.append(modelField.getText()).append("\n");
        data.append(brandField.getText()).append("\n");
        data.append(yearField.getText()).append("\n");
        data.append(priceField.getText()).append("\n");
        data.append(paymentCombo.getSelectedItem()).append("\n");
        data.append(feedbackField.getText()).append("\n");
        data.append(salesPICCombo.getSelectedItem()).append("\n");      
        data.append(availCombo.getSelectedItem()).append("\n");
        data.append(customerCombo.getSelectedItem()).append("\n");
        data.append(ratingCombo.getSelectedItem()).append("\n");
        data.append(commentField.getText());

        CarManager.addCar(new Scanner(data.toString()));

        JOptionPane.showMessageDialog(frame, "Car added successfully!");
        frame.dispose();
    });

    frame.add(new JLabel("")); // empty label to align the button
    frame.add(submitBtn);

    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
}


private void showDeleteCarDialog() {
    // Get all cars from file
    List<Car> cars = FileHandler.readCarsFromFile("cars.txt");
    
    // Create frame
    JFrame deleteFrame = new JFrame("Delete Car");
    deleteFrame.setSize(800, 600);
    deleteFrame.setLayout(new BorderLayout());
    
    if (cars.isEmpty()) {
        JOptionPane.showMessageDialog(deleteFrame, "No cars available.");
        deleteFrame.dispose();
        return;
    }
    
    // Create table model
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("Car ID");
    model.addColumn("Model");
    model.addColumn("Brand");
    model.addColumn("Year");
    model.addColumn("Price");
    model.addColumn("Availability");
    
    // Populate table
    for (Car car : cars) {
        model.addRow(new Object[]{
            car.getId(),
            car.getModel(),
            car.getBrand(),
            car.getYear(),
            car.getPrice(),
            car.getAvailability()
        });
    }
    
    // Create components
    JTable carTable = new JTable(model);
    JScrollPane scrollPane = new JScrollPane(carTable);
    
    JPanel inputPanel = new JPanel(new FlowLayout());
    JLabel idLabel = new JLabel("Enter Car ID to delete:");
    JTextField idField = new JTextField(15);
    JButton deleteBtn = new JButton("Delete");
    JButton cancelBtn = new JButton("Cancel");
    
    // Add action listeners
    deleteBtn.addActionListener(e -> {
        String carId = idField.getText().trim();
        boolean removed = cars.removeIf(car -> car.getId().equals(carId));
        
        if (removed) {
            // Update file
            List<String> carLines = new ArrayList<>();
            for (Car car : cars) {
                carLines.add(car.toFileFormat());
            }
            FileHandler.overwriteToFile("cars.txt", String.join("\n", carLines));
            
            JOptionPane.showMessageDialog(deleteFrame, "Car deleted successfully!");
            deleteFrame.dispose();
        } else {
            JOptionPane.showMessageDialog(deleteFrame, 
                "No car found with ID: " + carId,
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    });
    
    cancelBtn.addActionListener(e -> deleteFrame.dispose());
    
    // Add row selection listener
    carTable.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) {
            int selectedRow = carTable.getSelectedRow();
            if (selectedRow >= 0) {
                idField.setText(carTable.getValueAt(selectedRow, 0).toString());
            }
        }
    });
    
    // Layout components
    inputPanel.add(idLabel);
    inputPanel.add(idField);
    inputPanel.add(deleteBtn);
    inputPanel.add(cancelBtn);
    
    deleteFrame.add(scrollPane, BorderLayout.CENTER);
    deleteFrame.add(inputPanel, BorderLayout.SOUTH);
    deleteFrame.setLocationRelativeTo(null);
    deleteFrame.setVisible(true);
}

public static void viewCars() {
    List<Car> cars = FileHandler.readCarsFromFile("cars.txt");
    
    // Create frame
    JFrame viewFrame = new JFrame("View All Cars");
    viewFrame.setSize(1200, 600);
    viewFrame.setLayout(new BorderLayout());
    
    // Create table model with columns
    String[] columnNames = {
        "Car ID", "Model", "Brand", "Year", "Price", 
        "Payment", "Feedback", "Sales PIC", "Availability", 
        "Customer Name", "Customer Rating", "Sales Comment"
    };
    
    DefaultTableModel model = new DefaultTableModel(columnNames, 0);
    
    // Populate table with car data
    for (Car car : cars) {
        Object[] rowData = {
            car.getId(),
            car.getModel(),
            car.getBrand(),
            car.getYear(),
            car.getPrice(),
            car.getPaymentStatus(),
            car.getFeedback(),
            car.getSalesPIC(),            
            car.getAvailability(),
            car.getCustomername(),
            car.getCustomerrating(),
            car.getSalescomment()
        };
        model.addRow(rowData);
    }
    
    // Create table with the model
    JTable carTable = new JTable(model);
    carTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    
    // Set preferred column widths
    int[] columnWidths = {80, 100, 100, 60, 80, 80, 120, 120, 120, 120, 120, 200};
    for (int i = 0; i < columnWidths.length; i++) {
        carTable.getColumnModel().getColumn(i).setPreferredWidth(columnWidths[i]);
    }
    
    // Add scroll pane
    JScrollPane scrollPane = new JScrollPane(carTable);
    
    // Add close button
    JButton closeBtn = new JButton("Close");
    closeBtn.addActionListener(e -> viewFrame.dispose());
    
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    buttonPanel.add(closeBtn);
    
    // Add components to frame
    viewFrame.add(scrollPane, BorderLayout.CENTER);
    viewFrame.add(buttonPanel, BorderLayout.SOUTH);
    
    // Display frame
    viewFrame.setLocationRelativeTo(null);
    viewFrame.setVisible(true);
}

private void showAddUserDialog(String role) {
    JFrame addUserFrame = new JFrame("Add New " + capitalizeFirstLetter(role));
    addUserFrame.setSize(400, 200);
    addUserFrame.setLayout(new GridLayout(4, 2, 10, 10));
    addUserFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    JLabel userLabel = new JLabel("Username:");
    JTextField userField = new JTextField();
    JLabel passLabel = new JLabel("Password:");
    JPasswordField passField = new JPasswordField();
    JLabel emaillabel = new JLabel("Email:");
    JTextField emailfield = new JTextField();
    JButton submitBtn = new JButton("Submit");
    JButton cancelBtn = new JButton("Cancel");

    submitBtn.addActionListener(e -> {
        String username = userField.getText().trim();
        String password = new String(passField.getPassword()).trim();
        String email = emailfield.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(addUserFrame,
                    "Username and password cannot be empty!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<String> users = FileHandler.readFromFile("users.txt");
        for (String user : users) {
            String[] parts = user.split(",");
            if (parts.length >= 3) {
                if (parts[0].equalsIgnoreCase(username)) {
                    JOptionPane.showMessageDialog(addUserFrame,
                            "Username already exists. Please choose another.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                } else if (parts[2].equalsIgnoreCase(email)) {
                    JOptionPane.showMessageDialog(addUserFrame,
                            "Email already used. Please choose another.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        }

        String userLine = username + "," + password + "," + email + "," + role + ",not approved";
        FileHandler.writeToFile("users.txt", userLine);

        JOptionPane.showMessageDialog(addUserFrame,
                capitalizeFirstLetter(role) + " added successfully!");
        addUserFrame.dispose();
    });

    cancelBtn.addActionListener(e -> addUserFrame.dispose());

    addUserFrame.add(userLabel);     addUserFrame.add(userField);
    addUserFrame.add(passLabel);     addUserFrame.add(passField);
    addUserFrame.add(emaillabel);    addUserFrame.add(emailfield);
    addUserFrame.add(submitBtn);     addUserFrame.add(cancelBtn);

    addUserFrame.setLocationRelativeTo(null);
    addUserFrame.setVisible(true);
}

private String capitalizeFirstLetter(String str) {
    return (str == null || str.isEmpty()) ? str : str.substring(0, 1).toUpperCase() + str.substring(1);
}


public static void viewAllUsers() {
    List<String> users = FileHandler.readFromFile("users.txt");

    // Show message if no users and exit early
    if (users.isEmpty()) {
        JOptionPane.showMessageDialog(null,
                "No users found in the system",
                "Information",
                JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    // Create frame
    JFrame userFrame = new JFrame("View All Users");
    userFrame.setSize(800, 600);
    userFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    // Create table model with columns
    String[] columnNames = {"Username", "Password", "Email", "Role", "Approval Status"};
    DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    // Parse and add user data
    for (String user : users) {
        String[] userData = user.split(",");
        if (userData.length >= 5) {
            model.addRow(new Object[]{
                    userData[0],
                    "••••••••", // Mask password
                    userData[2],
                    userData[3],
                    userData[4]
            });
        }
    }

    JTable userTable = new JTable(model);
    userTable.setAutoCreateRowSorter(true);

    userTable.getColumnModel().getColumn(0).setPreferredWidth(150);
    userTable.getColumnModel().getColumn(1).setPreferredWidth(100);
    userTable.getColumnModel().getColumn(2).setPreferredWidth(100);
    userTable.getColumnModel().getColumn(3).setPreferredWidth(150);
    userTable.getColumnModel().getColumn(4).setPreferredWidth(150);

    JScrollPane scrollPane = new JScrollPane(userTable);

    JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton refreshBtn = new JButton("Refresh");
    JButton closeBtn = new JButton("Close");

    refreshBtn.addActionListener(e -> {
        userFrame.dispose();
        viewAllUsers(); // Reload data
    });

    closeBtn.addActionListener(e -> userFrame.dispose());

    controlPanel.add(refreshBtn);
    controlPanel.add(closeBtn);

    JPanel mainPanel = new JPanel(new BorderLayout());
    mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    mainPanel.add(scrollPane, BorderLayout.CENTER);
    mainPanel.add(controlPanel, BorderLayout.SOUTH);

    userFrame.add(mainPanel);
    userFrame.setLocationRelativeTo(null);
    userFrame.setVisible(true);
}


public static void deleteUser() {
    // Read all users first
    List<String> users = FileHandler.readFromFile("users.txt");
    
    // Create the dialog frame
    JFrame deleteFrame = new JFrame("Delete User");
    deleteFrame.setSize(500, 300);
    deleteFrame.setLayout(new BorderLayout());
    deleteFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    
    // Main panel with padding
    JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
    mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    
    // Create user selection panel
    JPanel selectionPanel = new JPanel(new BorderLayout(5, 5));
    
    // Create a table model with usernames
    DefaultTableModel model = new DefaultTableModel(new String[]{"Username", "Role"}, 0);
    for (String user : users) {
        String[] parts = user.split(",");
        if (parts.length >= 3) { // Ensure we have username, password, and role
            model.addRow(new Object[]{parts[0], parts[3]});
        }
    }
    
    // Create table with the model
    JTable userTable = new JTable(model);
    userTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    JScrollPane scrollPane = new JScrollPane(userTable);
    
    // Input panel b 
    JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
    JLabel userLabel = new JLabel("Selected User:");
    JTextField userField = new JTextField();
    userField.setEditable(false); // Only allow selection from table
    
    // When user selects from table
    userTable.getSelectionModel().addListSelectionListener(e -> {
        int selectedRow = userTable.getSelectedRow();
        if (selectedRow >= 0) {
            userField.setText(model.getValueAt(selectedRow, 0).toString());
        }
    });
    
    inputPanel.add(userLabel, BorderLayout.WEST);
    inputPanel.add(userField, BorderLayout.CENTER);
    
    selectionPanel.add(new JLabel("Select User to Delete:"), BorderLayout.NORTH);
    selectionPanel.add(scrollPane, BorderLayout.CENTER);
    selectionPanel.add(inputPanel, BorderLayout.SOUTH);
    
    // Button panel
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
    JButton deleteBtn = new JButton("Delete User");
    deleteBtn.setBackground(new Color(200, 50, 50));
    deleteBtn.setForeground(Color.WHITE);
    
    JButton cancelBtn = new JButton("Cancel");
    
    // Button actions
    deleteBtn.addActionListener(e -> {
        String username = userField.getText().trim();
        
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(deleteFrame, 
                "Please select a user to delete",
                "No User Selected",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Confirm deletion
        int confirm = JOptionPane.showConfirmDialog(deleteFrame,
            "Are you sure you want to delete user '" + username + "'?",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            boolean deleted = FileHandler.deleteFromFile("users.txt", username);
            
            if (deleted) {
                JOptionPane.showMessageDialog(deleteFrame,
                    "User '" + username + "' deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                deleteFrame.dispose();
                viewAllUsers(); // Refresh user list
            } else {
                JOptionPane.showMessageDialog(deleteFrame,
                    "Failed to delete user '" + username + "'\nUser may not exist.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    });
    
    cancelBtn.addActionListener(e -> deleteFrame.dispose());
    
    buttonPanel.add(cancelBtn);
    buttonPanel.add(deleteBtn);
    
    // Assemble main panel
    mainPanel.add(selectionPanel, BorderLayout.CENTER);
    mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    
    deleteFrame.add(mainPanel);
    deleteFrame.setLocationRelativeTo(null);
    deleteFrame.setVisible(true);
}



public class EditUsersGUI extends JFrame {
    private JTable userTable;
    private DefaultTableModel tableModel;
    private JButton editButton;
    private List<String> originalUserData = new ArrayList<>();

    public EditUsersGUI() {
        setTitle("Edit Users");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table setup
        tableModel = new DefaultTableModel(new Object[]{"Username","Email", "Password", "Role", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column != 1; // Only allow editing username, role, status (not password)
            }
        };
        userTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(userTable);
        add(scrollPane, BorderLayout.CENTER);

        // Load users
        loadUsers();

        // Edit button
        editButton = new JButton("Edit Selected User");
        editButton.addActionListener(e -> editSelectedUser());
        add(editButton, BorderLayout.SOUTH);
    }

    private void loadUsers() {
    tableModel.setRowCount(0);
    originalUserData = FileHandler.readFromFile("users.txt");

    for (String user : originalUserData) {
        String[] parts = user.split(",");
        if (parts.length >= 5) {
            tableModel.addRow(new Object[]{parts[0], parts[1], parts[2], parts[3], parts[4]});
        } else {
            System.err.println("Skipping malformed user record: " + user);
        }
    }
}


    private void editSelectedUser() {
        int selectedRow = userTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to edit.");
            return;
        }

        String oldUsername = (String) tableModel.getValueAt(selectedRow, 0);
        String oldEmail = (String) tableModel.getValueAt(selectedRow, 1);
        String role = (String) tableModel.getValueAt(selectedRow, 2);

        // Create edit dialog
        JPanel editPanel = new JPanel(new GridLayout(5, 2));
        JTextField usernameField = new JTextField(oldUsername);
        JTextField EmailField = new JTextField(oldEmail);
        JTextField PasswordField = new JTextField();
        JComboBox<String> roleCombo = new JComboBox<>(new String[]{"customer", "salesman", "staff"});
        roleCombo.setSelectedItem(role);
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"approved", "not approved"});
        statusCombo.setSelectedItem(tableModel.getValueAt(selectedRow, 3));

        editPanel.add(new JLabel("Username:"));
        editPanel.add(usernameField);
        editPanel.add(new JLabel("Email:"));
        editPanel.add(EmailField);
        editPanel.add(new JLabel("Password:"));
        editPanel.add(PasswordField);
        editPanel.add(new JLabel("Role:"));
        editPanel.add(roleCombo);
        editPanel.add(new JLabel("Status:"));
        editPanel.add(statusCombo);

        int result = JOptionPane.showConfirmDialog(
            this, editPanel, "Edit User", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String newUsername = usernameField.getText().trim();
            String newRole = (String) roleCombo.getSelectedItem();
            String newStatus = (String) statusCombo.getSelectedItem();
            String newPassword = (String) PasswordField.getText().trim();
            String newEmail = (String) EmailField.getText().trim();

            // Update user data
            updateUserData(oldUsername, newUsername, newEmail, newPassword, newRole, newStatus);
            
            // Update cars.txt if username changed
            if (!oldUsername.equals(newUsername)) {
                updateCarRecords(oldUsername, newUsername, newRole);
            }

            loadUsers(); // Refresh table
        }
    }

    private void updateUserData(String oldUsername, String newUsername, String newEmail, String newPassword, String newRole, String newStatus) {
        List<String> newUserData = new ArrayList<>();

        for (String user : originalUserData) {
            String[] parts = user.split(",");
            if (parts.length >= 5 && parts[0].equals(oldUsername)) {
                // Update this user's record with all 5 fields
                newUserData.add(newUsername + "," + newEmail + "," + newPassword + "," + newRole + "," + newStatus);
            } else {
                newUserData.add(user);
            }
        }
        
        FileHandler.overwriteToFile("users.txt", String.join("\n", newUserData));
    }

    private void updateCarRecords(String oldUsername, String newUsername, String role) {
        List<String> carLines = FileHandler.readFromFile("cars.txt");
        boolean changesMade = false;

        for (int i = 0; i < carLines.size(); i++) {
            String[] carDetails = carLines.get(i).split(",");
            if (carDetails.length >= 10) {
                // Update salesPIC if user is a salesman
                if (role.equals("salesman") && carDetails.length > 8 && carDetails[8].equals(oldUsername)) {
                    carDetails[8] = newUsername;
                    changesMade = true;
                }
                // Update customer name if user is a customer
                else if (role.equals("customer") && carDetails.length > 9 && carDetails[9].equals(oldUsername)) {
                    carDetails[9] = newUsername;
                    changesMade = true;
                }

                if (changesMade) {
                    carLines.set(i, String.join(",", carDetails));
                }
            }
        }

        if (changesMade) {
            FileHandler.overwriteToFile("cars.txt", String.join("\n", carLines));
            JOptionPane.showMessageDialog(this, 
                "Updated car records with new username",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
}

    private void showSalesReport() {
        List<String> cars = FileHandler.readFromFile("cars.txt");
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Car ID");
        model.addColumn("Model");
        model.addColumn("Brand");
        model.addColumn("Price");
        model.addColumn("Sales PIC");
        model.addColumn("Customer");

        Map<String, Integer> salesmanSales = new HashMap<>();
        int totalSales = 0;

        for (String line : cars) {
            String[] parts = line.split(",");
            if (parts.length >= 12 && parts[5].equalsIgnoreCase("yes")) {
                model.addRow(new Object[]{
                    parts[0], parts[1], parts[2], parts[4], parts[8], parts[9]
                });

                try {
                    int price = (int) Double.parseDouble(parts[4]);
                    totalSales += price;
                    String salesman = parts[8];
                    salesmanSales.put(salesman, salesmanSales.getOrDefault(salesman, 0) + price);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid price format for car ID: " + parts[0]);
                }
            }
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // Find top salesman
        String topSalesman = null;
        int highestSales = 0;
        for (Map.Entry<String, Integer> entry : salesmanSales.entrySet()) {
            if (entry.getValue() > highestSales) {
                highestSales = entry.getValue();
                topSalesman = entry.getKey();
            }
        }

        JPanel reportPanel = new JPanel(new BorderLayout());
        reportPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel summaryPanel = new JPanel(new GridLayout(2, 1));
        summaryPanel.add(new JLabel("Total Sales: RM " + totalSales));
        summaryPanel.add(new JLabel("Top Salesman: " + 
            (topSalesman != null ? topSalesman + " (RM " + highestSales + ")" : "None")));

        reportPanel.add(summaryPanel, BorderLayout.SOUTH);

        JFrame frame = new JFrame("Sales Report");
        frame.add(reportPanel);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    public static void editCar() {
    List<Car> cars = FileHandler.readCarsFromFile("cars.txt");
    
    // Create main frame
    JFrame editFrame = new JFrame("Edit Car Details");
    editFrame.setSize(800, 600);
    editFrame.setLayout(new BorderLayout());
    editFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    // Panel for car selection
    JPanel selectionPanel = new JPanel(new BorderLayout());
    JLabel selectLabel = new JLabel("Select Car to Edit:");
    JComboBox<String> carCombo = new JComboBox<>();
    
    // Populate combo box with car IDs
    for (Car car : cars) {
        carCombo.addItem(car.getId() + " - " + car.getModel());
    }
    
    selectionPanel.add(selectLabel, BorderLayout.NORTH);
    selectionPanel.add(carCombo, BorderLayout.CENTER);

    // Panel for editing fields
    JPanel editPanel = new JPanel(new GridLayout(0, 2, 10, 10));
    editPanel.setBorder(BorderFactory.createTitledBorder("Edit Car Properties"));
    
    // Create fields for all editable properties
    String[] fields = {
        "Model", "Brand", "Year", "Price", 
        "Payment Status (yes/no)", "Feedback", 
        "Availability (available/booked/paid/cancel)", 
        "Sales PIC", "Customer Name", 
        "Customer Rating (1-5)", "Sales Comment"
    };
    
    JTextField[] textFields = new JTextField[fields.length];
    for (int i = 0; i < fields.length; i++) {
        editPanel.add(new JLabel(fields[i] + ":"));
        textFields[i] = new JTextField();
        editPanel.add(textFields[i]);
    }

    // Button panel
    JPanel buttonPanel = new JPanel();
    JButton saveBtn = new JButton("Save Changes");
    JButton cancelBtn = new JButton("Cancel");
    
    saveBtn.addActionListener(e -> {
        int selectedIndex = carCombo.getSelectedIndex();
        if (selectedIndex >= 0) {
            Car selectedCar = cars.get(selectedIndex);
            
            // Update only fields that aren't empty
            if (!textFields[0].getText().isEmpty()) selectedCar.setModel(textFields[0].getText());
            if (!textFields[1].getText().isEmpty()) selectedCar.setBrand(textFields[1].getText());
            
            try {
                if (!textFields[2].getText().isEmpty()) 
                    selectedCar.setYear(Integer.parseInt(textFields[2].getText()));
                if (!textFields[3].getText().isEmpty()) 
                    selectedCar.setPrice(Integer.parseInt(textFields[3].getText()));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(editFrame, 
                    "Year and Price must be numbers", 
                    "Input Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Update remaining fields
            if (!textFields[4].getText().isEmpty()) selectedCar.setPaymentStatus(textFields[4].getText());
            if (!textFields[5].getText().isEmpty()) selectedCar.setFeedback(textFields[5].getText());
            if (!textFields[6].getText().isEmpty()) selectedCar.setAvailability(textFields[6].getText());
            if (!textFields[7].getText().isEmpty()) selectedCar.setSalesPIC(textFields[7].getText());
            if (!textFields[8].getText().isEmpty()) selectedCar.setCustomername(textFields[8].getText());
            if (!textFields[9].getText().isEmpty()) selectedCar.setCustomerrating(textFields[9].getText());
            if (!textFields[10].getText().isEmpty()) selectedCar.setSalescomment(textFields[10].getText());
            
            // Save to file
            List<String> updatedLines = new ArrayList<>();
            for (Car car : cars) {
                updatedLines.add(car.toFileFormat());
            }
            FileHandler.overwriteToFile("cars.txt", String.join("\n", updatedLines));
            
            JOptionPane.showMessageDialog(editFrame, 
                "Car updated successfully!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            editFrame.dispose();
        }
    });
    
    cancelBtn.addActionListener(e -> editFrame.dispose());
    
    buttonPanel.add(saveBtn);
    buttonPanel.add(cancelBtn);

    // Load data when car is selected
    carCombo.addActionListener(e -> {
        int selectedIndex = carCombo.getSelectedIndex();
        if (selectedIndex >= 0) {
            Car selectedCar = cars.get(selectedIndex);
            textFields[0].setText(selectedCar.getModel());
            textFields[1].setText(selectedCar.getBrand());
            textFields[2].setText(String.valueOf(selectedCar.getYear()));
            textFields[3].setText(String.valueOf(selectedCar.getPrice()));
            textFields[4].setText(selectedCar.getPaymentStatus());
            textFields[5].setText(selectedCar.getFeedback());
            textFields[6].setText(selectedCar.getAvailability());
            textFields[7].setText(selectedCar.getSalesPIC());
            textFields[8].setText(selectedCar.getCustomername());
            textFields[9].setText(selectedCar.getCustomerrating());
            textFields[10].setText(selectedCar.getSalescomment());
        }
    });

    // Set initial selection
    if (carCombo.getItemCount() > 0) {
        carCombo.setSelectedIndex(0);
    }

    // Assemble main frame
    editFrame.add(selectionPanel, BorderLayout.NORTH);
    editFrame.add(new JScrollPane(editPanel), BorderLayout.CENTER);
    editFrame.add(buttonPanel, BorderLayout.SOUTH);
    editFrame.setLocationRelativeTo(null);
    editFrame.setVisible(true);
}
    
public static void showSearchUserGUI() {
        JFrame frame = new JFrame("Search User");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(600, 300);
        frame.setLayout(new BorderLayout());

        // Top panel for input
        JPanel inputPanel = new JPanel(new FlowLayout());
        JLabel label = new JLabel("Enter Username:");
        JTextField usernameField = new JTextField(15);
        JButton searchButton = new JButton("Search");

        inputPanel.add(label);
        inputPanel.add(usernameField);
        inputPanel.add(searchButton);

        // Area for result
        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        // Search logic
        searchButton.addActionListener((ActionEvent e) -> {
            String searchUsername = usernameField.getText().trim();
            List<String> users = FileHandler.readFromFile("users.txt");
            boolean found = false;
            
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%-15s | %-15s | %-10s | %-10s\n", "Username", "Password", "Email", "Role"));
            sb.append("-------------------------------------------------------------\n");
            
            for (String line : users) {
                String[] parts = line.split(",");
                if (parts.length >= 4 && parts[0].equalsIgnoreCase(searchUsername)) {
                    sb.append(String.format("%-15s | %-15s | %-10s | %-10s\n", parts[0], parts[1], parts[2], parts[3]));
                    found = true;
                    break;
                }
            }
            
            if (!found) {
                sb.append("User not found.");
            }
            
            resultArea.setText(sb.toString());
        });

        frame.setVisible(true);
    }

public static void showApproveUserGUI() {
        JFrame frame = new JFrame("Approve User");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        JPanel inputPanel = new JPanel();
        JTextField usernameField = new JTextField(15);
        JButton approveButton = new JButton("Approve");
        usernameField.addActionListener(e -> approveButton.doClick());
        inputPanel.add(new JLabel("Username to Approve:"));
        inputPanel.add(usernameField);
        inputPanel.add(approveButton);

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(inputPanel, BorderLayout.SOUTH);

        // Load and display unapproved users
        
        List<String> users = FileHandler.readFromFile("users.txt");
        displayArea.append(String.format("%-15s | %-15s | %-10s | %-10s\n", "Username","email", "Password", "Role", "Verified"));
        displayArea.append("-------------------------------------------------------------\n");

        for (String user : users) {
            String[] parts = user.split(",");
            if (parts.length >= 5 && parts[4].equalsIgnoreCase("not approved")) {
                displayArea.append(String.format("%-15s | %-15s | %-10s | %-10s\n", parts[0], parts[1], parts[2], parts[3],parts[4]));
            }
        }

        approveButton.addActionListener(e -> {
    String usernameToApprove = usernameField.getText().trim();
    boolean userFound = false;

    List<String> newu = FileHandler.readFromFile("users.txt");
    List<String> updatedUsers = new ArrayList<>();

    for (String user : newu) {
        String[] parts = user.split(",");
        if (parts.length >= 5 && parts[0].equalsIgnoreCase(usernameToApprove)) {
            parts[4] = "approved";
            userFound = true;
        }
        updatedUsers.add(String.join(",", parts));
    }

    usernameField.setText("");

    if (userFound) {
        FileHandler.overwriteToFile("users.txt", String.join("\n", updatedUsers));
        JOptionPane.showMessageDialog(frame, "User '" + usernameToApprove + "' has been approved.");
    } else {
        JOptionPane.showMessageDialog(frame, "Username not found.");
    }
                            displayArea.setText("");
                        List<String> newusers = FileHandler.readFromFile("users.txt");
        displayArea.append(String.format("%-15s | %-15s | %-10s | %-10s\n", "Username","email", "Password", "Role", "Verified"));
        displayArea.append("-------------------------------------------------------------\n");

        for (String user : newusers) {
            String[] parts = user.split(",");
            if (parts.length >= 5 && parts[4].equalsIgnoreCase("not approved")) {
                displayArea.append(String.format("%-15s | %-15s | %-10s | %-10s\n", parts[0], parts[1], parts[2], parts[3],parts[4]));
            }
        }
        });

        frame.setVisible(true);
    }



    public static void showSearchCarGUI() {
        JFrame frame = new JFrame("Search Car by ID");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(1200, 600);
        frame.setLayout(new BorderLayout());

        // Top panel for input
        JPanel topPanel = new JPanel(new FlowLayout());
        JLabel label = new JLabel("Enter Car ID:");
        JTextField carIdField = new JTextField(15);
        JButton searchButton = new JButton("Search");
        carIdField.addActionListener(e -> searchButton.doClick());

        topPanel.add(label);
        topPanel.add(carIdField);
        topPanel.add(searchButton);

        // Text area for results
        String[] columns = {"Car ID", "Model", "Brand", "Year", "Price", 
        "Payment", "Feedback", "Availability", "Sales PIC", 
        "Customer Name", "Customer Rating", "Sales Comment"};
        DefaultTableModel searches = new DefaultTableModel(columns,0);
        JTable hahah = new JTable(searches);
        JScrollPane scrollPane = new JScrollPane(hahah);
        
        int[] width = {80, 100, 100, 60, 80, 80, 120, 120, 120, 120, 120, 200};
        for (int i = 0; i < width.length; i++){
            hahah.getColumnModel().getColumn(i).setPreferredWidth(width[i]);
        }

        // Add components to frame
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(topPanel, BorderLayout.NORTH);

        // Search button logic
        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String searchId = carIdField.getText().trim();
                List<Car> cars = FileHandler.readCarsFromFile("cars.txt");
                boolean found = false;

                
                for (Car car : cars) {
                    if (car.getId().equalsIgnoreCase(searchId)) {
                        found = true;
                        
                        Object[] rowData = {
                            car.getId(),
                            car.getModel(),
                            car.getBrand(),
                            car.getYear(),
                            car.getPrice(),
                            car.getPaymentStatus(),
                            car.getFeedback(),
                            car.getAvailability(),
                            car.getSalesPIC(),
                            car.getCustomername(),
                            car.getCustomerrating(),
                            car.getSalescomment()
                        };
                        searches.setRowCount(0);
                        carIdField.setText("");
                        searches.addRow(rowData);
                    }
                }

                if (!found) {
                    Object[] nono = new Object[searches.getColumnCount()];
                    for (int i = 0 ; i <searches.getColumnCount(); i++){
                        nono[i] = "N/A";
                    }
                    
                    searches.setRowCount(0);
                    carIdField.setText("");
                    searches.addRow(nono);
                }

                
            }
        });

        frame.setVisible(true);
    }
}
