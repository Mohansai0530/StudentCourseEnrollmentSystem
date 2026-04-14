package com.student.service;

import com.student.model.Student;
import java.util.HashSet;
import java.util.Iterator;

public class IteratorService {

    public void traverseWithIterator(HashSet<Student> hashSet) {
        System.out.println("\n--- Iterator Traversal ---");
        Iterator<Student> iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            System.out.println(student);
        }
    }
}