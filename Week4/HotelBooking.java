
package week4;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

class Booking {
    int bookingId;
    String customerName;
    int days;
    double pricePerDay;

    Booking(int bookingId, String customerName,
            int days, double pricePerDay) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.days = days;
        this.pricePerDay = pricePerDay;
    }

    double calculateCost() {
        return days * pricePerDay;
    }

    void display() {
        System.out.println(bookingId + " | " + customerName
                + " | " + days + " days | Rs." + calculateCost());
    }
}

public class HotelBooking {

    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadBookings();

        int choice = 0;

        while (choice != 4) {

            System.out.println("\nHOTEL BOOKING MANAGEMENT SYSTEM");
            System.out.println("1. Add Booking");
            System.out.println("2. View Bookings");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addBooking();
                        break;

                    case 2:
                        viewBookings();
                        break;

                    case 3:
                        cancelBooking();
                        break;

                    case 4:
                        saveBookings();
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }

        sc.close();
    }

    static void addBooking() {

        try {
            System.out.print("Enter Booking ID: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Booking b : bookings) {
                if (b.bookingId == id) {
                    System.out.println("Booking ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Number of Days: ");
            int days = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Price Per Day: ");
            double price = Double.parseDouble(sc.nextLine());

            if (days <= 0 || price < 0) {
                System.out.println("Invalid days or price!");
                return;
            }

            bookings.add(new Booking(id, name, days, price));

            System.out.println("Booking added successfully!");
            System.out.println("Total Cost: Rs." + (days * price));

            saveBookings();

        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        }
    }

    static void viewBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
        } else {
            System.out.println("\nBooking ID | Name | Days | Total Cost");

            for (Booking b : bookings) {
                b.display();
            }
        }
    }

    static void cancelBooking() {

        try {
            System.out.print("Enter Booking ID to cancel: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Booking b : bookings) {
                if (b.bookingId == id) {
                    bookings.remove(b);
                    saveBookings();
                    System.out.println("Booking cancelled successfully!");
                    return;
                }
            }

            System.out.println("Booking ID not found!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid Booking ID!");
        }
    }

    static void saveBookings() {

        try {
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter("src/week4/bookings.txt"));

            for (Booking b : bookings) {
                bw.write(b.bookingId + "," + b.customerName + ","
                        + b.days + "," + b.pricePerDay);
                bw.newLine();
            }

            bw.close();
            System.out.println("Bookings saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving bookings!");
        }
    }

    static void loadBookings() {

        File file = new File("src/week4/bookings.txt");

        if (!file.exists()) {
            System.out.println("No previous bookings found.");
            return;
        }

        try {
            BufferedReader br = new BufferedReader(
                    new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                Booking b = new Booking(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        Double.parseDouble(data[3]));

                bookings.add(b);
            }

            br.close();
            System.out.println("Bookings loaded successfully!");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading bookings!");
        }
    }
}
