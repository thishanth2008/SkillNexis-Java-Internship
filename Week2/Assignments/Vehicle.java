
package phase2;

public class Vehicle {

    String brand;
    String model;
    int speed;

    // Constructor
    Vehicle(String brand, String model, int speed) {
        this.brand = brand;
        this.model = model;
        this.speed = speed;
    }

    // Method to display vehicle details
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Speed: " + speed + " km/h");
    }

    // Method to start vehicle
    void start() {
        System.out.println("Vehicle is starting...");
    }
}
