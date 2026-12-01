
package student.management.system;
import java.util.ArrayList;
import java.util.Scanner;




public class StudentManagementSystem {

    static Scanner input = new Scanner(System.in);

    static ArrayList<Student> students = new ArrayList<>();

    static String[] subjects = {
        "Math", "English", "Physics", "Chemistry", "Biology"
    };

    static class Student {

        int id;
        String name;
        double[] grades = new double[5];

        Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        double getTotal() {
            double total = 0;

            for (double grade : grades) {
                total += grade;
            }

            return total;
        }

        double getAverage() {
            return getTotal() / grades.length;
        }

        String getResult() {
            return getAverage() >= 50 ? "Pass" : "Fail";
        }

        String getGrade() {
            double avg = getAverage();

            if (avg >= 90) return "Excellent";
            if (avg >= 80) return "Very Good";
            if (avg >= 70) return "Good";
            if (avg >= 50) return "Pass";

            return "Fail";
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Add / Update Grades");
            System.out.println("7. Student Report");
            System.out.println("8. General Report");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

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
                    updateGrades();
                    break;

                case 7:
                    studentReport();
                    break;

                case 8:
                    generalReport();
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = readInt();

        if (findStudent(id) != null) {
            System.out.println("This ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        students.add(new Student(id, name));

        System.out.println("Student added successfully!");
    }

    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.println(
                "ID: " + s.id +
                " | Name: " + s.name +
                " | Average: " + s.getAverage()
            );
        }
    }

    static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = readInt();

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
        } else {
            displayStudent(s);
        }
    }

    static void updateStudent() {

        System.out.print("Enter Student ID: ");
        int id = readInt();

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        s.name = name;

        System.out.println("Student updated successfully!");
    }

    static void deleteStudent() {

        System.out.print("Enter Student ID: ");
        int id = readInt();

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        students.remove(s);

        System.out.println("Student deleted successfully!");
    }

    static void updateGrades() {

        System.out.print("Enter Student ID: ");
        int id = readInt();

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        for (int i = 0; i < subjects.length; i++) {

            System.out.print("Enter " + subjects[i] + " Grade: ");

            double grade = readDouble();

            while (grade < 0 || grade > 100) {
                System.out.println("Grade must be between 0 and 100!");
                System.out.print("Enter grade again: ");
                grade = readDouble();
            }

            s.grades[i] = grade;
        }

        System.out.println("Grades saved successfully!");
    }

    static void studentReport() {

        System.out.print("Enter Student ID: ");
        int id = readInt();

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        displayStudent(s);

        System.out.println("\nTotal: " + s.getTotal());
        System.out.println("Average: " + s.getAverage());
        System.out.println("Final Grade: " + s.getGrade());
        System.out.println("Result: " + s.getResult());
    }

    static void generalReport() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        Student highest = students.get(0);
        Student lowest = students.get(0);

        double totalAverage = 0;
        int passed = 0;
        int failed = 0;

        for (Student s : students) {

            double avg = s.getAverage();

            totalAverage += avg;

            if (avg > highest.getAverage()) {
                highest = s;
            }

            if (avg < lowest.getAverage()) {
                lowest = s;
            }

            if (s.getResult().equals("Pass")) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("\n===== GENERAL REPORT =====");

        System.out.println("Total Students: " + students.size());

        System.out.println("Overall Average: "
                + totalAverage / students.size());

        System.out.println("Passed Students: " + passed);
        System.out.println("Failed Students: " + failed);

        System.out.println("Highest Average: "
                + highest.name + " - " + highest.getAverage());

        System.out.println("Lowest Average: "
                + lowest.name + " - " + lowest.getAverage());
    }

    static Student findStudent(int id) {

        for (Student s : students) {
            if (s.id == id) {
                return s;
            }
        }

        return null;
    }

    static void displayStudent(Student s) {

        System.out.println("\n===== STUDENT DETAILS =====");

        System.out.println("ID: " + s.id);
        System.out.println("Name: " + s.name);

        for (int i = 0; i < subjects.length; i++) {
            System.out.println(
                subjects[i] + ": " + s.grades[i]
            );
        }
    }

    static int readInt() {

        while (!input.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            input.nextLine();
        }

        int value = input.nextInt();
        input.nextLine();

        return value;
    }

    static double readDouble() {

        while (!input.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            input.nextLine();
        }

        double value = input.nextDouble();
        input.nextLine();

        return value;
    }
}

