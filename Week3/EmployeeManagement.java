
package week3;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println(id + " | " + name + " | "
                + department + " | " + salary);
    }
}

public class EmployeeManagement {

    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = 0;

        while (choice != 5) {

            System.out.println("\nEMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Save Employees");
            System.out.println("4. Load Employees");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        displayEmployees();
                        break;

                    case 3:
                        saveEmployees();
                        break;

                    case 4:
                        loadEmployees();
                        break;

                    case 5:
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

    static void addEmployee() {

        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            if (salary < 0) {
                System.out.println("Salary cannot be negative!");
                return;
            }

            employees.add(new Employee(id, name, department, salary));

            System.out.println("Employee added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter correct values.");
        }
    }

    static void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
        } else {
            System.out.println("\nID | Name | Department | Salary");

            for (Employee emp : employees) {
                emp.display();
            }
        }
    }

    static void saveEmployees() {

        try {
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter("src/week3/employees.txt"));

            for (Employee emp : employees) {
                bw.write(emp.id + "," + emp.name + ","
                        + emp.department + "," + emp.salary);
                bw.newLine();
            }

            bw.close();

            System.out.println("Employee data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving employee data.");
        }
    }

    static void loadEmployees() {

        employees.clear();

        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("src/week3/employees.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                Employee emp = new Employee(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Double.parseDouble(data[3]));

                employees.add(emp);
            }

            br.close();

            System.out.println("Employee data loaded successfully!");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading employee data.");
        }
    }
}
