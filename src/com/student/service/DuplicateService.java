package com.student.service;

import com.student.model.Student;
import java.util.ArrayList;

public class DuplicateService {

    private ArrayList<Student> studentList = new ArrayList<>();

    public void addStudent(Student newStudent) {
        for (Student s : studentList) {
            if (s.getId() == newStudent.getId()) {
                System.out.println("Duplicate not added! Student with ID "
                        + newStudent.getId() + " already exists.");
                return;
            }
        }
        studentList.add(newStudent);
        System.out.println("Added: " + newStudent);
    }

    public void displayStudents() {
        System.out.println("\n--- Duplicate Check Results ---");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    public ArrayList<Student> getStudentList() {
        return studentList;
    }
}