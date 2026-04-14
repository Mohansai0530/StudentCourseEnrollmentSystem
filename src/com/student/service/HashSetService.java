package com.student.service;

import com.student.model.Student;
import java.util.ArrayList;
import java.util.HashSet;

public class HashSetService {

    private HashSet<Student> hashSet = new HashSet<>();

    public void addStudents(ArrayList<Student> studentList) {
        hashSet.addAll(studentList);
    }

    public void displayStudents() {
        System.out.println("\n--- HashSet (Unordered) ---");
        for (Student s : hashSet) {
            System.out.println(s);
        }
    }

    public HashSet<Student> getHashSet() {
        return hashSet;
    }
}