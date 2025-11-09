package com.example.hibernatecrud;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        StudentCRUD crud = new StudentCRUD();

        // Create
        crud.createStudent(new Student("John Doe", "john@example.com"));

        // Read
        List<Student> students = crud.readStudents();
        for (Student s : students) System.out.println(s);

        // Update
        if (!students.isEmpty()) {
            crud.updateStudent(students.get(0).getId(), "John Updated");
        }

        // Delete
        if (!students.isEmpty()) {
            crud.deleteStudent(students.get(0).getId());
        }
    }
}
