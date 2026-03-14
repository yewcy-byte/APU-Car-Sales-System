package com.apu.carsales;


public class Car {
    private String id;
    private String model;
    private String brand;
    private int year;
    private int price;
    private String paymentStatus;
    private String feedback;
    private String availability;
    private String salesPIC;
    private String customername;
    private String customerrating;
    private String salescomment;

    // Constructor
    public Car(String id, String model, String brand, int year, int price, String paymentStatus, String feedback, 
               String availability, String salesPIC, String customername, String customerrating, String salescomment) {
        this.id = id;
        this.model = model;
        this.brand = brand;
        this.year = year;
        this.price = price;
        this.paymentStatus = paymentStatus;
        this.feedback = feedback;
        this.availability = availability;
        this.salesPIC = salesPIC;
        this.customername = customername;
        this.customerrating = customerrating;
        this.salescomment = salescomment;
    }

    // Getters
    public String getId() { return id; } //0
    public String getModel() { return model; } //1
    public String getBrand() { return brand; } //2
    public int getYear() { return year; } //3
    public int getPrice() { return price; } //4
    public String getPaymentStatus() { return paymentStatus; } //5
    public String getFeedback() { return feedback; } //6
    public String getSalesPIC() { return salesPIC; } //7
    public String getAvailability() { return availability; } //8
    public String getCustomername() { return customername; } //9
    public String getCustomerrating() { return customerrating; } //10
    public String getSalescomment() { return salescomment; } //11

    // Setters
    public void setModel(String model) { this.model = model; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setYear(int year) { this.year = year; }
    public void setPrice(int price) { this.price = price; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
    public void setAvailability(String availability) { this.availability = availability; }
    public void setSalesPIC(String salesPIC) { this.salesPIC = salesPIC; }
    public void setCustomername(String customername) { this.customername = customername; }
    public void setCustomerrating(String customerrating) { this.customerrating = customerrating; }
    public void setSalescomment(String salescomment) { this.salescomment = salescomment; }

    // Convert Car object to String format for file storage
    public String toFileFormat() {
        return id + "," + model + "," + brand + "," + year + "," + price + "," + paymentStatus + "," + 
               feedback + "," + availability + "," + salesPIC + "," + customername + "," + customerrating + "," + salescomment;
    }

    @Override
    public String toString() {
        return "Car ID: " + id +
               ", Model: " + model +
               ", Brand: " + brand +
               ", Year: " + year +
               ", Price: $" + price +
               ", Payment Status: " + paymentStatus +
               ", Feedback: " + feedback +
               ", Availability: " + availability +
               ", Sales PIC: " + salesPIC +
               ", Customer Name: " + customername +
               ", Customer Rating: " + customerrating +
               ", Sales Comment: " + salescomment;
    }
}
