
package phase2;

public class VehicleDemo {

    public static void main(String[] args) {

        Car car = new Car("Toyota", "Innova", 120, 4);

        System.out.println("===== CAR DETAILS =====");
        car.displayCarDetails();
        car.start();

        System.out.println();

        Bike bike = new Bike("Yamaha", "R15", 100, true);

        System.out.println("===== BIKE DETAILS =====");
        bike.displayBikeDetails();
        bike.start();
    }
}
