import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private String usn;
    private String branch;

    // Constructor
    public Student(String name, String usn, String branch) {
        this.name = name;
        this.usn = usn;
        this.branch = branch;
    }

    // Method to display details
    public void display() {
        System.out.println("USN: " + usn + " | Name: " + name + " | Branch: " + branch);
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n--- STUDENT MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Student\n2. View All\n3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            if (choice == 1) {
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter USN: ");
                String usn = sc.nextLine();
                System.out.print("Enter Branch: ");
                String branch = sc.nextLine();
                list.add(new Student(name, usn, branch));
                System.out.println("Student Added Successfully!");
            } else if (choice == 2) {
                System.out.println("\nList of Students:");
                for (Student s : list) {
                    s.display();
                }
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}