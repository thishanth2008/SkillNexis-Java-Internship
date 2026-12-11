package phase2;

public class Student {

    // Student Attributes
    int rollNo;
    String name;
    int age;
    String department;
    String college;
    double marks;

    // Constructor
    Student(int rollNo, String name, int age,
            String department, String college, double marks) {

        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.department = department;
        this.college = college;
        this.marks = marks;
    }

    // Method to display student information
    void displayInfo() {

        System.out.println("================================");
        System.out.println("       STUDENT INFORMATION");
        System.out.println("================================");

        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Age         : " + age);
        System.out.println("Department  : " + department);
        System.out.println("College     : " + college);
        System.out.println("Marks       : " + marks);
    }

    // Method to calculate grade
    void calculateGrade() {

        if (marks >= 90) {
            System.out.println("Grade       : A+");
        }
        else if (marks >= 80) {
            System.out.println("Grade       : A");
        }
        else if (marks >= 70) {
            System.out.println("Grade       : B");
        }
        else if (marks >= 50) {
            System.out.println("Grade       : C");
        }
        else {
            System.out.println("Grade       : Fail");
        }
    }

    // Main Method
    public static void main(String[] args) {

        Student s1 = new Student(101, "Thishanth", 19,
                "Computer Science",
                "Panimalar Engineering College", 92.5);

        Student s2 = new Student(102, "Arun", 19,
                "Information Technology",
                "Panimalar Engineering College", 85.0);

        Student s3 = new Student(103, "Rahul", 20,
                "Electronics",
                "Panimalar Engineering College", 76.5);

        s1.displayInfo();
        s1.calculateGrade();

        s2.displayInfo();
        s2.calculateGrade();

        s3.displayInfo();
        s3.calculateGrade();
    }


	}


