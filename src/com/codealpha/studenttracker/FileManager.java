package com.codealpha.studenttracker;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileManager {

    private final String fileName;

    // Constructor
    public FileManager(String fileName) {
        this.fileName = fileName;
    }

    // Save Student List
    public void saveStudents(List<Student> students) {

        try (FileWriter writer = new FileWriter(fileName)) {

            for (Student student : students) {

                writer.write(
                        student.getId() + "," +
                                student.getName() + "," +
                                student.getMarks() + "\n"
                );

            }

            System.out.println("Students saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving file: " + e.getMessage());

        }

    }

    // Load Student List
    public List<Student> loadStudents() {

        List<Student> students = new ArrayList<>();

        File file = new File(fileName);

        if (!file.exists()) {
            return students;
        }

        try (Scanner scanner = new Scanner(file)) {

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();

                String[] data = line.split(",");

                if (data.length != 3)
                    continue;

                int id = Integer.parseInt(data[0]);

                String name = data[1];

                double marks = Double.parseDouble(data[2]);

                students.add(new Student(id, name, marks));

            }

        } catch (Exception e) {

            System.out.println("Error loading file: " + e.getMessage());

        }

        return students;

    }

}