package com.apu.carsales;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;






public class FileHandler {
    
        private static final String FILE_NAME = "cars.txt";


    public static void saveCar(Car car) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(car.toFileFormat() + "\n");
            writer.flush();
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Read all cars from the file
    public static List<Car> loadCars() {
        List<Car> cars = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] carDetails = line.split(",");
                if (carDetails.length == 12) {
                    Car car = new Car(
                        carDetails[0], carDetails[1], carDetails[2], 
                        Integer.parseInt(carDetails[3]), Integer.parseInt(carDetails[4]), 
                        carDetails[5], carDetails[6], carDetails[7], carDetails[8], carDetails[9], carDetails[10], carDetails[11]
                    );
                    cars.add(car);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return cars;
    }

    // Delete a car by ID
    public static void deleteCar(String carId) {
        List<Car> cars = loadCars();
        cars.removeIf(car -> car.getId().equals(carId));
        saveAllCars(cars);
    }

    // Save all cars (used after delete or edit)
    public static void saveAllCars(List<Car> cars) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Car car : cars) {
                writer.write(car.toFileFormat() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving cars: " + e.getMessage());
        }
    }
    

    public static void displayUsersByRole(String role) { 
        try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length > 2 && parts[2].equalsIgnoreCase(role)) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
    public static boolean deleteFromFile(String filename, String identifier) {
    File inputFile = new File(filename);
    File tempFile = new File("temp_" + filename);
    boolean found = false;

    try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
         BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
        
        String line;
        while ((line = reader.readLine()) != null) {
            String[] details = line.split(",");
            if (details.length > 0 && details[0].equals(identifier)) {
                found = true; // Skip writing this line (delete it)
                continue;
            }
            writer.write(line + System.lineSeparator());
        }

    } catch (IOException e) {
        System.out.println("Error while processing file: " + e.getMessage());
        return false;
    }

    // Replace the original file if deletion was successful
    if (found) {
        if (inputFile.delete()) {
            return tempFile.renameTo(inputFile);
        }
        return false;
    }
    return false;
}
    public static List<Car> readCarsFromFile(String filename) {
        List<Car> cars = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                if (details.length == 12) {
                    cars.add(new Car(details[0], details[1], details[2], Integer.parseInt(details[3]),
                            Integer.parseInt(details[4]), details[5], details[6], details[7], details[8], details[9], details[10], details[11]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return cars;
    }

public static void writeCarsToFile(String filename, List<Car> cars) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) { // Append mode enabled
        for (Car car : cars) {
            writer.write(car.toFileFormat());
            writer.newLine();
        }
    } catch (IOException e) {
        System.out.println("Error writing file: " + e.getMessage());
    }
}

public static void updateUser(String username, String field, String newValue) {
    List<String> users = readFromFile("users.txt");

    for (int i = 0; i < users.size(); i++) {
        String[] parts = users.get(i).split(",");

        if (parts.length >= 5 && parts[0].equals(username)) {
            // Update the correct field while keeping structure intact
            switch (field.toLowerCase()) {
                case "username":
                    parts[0] = newValue;
                    break;
                case "email":
                    parts[1] = newValue;
                    break;
                case "password":
                    parts[2] = newValue;
                    break;
                case "role":
                    parts[3] = newValue;
                    break;
                case "approved":
                    parts[4] = newValue;
                    break;
                default:
                    System.out.println("Unknown field: " + field);
                    return;
            }

            users.set(i, String.join(",", parts));
            break;
        }
    }

    overwriteToFile("users.txt", String.join("\n", users));
}
    
    
public static List<String> readFromFile(String filename) {
    List<String> lines = new ArrayList<>();
    try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
        String line;
        while ((line = reader.readLine()) != null) {
            lines.add(line); // Store each line into the list
        }
    } catch (IOException e) {
        System.out.println("Error reading file: " + e.getMessage());
    }
    return lines; // Return the list of lines
}


    public static void editCars(String filename, String carId, int fieldIndex, String newValue) {
        List<String> cars = readFromFile("cars.txt");
        boolean found = false;

        for (int i = 0; i < cars.size(); i++) {
            String[] carDetails = cars.get(i).split(",");

            if (carDetails.length > fieldIndex && carDetails[0].equals(carId)) { // Check valid index and ID
                carDetails[fieldIndex] = newValue; // Modify specific field
                cars.set(i, String.join(",", carDetails)); // Update list
                found = true;
            }
        }

        if (found) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
                for (String car : cars) {
                    writer.write(car);
                    writer.newLine();
                }
                System.out.println("Car details updated successfully!");
            } catch (IOException e) {
                System.out.println("Error updating car details: " + e.getMessage());
            }
        } else {
            System.out.println("Car ID not found.");
        }
    
}
public static void overwriteToFile(String filename, String content) {
        try (PrintWriter writer = new PrintWriter(filename)) {
            writer.print(content);
            if (!content.endsWith("\n") && !content.isEmpty()) {
                writer.println(); // Add newline if missing and content exists
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, 
                "Error saving file: " + e.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

}

    static void writeToFile(String filename, String line) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
        writer.write(line);  // Write the line to the file
        writer.newLine();  // Ensure a new line after the line is written
    } catch (IOException e) {
        System.out.println("Error writing to file: " + e.getMessage());
    }
    }
}

