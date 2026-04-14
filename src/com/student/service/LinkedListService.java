package com.student.service;

import com.student.model.Student;
import java.util.ArrayList;
import java.util.LinkedList;

public class LinkedListService {

    private LinkedList<Student> linkedList = new LinkedList<>();

    public void convertFromArrayList(ArrayList<Student> arrayList) {
        linkedList.addAll(arrayList);
    }

    public void addAtBeginning(Student student) {
        linkedList.addFirst(student);
        System.out.println("Added at beginning: " + student);
    }

    public void removeLastElement() {
        if (!linkedList.isEmpty()) {
            Student removed = linkedList.removeLast();
            System.out.println("Removed last element: " + removed);
        } else {
            System.out.println("LinkedList is empty. Nothing to remove.");
        }
    }

    public void displayStudents() {
        System.out.println("\n--- LinkedList ---");
        for (Student s : linkedList) {
            System.out.println(s);
        }
    }

    public LinkedList<Student> getLinkedList() {
        return linkedList;
    }
}