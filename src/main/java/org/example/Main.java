package org.example;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Set<Student> students = new HashSet<>();

        students.add(new Student("Иван", "A1", 1, new int[]{4, 5, 3}));
        students.add(new Student("Петр", "A1", 1, new int[]{2, 2, 3}));
        students.add(new Student("Анна", "B1", 2, new int[]{5, 5, 5}));

        System.out.println("До удаления:");
        StudentService.printStudents(students, 1);

        StudentService.removeStudents(students);

        System.out.println("После удаления:");
        StudentService.printStudents(students, 1);

        StudentService.promoteStudents(students);

        System.out.println("После перевода:");
        StudentService.printStudents(students, 2);
    }
}