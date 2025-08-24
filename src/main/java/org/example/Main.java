package org.example;

public class Main {
    public static void main(String[] args) {
        // Create professors
        Professor prof1 = new Professor("Professor Harutyunyan");
        Professor prof2 = new Professor("Professor Sargsyan");

        // Create students
        Student student1 = new Student("Anna");
        Student student2 = new Student("Aram");

        // Add subjects (with grades and professors)
        try {
            student1.addSubject(new Subject("Math", 85, prof1));
            student1.addSubject(new Subject("Chemistry", 90, prof2));

            student2.addSubject(new Subject("Physics", 78, prof1));
            student2.addSubject(new Subject("Biology", -10, prof2)); // will throw exception
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Show student details
        student1.showDetails();
        student2.showDetails();
    }
}