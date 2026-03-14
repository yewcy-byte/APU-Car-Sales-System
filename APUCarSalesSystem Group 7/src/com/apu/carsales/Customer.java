package com.apu.carsales;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class Customer extends User {
    public Customer(String username, String email, String password) {
        super(username, email, password, "customer", "approved");
    }

    public void showMenu(String loggedInUsername) {
        // Create main customer frame
        JFrame customerFrame = new JFrame("Customer Menu - " + loggedInUsername);
        customerFrame.setSize(800, 600);
        customerFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        customerFrame.setLayout(new BorderLayout());
        
        // Create menu panel
        JPanel menuPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Create buttons
        JButton editProfileBtn = new JButton("Edit Your Profile");
        JButton viewCarsBtn = new JButton("View Available Cars");
        JButton feedbackBtn = new JButton("Provide Feedback");
        JButton historyBtn = new JButton("View Purchase History"); // Added history button
        JButton logoutBtn = new JButton("Logout");

        // Add buttons to panel
        menuPanel.add(editProfileBtn);
        menuPanel.add(viewCarsBtn);
        menuPanel.add(feedbackBtn);
        menuPanel.add(historyBtn); // Added history button to menu
        menuPanel.add(logoutBtn);

        // Add action listeners
        editProfileBtn.addActionListener(e -> updateProfileGUI(loggedInUsername, customerFrame));
        viewCarsBtn.addActionListener(e -> viewAvailableCars());
        feedbackBtn.addActionListener(e -> provideFeedbackGUI(loggedInUsername));
        historyBtn.addActionListener(e -> viewHistoryGUI(loggedInUsername)); // Added action listener for history
        logoutBtn.addActionListener(e -> {
            customerFrame.dispose();
            Main.main(new String[0]);
        });

        customerFrame.add(menuPanel, BorderLayout.CENTER);
        customerFrame.setLocationRelativeTo(null);
        customerFrame.setVisible(true);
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

        new Customer(newUsername, email, newPassword).showMenu(newUsername);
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
        return "customer";
    }




    // New method to view the purchase history of the customer
    private void viewHistoryGUI(String customerUsername) {
        List<String> cars = FileHandler.readFromFile("cars.txt");
        DefaultTableModel model = new DefaultTableModel();

        // Add columns you want to show
        model.addColumn("Car ID");
        model.addColumn("Model");
        model.addColumn("Brand");
        model.addColumn("Year");
        model.addColumn("Price");
        model.addColumn("Payment Status");
        model.addColumn("Salesman");
        model.addColumn("Comments");

        for (String line : cars) {
            String[] carDetails = line.split(",");

            // Basic check length to avoid errors
            if (carDetails.length < 10) continue;

            String customer = carDetails[9].trim();
            String paymentStatus = carDetails[5].trim();

            if (customer.equalsIgnoreCase(customerUsername) && paymentStatus.equalsIgnoreCase("yes")) {
                model.addRow(new Object[] {
                    carDetails[0],   // Car ID
                    carDetails[1],   // Model
                    carDetails[2],   // Brand
                    carDetails[3],   // Year
                    "RM " + carDetails[4],  // Price formatted
                    carDetails[5],   // Payment Status
                    carDetails[8],   // Salesman
                    carDetails.length > 6 ? carDetails[6] : ""  // Comment / notes
                });
            }
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        JFrame frame = new JFrame("Purchase History - " + customerUsername);
        frame.setSize(900, 400);
        frame.setLocationRelativeTo(null);
        frame.add(scrollPane);
        frame.setVisible(true);

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(frame, "No purchase history found.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void viewAvailableCars() {
        List<String> carLines = FileHandler.readFromFile("cars.txt");

        // Define columns to display (you can adjust these as needed)
        String[] columns = {"Car ID", "Model", "Brand", "Year", "Price", "Availability"};

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (String line : carLines) {
            String[] parts = line.split(",");

            // Skip invalid lines
            if (parts.length < 8) continue;

            String availability = parts[7].trim();
            if (availability.equalsIgnoreCase("available")) {
                model.addRow(new Object[]{
                    parts[0].trim(), // Car ID
                    parts[1].trim(), // Model
                    parts[2].trim(), // Brand
                    parts[3].trim(), // Year
                    "RM " + parts[4].trim(), // Price
                    parts[7].trim() // Availability
                });
            }
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        JFrame frame = new JFrame("Available Cars");
        frame.setSize(700, 400);
        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> frame.dispose());
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.add(closeBtn);
        frame.add(btnPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(frame, "No available cars found.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void provideFeedbackGUI(String loggedInUsername) {
        // Get the list of cars belonging to the logged-in customer
        List<Car> customerCars = getCustomerCars(loggedInUsername);

        if (customerCars.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No cars found under your name.");
            return;
        }

        // Prepare combo box to select car
        JComboBox<String> carCombo = new JComboBox<>();
        for (Car car : customerCars) {
            carCombo.addItem(car.getId() + " - " + car.getModel() + " " + car.getBrand());
        }

        // Feedback input area
        JTextArea feedbackArea = new JTextArea(5, 20);
        JScrollPane feedbackScroll = new JScrollPane(feedbackArea);

        // Rating selection (1 to 5)
        JComboBox<Integer> ratingCombo = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});

        // Layout panel with labels and inputs
        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.add(new JLabel("Select Car:"));
        panel.add(carCombo);
        panel.add(new JLabel("Your Feedback:"));
        panel.add(feedbackScroll);
        panel.add(new JLabel("Your Rating (1-5):"));
        panel.add(ratingCombo);

        // Show dialog for feedback input
        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Provide Feedback",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            // Get the selected car from customerCars list
            int selectedIndex = carCombo.getSelectedIndex();
            Car selectedCar = customerCars.get(selectedIndex);

            // Set the feedback and rating from user input
            selectedCar.setFeedback(feedbackArea.getText().trim());
            selectedCar.setCustomerrating(ratingCombo.getSelectedItem().toString());

            // Read all cars from file
            List<Car> allCars = FileHandler.readCarsFromFile("cars.txt");

            // Update the feedback and rating of the selected car in the full list
            for (Car car : allCars) {
                if (car.getId().equals(selectedCar.getId())) {
                    car.setFeedback(selectedCar.getFeedback());
                    car.setCustomerrating(selectedCar.getCustomerrating());
                    break;
                }
            }

            // Convert updated cars list back to file format strings
            List<String> carLines = new ArrayList<>();
            for (Car car : allCars) {
                carLines.add(car.toFileFormat());
            }

            // Overwrite the cars.txt file with updated content
            FileHandler.overwriteToFile("cars.txt", String.join("\n", carLines));

            // Show success message
            JOptionPane.showMessageDialog(null, "Feedback submitted successfully!");
        }
    }

    private List<Car> getCustomerCars(String username) {
        List<Car> allCars = FileHandler.readCarsFromFile("cars.txt");
        List<Car> customerCars = new ArrayList<>();

        if (username == null || username.trim().isEmpty()) {
            System.out.println("Username is null or empty");
            return customerCars;
        }

        String cleanUsername = username.trim().toLowerCase();
        System.out.println("Looking for cars of user: '" + cleanUsername + "'");

        for (Car car : allCars) {
            String carCustomer = car.getCustomername();
            if (carCustomer != null) {
                String cleanCarCustomer = carCustomer.trim().toLowerCase();
                System.out.println("Checking car ID " + car.getId() + " with customer: '" + cleanCarCustomer + "'");
                if (cleanCarCustomer.equals(cleanUsername)) {
                    System.out.println("Match found!");
                    customerCars.add(car);
                }
            }
        }

        System.out.println("Total matched cars: " + customerCars.size());
        return customerCars;
    }


    private boolean isValidCustomer(String username, String enteredEmail, String enteredPassword) {
        List<String> users = FileHandler.readFromFile("users.txt");
        if (username == null || enteredEmail == null || enteredPassword == null) return false;

        String u = username.trim().toLowerCase();
        String e = enteredEmail.trim().toLowerCase();
        String p = enteredPassword.trim();

        for (String line : users) {
            String[] parts = line.split(",");
            if (parts.length >= 5) {
                String fileUsername = parts[0].trim().toLowerCase();
                String fileEmail = parts[1].trim().toLowerCase();
                String filePassword = parts[2].trim();

                if (fileUsername.equals(u) && fileEmail.equals(e) && filePassword.equals(p)) {
                    return true;
                }
            }
        }
        return false;
    }
}


