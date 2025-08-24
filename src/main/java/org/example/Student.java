package org.example;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private List<Subject> subjects = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    public void addSubject(Subject subject) {
        subjects.add(subject);
    }

    public double getAverageGrade() {
        return subjects.stream()
                .mapToDouble(Subject::getGrade)
                .average()
                .orElse(0.0);
    }

    public void showDetails() {
        System.out.println("Student: " + name);
        if (subjects.isEmpty()) {
            System.out.println("  No subjects added.");
        } else {
            for (Subject sub : subjects) {
                System.out.println("  Subject: " + sub.getName() +
                        ", Grade: " + sub.getGrade() +
                        ", Professor: " + sub.getProfessor().getName());
            }
        }
        System.out.println("  Average Grade: " + getAverageGrade());
    }

    public String getName() {
        return name;
    }
}