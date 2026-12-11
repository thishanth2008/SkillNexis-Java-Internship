
package phase2;

public class Bike extends Vehicle {

    boolean hasGear;

    Bike(String brand, String model, int speed, boolean hasGear) {
        super(brand, model, speed);
        this.hasGear = hasGear;
    }

    @Override
    void start() {
        System.out.println("Bike is starting with a self-start button...");
    }

    void displayBikeDetails() {
        displayDetails();
        System.out.println("Has Gear: " + hasGear);
    }
}
