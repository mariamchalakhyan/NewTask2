package org.example;

public class Subject {
    private String name;
    private double grade;
    private Professor professor;

    public Subject(String name, double grade, Professor professor) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100!");
        }
        this.name = name;
        this.grade = grade;
        this.professor = professor;
    }

    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }

    public Professor getProfessor() {
        return professor;
    }
}