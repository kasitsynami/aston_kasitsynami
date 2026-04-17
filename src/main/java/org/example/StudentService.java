package org.example;

import java.util.Set;
import java.util.Iterator;

public class StudentService {

    // удалить студентов со средним баллом < 3
    public static void removeStudents(Set<Student> students) {
        Iterator<Student> it = students.iterator();

        while (it.hasNext()) {
            Student s = it.next();
            if (s.getAverageGrade() < 3) {
                it.remove();
            }
        }
    }

    // перевести на следующий курс
    public static void promoteStudents(Set<Student> students) {
        for (Student s : students) {
            if (s.getAverageGrade() >= 3) {
                s.course++;
            }
        }
    }

    // вывести студентов по курсу
    public static void printStudents(Set<Student> students, int course) {
        for (Student s : students) {
            if (s.course == course) {
                System.out.println(s.name);
            }
        }
    }
}
