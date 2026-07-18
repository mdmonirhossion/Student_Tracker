package com.codealpha.studenttracker;

import java.util.List;
import java.util.Optional;

public class Report {
    public void printAllStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n---------------------------------------------------------------");
        System.out.printf("%-5s %-20s %-8s %-6s%n", "ID", "Name", "Marks", "Grade");
        System.out.println("---------------------------------------------------------------");
        for (Student s : students) {
            System.out.printf("%-5d %-20s %-8.2f %-6s%n",
                    s.getId(), s.getName(), s.getMarks(), s.getGrade());
        }
        System.out.println("---------------------------------------------------------------");
    }

    public void printClassSummary(StudentManager manager) {
        System.out.println("\n================= CLASS SUMMARY REPORT =================");
        System.out.println("Total Students : " + manager.getTotalStudents());

        Optional<Student> highest = manager.getHighestScorer();
        Optional<Student> lowest = manager.getLowestScorer();

        if (highest.isPresent() && lowest.isPresent()) {
            System.out.println("Highest Scorer : " + highest.get());
            System.out.println("Lowest Scorer  : " + lowest.get());
            System.out.printf("Average Marks  : %.2f%n", manager.getAverageMarks());
        } else {
            System.out.println("No records available for summary.");
        }
        System.out.println("==========================================================");
    }
}
