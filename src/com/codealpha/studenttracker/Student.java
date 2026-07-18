package com.codealpha.studenttracker;

public class Student {
    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // ---------- Getters ----------
    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        return GradeCalculator.calculateGrade(marks);
    }

    // ---------- Setters ----------
    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    /**
     * Format: id,name,marks
     */
    public String toFileString() {
        return id + "," + name + "," + marks;
    }

    /**
     * Returns null if the line is malformed so the caller can skip it safely.
     */
    public static Student fromFileString(String line) {
        try {
            String[] parts = line.split(",");
            if (parts.length != 3) {
                return null;
            }
            int id = Integer.parseInt(parts[0].trim());
            String name = parts[1].trim();
            double marks = Double.parseDouble(parts[2].trim());
            return new Student(id, name, marks);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return String.format("ID: %-5d Name: %-20s Marks: %-6.2f Grade: %s",
                id, name, marks, getGrade());
    }
}
