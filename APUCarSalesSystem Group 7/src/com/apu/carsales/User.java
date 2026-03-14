package com.apu.carsales;

import java.util.List;

public class User {
    protected String username;
    protected String email;
    protected String password;
    protected String role;
    protected String verified;

    public User(String username, String email, String password, String role, String verified) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
        this.verified = verified;
    }

    public static User login(String username, String email, String password) {
        List<String> lines = FileHandler.readFromFile("users.txt");
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 5) {
                String fileUsername = parts[0];
                String fileEmail = parts[1].trim().toLowerCase(); // Normalize email
                String filePassword = parts[2];
                String role = parts[3];
                String verified = parts[4];

                // Compare the username, normalized email, and password
                if (fileUsername.equals(username) &&
                    fileEmail.equals(email.trim().toLowerCase()) && // Normalize input email
                    filePassword.equals(password)) {

                    if (!verified.equalsIgnoreCase("approved")) {
                        return null;  // Not verified
                    }

                    // Instantiate based on the role
                    switch (role.toLowerCase()) {
                        case "customer":
                            return new Customer(username, email, password);
                        case "salesman":
                            return new Salesman(username, email, password);
                        case "staff":
                            return new Staff(username, email, password);
                        default:
                            return null;  // In case the role is not recognized
                    }
                }
            }
        }
        return null;  // Return null if no matching user is found
    }
    
    public void showMenu(String username) {
        System.out.println("Generic Menu");
    }


    public String getUsername() {
        return username;
    }


    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }
}
