package com.student.service;

import com.student.model.Student;
import java.util.ArrayList;
import java.util.LinkedHashSet;

public class LinkedHashSetService {

    private LinkedHashSet<Student> linkedHashSet = new LinkedHashSet<>();

    public void addStudents(ArrayList<Student> studentList) {
        linkedHashSet.addAll(studentList);
    }

    public void displayStudents() {
        System.out.println("\n--- LinkedHashSet (Insertion Order Maintained) ---");
        for (Student s : linkedHashSet) {
            System.out.println(s);
        }
    }

    public LinkedHashSet<Student> getLinkedHashSet() {
        return linkedHashSet;
    }
}