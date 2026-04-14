package com.student.service;

import com.student.model.Student;
import java.util.ArrayList;

public class ArrayListService {

    private ArrayList<Student> studentList = new ArrayList<>();

    public void addStudents() {
        studentList.add(new Student(101, "Mohan",   "Java Programming"));
        studentList.add(new Student(102, "Sai",     "Data Structures"));
        studentList.add(new Student(103, "Avinash", "Web Development"));
        studentList.add(new Student(104, "Tiru",   "Machine Learning"));
        studentList.add(new Student(105, "Venkat",     "Cloud Computing"));
    }

    public void displayStudents() {
        System.out.println("\n--- ArrayList ---");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    public ArrayList<Student> getStudentList() {
        return studentList;
    }
}