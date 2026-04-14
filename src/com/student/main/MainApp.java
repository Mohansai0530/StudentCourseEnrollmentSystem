package com.student.main;

import com.student.model.Student;
import com.student.service.ArrayListService;
import com.student.service.DuplicateService;
import com.student.service.HashSetService;
import com.student.service.IteratorService;
import com.student.service.LinkedHashSetService;
import com.student.service.LinkedListService;

public class MainApp {

    public static void main(String[] args) {

        // ── Part 2: ArrayList 
        ArrayListService arrayListService = new ArrayListService();
        arrayListService.addStudents();
        arrayListService.displayStudents();

        // ── Part 3: Duplicate Handling 
        System.out.println("\n--- Duplicate Check ---");
        DuplicateService duplicateService = new DuplicateService();
        for (Student s : arrayListService.getStudentList()) {
            duplicateService.addStudent(s);
        }
        // Try adding a duplicate (ID 101 already exists)
        duplicateService.addStudent(new Student(101, "Goutham", "Java Programming"));
        // Add a new unique student
        duplicateService.addStudent(new Student(106, "Kesava", "Cybersecurity"));
        duplicateService.displayStudents();

        // ── Part 4: LinkedList
        System.out.println("\n--- LinkedList Operations ---");
        LinkedListService linkedListService = new LinkedListService();
        linkedListService.convertFromArrayList(arrayListService.getStudentList());
        linkedListService.addAtBeginning(new Student(100, "Vamshi", "DevOps"));
        linkedListService.removeLastElement();
        linkedListService.displayStudents();

        // ── Part 5: HashSet─
        HashSetService hashSetService = new HashSetService();
        hashSetService.addStudents(arrayListService.getStudentList());
        hashSetService.displayStudents();

        // ── Part 6: LinkedHashSet 
        LinkedHashSetService linkedHashSetService = new LinkedHashSetService();
        linkedHashSetService.addStudents(arrayListService.getStudentList());
        linkedHashSetService.displayStudents();

        // ── Part 7: Iterator 
        IteratorService iteratorService = new IteratorService();
        iteratorService.traverseWithIterator(hashSetService.getHashSet());

        System.out.println("\n=== Program Complete ===");
    }
}