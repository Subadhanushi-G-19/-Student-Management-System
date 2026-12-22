
import java.util.ArrayList;
import java.util.Scanner;

class Student {

    int id;
    String name;
    String department;
    int marks;

    Student(int id, String name, String department, int marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }
}

public class StudentManagement {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("    STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Calculate Average Marks");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");
            choice = readInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    calculateAverage();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }

    // Read integer safely
    static int readInt() {

        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.nextLine();
        }

        int value = sc.nextInt();
        sc.nextLine();

        return value;
    }

    // 1. Add Student
    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = readInt();

        for (Student s : students) {
            if (s.id == id) {
                System.out.println("Student ID Already Exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = readInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100!");
            return;
        }

        students.add(new Student(id, name, department, marks));

        System.out.println("Student Added Successfully!");
    }

    // 2. View Students
    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        System.out.println("\n----- STUDENT DETAILS -----");

        for (Student s : students) {

            System.out.println("Student ID: " + s.id);
            System.out.println("Name: " + s.name);
            System.out.println("Department: " + s.department);
            System.out.println("Marks: " + s.marks);
            System.out.println("---------------------------");
        }
    }

    // 3. Search Student
    static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = readInt();

        for (Student s : students) {

            if (s.id == id) {

                System.out.println("\nStudent Found!");
                System.out.println("ID: " + s.id);
                System.out.println("Name: " + s.name);
                System.out.println("Department: " + s.department);
                System.out.println("Marks: " + s.marks);

                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // 4. Update Student
    static void updateStudent() {

        System.out.print("Enter Student ID to Update: ");
        int id = readInt();

        for (Student s : students) {

            if (s.id == id) {

                System.out.print("Enter New Name: ");
                String name = sc.nextLine();

                System.out.print("Enter New Department: ");
                String department = sc.nextLine();

                System.out.print("Enter New Marks: ");
                int marks = readInt();

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid Marks!");
                    return;
                }

                s.name = name;
                s.department = department;
                s.marks = marks;

                System.out.println("Student Updated Successfully!");

                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // 5. Delete Student
    static void deleteStudent() {

        System.out.print("Enter Student ID to Delete: ");
        int id = readInt();

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).id == id) {

                students.remove(i);

                System.out.println("Student Deleted Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // 6. Calculate Average
    static void calculateAverage() {

        if (students.isEmpty()) {
            System.out.println("No Student Records Available!");
            return;
        }

        int total = 0;

        for (Student s : students) {
            total += s.marks;
        }

        double average = (double) total / students.size();

        System.out.println("Total Students: " + students.size());
        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
    }
}
