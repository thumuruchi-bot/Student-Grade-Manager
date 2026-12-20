

import java.util.ArrayList;
import java.util.Scanner;
class Student {
    String name;
    int rollNumber;
    int[] marks = new int[5];

    Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    
    int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    
    double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    
    String calculateGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 90)
            return "A";
        else if (percentage >= 75)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 40)
            return "D";
        else
            return "F";
    }
}


public class StudentGradeManager {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    
    static int readInteger(String message) {
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                return value;
            } else {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
            }
        }
    }

    
    static void addStudent() {
        sc.nextLine();

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        int rollNumber = readInteger("Enter roll number: ");

        
        for (Student s : students) {
            if (s.rollNumber == rollNumber) {
                System.out.println("Duplicate roll number not allowed!");
                return;
            }
        }

        int[] marks = new int[5];

        for (int i = 0; i < 5; i++) {
            while (true) {
                int mark = readInteger(
                    "Enter marks for subject " + (i + 1) + ": ");

                if (mark >= 0 && mark <= 100) {
                    marks[i] = mark;
                    break;
                } else {
                    System.out.println(
                        "Marks must be between 0 and 100!");
                }
            }
        }

        students.add(new Student(name, rollNumber, marks));
        System.out.println("Student added successfully!");
    }

    
    static void displayReport() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n========== STUDENT REPORT ==========");
        System.out.printf("%-15s %-10s %-10s %-12s %-8s%n",
                "Name", "Roll No", "Total", "Percentage", "Grade");

        for (Student s : students) {
            System.out.printf("%-15s %-10d %-10d %-12.2f %-8s%n",
                    s.name,
                    s.rollNumber,
                    s.calculateTotal(),
                    s.calculatePercentage(),
                    s.calculateGrade());
        }

       
        Student topper = students.get(0);

        for (Student s : students) {
            if (s.calculateTotal() > topper.calculateTotal()) {
                topper = s;
            }
        }

        System.out.println("\nClass Topper: " + topper.name);
        System.out.println("Roll Number: " + topper.rollNumber);
        System.out.println("Total Marks: " + topper.calculateTotal());
    }

    
    static void searchStudent() {
        int rollNumber = readInteger("Enter roll number to search: ");

        for (Student s : students) {
            if (s.rollNumber == rollNumber) {
                System.out.println("\nStudent Found!");
                System.out.println("Name: " + s.name);
                System.out.println("Roll Number: " + s.rollNumber);
                System.out.println("Total: " + s.calculateTotal());
                System.out.println("Percentage: "
                        + s.calculatePercentage());
                System.out.println("Grade: " + s.calculateGrade());
                return;
            }
        }

        System.out.println("Student not found!");
    }

    
    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDENT GRADE MANAGER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Report");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            int choice = readInteger("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayReport();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
