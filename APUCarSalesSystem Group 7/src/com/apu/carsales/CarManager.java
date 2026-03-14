
package com.apu.carsales;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class CarManager {

    public static void addCar(Scanner scanner) {
        String id = scanner.nextLine();
        String model = scanner.nextLine();
        String brand = scanner.nextLine();
        int year = scanner.nextInt();
        int price = scanner.nextInt();
        scanner.nextLine();
        String paymentStatus = scanner.nextLine();
        String feedback = scanner.nextLine();
        String salesPIC = scanner.nextLine();
        String availability = scanner.nextLine(); 
        String customername = scanner.nextLine();        
        String customerrating = scanner.nextLine();      
        String salescomment = scanner.nextLine();   
        
        List<Car> cars = FileHandler.readCarsFromFile("cars.txt");
        cars.add(new Car(id, model, brand, year, price, paymentStatus, feedback, availability, salesPIC, customername, customerrating, salescomment ));
        List<String> carLines = new ArrayList<>();
        for (Car car : cars) {
            carLines.add(car.toFileFormat());
        }
        FileHandler.overwriteToFile("cars.txt", String.join("\n", carLines));

    }
       


    
public static void deleteCar(Scanner scanner) {
    List<Car> cars = FileHandler.readCarsFromFile("cars.txt");
    System.out.println("\nList of all cars:");
    
    if (cars.isEmpty()) {
        System.out.println("No cars available.");
        return;
    }
    
    for (Car car : cars) {
        System.out.println(car.toString());
    }

    System.out.print("Enter car ID to delete: ");
    String carId = scanner.nextLine();

    boolean removed = cars.removeIf(car -> car.getId().equals(carId));

    if (removed) {
     List<String> carLines = new ArrayList<>();
     for (Car car : cars) {
         carLines.add(car.toFileFormat());
     }
     FileHandler.overwriteToFile("cars.txt", String.join("\n", carLines));

        System.out.println("Car deleted successfully!");
    } else {
        System.out.println("No car found with ID: " + carId);
    }
}


    public static void editCar(Scanner scanner) {
    List<Car> cars = FileHandler.readCarsFromFile("cars.txt");
    System.out.print("Enter car ID to edit: ");
    String carId = scanner.nextLine();

    boolean found = false;

    for (Car car : cars) {
        if (car.getId().equals(carId)) {
            found = true;

            System.out.print("Enter new model (or press Enter to keep current): ");
            String model = scanner.nextLine();
            if (!model.isEmpty()) car.setModel(model);

            System.out.print("Enter new brand (or press Enter to keep current): ");
            String brand = scanner.nextLine();
            if (!brand.isEmpty()) car.setBrand(brand);

           System.out.print("Enter new year (or press Enter to keep current): ");
            String yearStr = scanner.nextLine();
            if (!yearStr.isEmpty()) {
                try {
                    int year = Integer.parseInt(yearStr);
                    car.setYear(year);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Year must be a number.");
                }
            }

            System.out.print("Enter new price (or press Enter to keep current): ");
            String priceStr = scanner.nextLine();
            if (!priceStr.isEmpty()) {
                try {
            int price = Integer.parseInt(priceStr);
                    car.setPrice(price);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Price must be a valid number.");
                }
            }


            System.out.print("Enter new payment status [yes/no] (or press Enter to keep current): ");
            String paymentStatus = scanner.nextLine();
            if (!paymentStatus.isEmpty()) car.setPaymentStatus(paymentStatus);

            System.out.print("Enter new feedback (or press Enter to keep current): ");
            String feedback = scanner.nextLine();
            if (!feedback.isEmpty()) car.setFeedback(feedback);

            System.out.print("Enter new availability [available/booked/paid/cancel] (or press Enter to keep current): ");
            String availability = scanner.nextLine();
            if (!availability.isEmpty()) car.setAvailability(availability);

            System.out.print("Enter new Sales PIC (or press Enter to keep current): ");
            String salesPIC = scanner.nextLine();
            if (!salesPIC.isEmpty()) car.setSalesPIC(salesPIC);

            System.out.print("Enter new Customer Name (or press Enter to keep current): ");
            String customername = scanner.nextLine();
            if (!customername.isEmpty()) car.setCustomername(customername);

            System.out.print("Enter new Customer Rating [1-5](or press Enter to keep current): ");
            String customerrating = scanner.nextLine();
            if (!customerrating.isEmpty()) car.setCustomerrating(customerrating);

            System.out.print("Enter new Sales Comment (or press Enter to keep current): ");
            String salescomment = scanner.nextLine();
            if (!salescomment.isEmpty()) car.setSalescomment(salescomment);

            break;
        }
    }

   if (found) {
    List<String> updatedLines = new ArrayList<>();
    for (Car car : cars) {
        updatedLines.add(car.toFileFormat());
    }
    FileHandler.overwriteToFile("cars.txt", String.join("\n", updatedLines));
    System.out.println("Car details updated successfully!");
} else {
    System.out.println("Car ID not found!");
}
    }
    }
