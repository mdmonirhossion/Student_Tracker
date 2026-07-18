package com.codealpha.studenttracker;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentManager {
    private List<Student> students;
    private final FileManager fileManager;

    public StudentManager(String fileName) {
        this.fileManager = new FileManager(fileName);
        this.students = fileManager.loadStudents();
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public boolean isIdTaken(int id) {
        return students.stream().anyMatch(s -> s.getId() == id);
    }

    public void addStudent(Student student) {
        students.add(student);
        fileManager.saveStudents(students);
    }

    public Optional<Student> searchById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst();
    }

    public List<Student> searchByName(String name) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name) || s.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }

    public boolean updateStudent(int id, String newName, double newMarks) {
        Optional<Student> found = searchById(id);
        if (found.isPresent()) {
            Student s = found.get();
            s.setName(newName);
            s.setMarks(newMarks);
            fileManager.saveStudents(students);
            return true;
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) {
            fileManager.saveStudents(students);
        }
        return removed;
    }

    public Optional<Student> getHighestScorer() {
        return students.stream().max((a, b) -> Double.compare(a.getMarks(), b.getMarks()));
    }

    public Optional<Student> getLowestScorer() {
        return students.stream().min((a, b) -> Double.compare(a.getMarks(), b.getMarks()));
    }

    public double getAverageMarks() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (Student s : students) {
            total += s.getMarks();
        }
        return total / students.size();
    }

    public int getTotalStudents() {
        return students.size();
    }

    public void saveToFile() {
        fileManager.saveStudents(students);
    }
}

