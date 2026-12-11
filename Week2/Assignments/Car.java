
package phase2;

public class Car extends Vehicle {

    int numberOfDoors;

    Car(String brand, String model, int speed, int numberOfDoors) {
        super(brand, model, speed);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    void start() {
        System.out.println("Car is starting with a key...");
    }

    void displayCarDetails() {
        displayDetails();
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}
