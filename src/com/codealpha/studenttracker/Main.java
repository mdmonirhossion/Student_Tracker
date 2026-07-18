package com.codealpha.studenttracker;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputValidator input = new InputValidator(scanner);
        StudentManager manager = new StudentManager("students.txt");
        Report report = new Report();

        boolean running = true;

        System.out.println("=====================================================");
        System.out.println(" Student Grade Tracker (Console App)");
        System.out.println("=====================================================");

        while (running) {
            printMenu();
            int choice = input.readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent(manager, input);
                    break;
                case 2:
                    report.printAllStudents(manager.getAllStudents());
                    break;
                case 3:
                    searchStudent(manager, input);
                    break;
                case 4:
                    updateStudent(manager, input);
                    break;
                case 5:
                    deleteStudent(manager, input);
                    break;
                case 6:
                    report.printClassSummary(manager);
                    break;
                case 7:
                    manager.saveToFile();
                    System.out.println("Data saved to students.txt successfully.");
                    break;
                case 0:
                    manager.saveToFile();
                    System.out.println("Data saved. Exiting program. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please select a valid option (0-7).");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n---------------- Menu List ----------------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student (by ID or Name)");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Class Summary Report");
        System.out.println("7. Save Data");
        System.out.println("0. Exit");
        System.out.println("---------------------------------------");
    }

    private static void addStudent(StudentManager manager, InputValidator input) {
        int id = input.readInt("Enter Student ID: ");
        if (manager.isIdTaken(id)) {
            System.out.println("A student with this ID already exists. Try updating instead.");
            return;
        }
        String name = input.readNonEmptyString("Enter Student Name: ");
        double marks = input.readDouble("Enter Marks (0-100): ");

        manager.addStudent(new Student(id, name, marks));
        System.out.println("Student added successfully.");
    }

    private static void searchStudent(StudentManager manager, InputValidator input) {
        System.out.println("Search by: 1. ID   2. Name");
        int mode = input.readInt("Enter choice: ");

        if (mode == 1) {
            int id = input.readInt("Enter Student ID: ");
            Optional<Student> found = manager.searchById(id);
            if (found.isPresent()) {
                System.out.println(found.get());
            } else {
                System.out.println("No student found with ID " + id);
            }
        } else if (mode == 2) {
            String name = input.readNonEmptyString("Enter Student Name: ");
            List<Student> results = manager.searchByName(name);
            if (results.isEmpty()) {
                System.out.println("No student found with name matching \"" + name + "\"");
            } else {
                results.forEach(System.out::println);
            }
        } else {
            System.out.println("Invalid choice.");
        }
    }

    private static void updateStudent(StudentManager manager, InputValidator input) {
        int id = input.readInt("Enter Student ID to update: ");
        if (!manager.isIdTaken(id)) {
            System.out.println("No student found with ID " + id);
            return;
        }
        String name = input.readNonEmptyString("Enter new Name: ");
        double marks = input.readDouble("Enter new Marks (0-100): ");

        boolean updated = manager.updateStudent(id, name, marks);
        System.out.println(updated ? "Student updated successfully." : "Update failed.");
    }

    private static void deleteStudent(StudentManager manager, InputValidator input) {
        int id = input.readInt("Enter Student ID to delete: ");
        boolean deleted = manager.deleteStudent(id);
        System.out.println(deleted ? "Student deleted successfully." : "No student found with ID " + id);
    }
}
