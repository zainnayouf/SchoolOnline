package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import java.util.Comparator;

public class StudentNameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        if (s1 == null && s2 == null) {
            return 0;
        }
        if (s1 == null) {
            return 1;
        }
        if (s2 == null) {
            return -1;
        }
        return s1.getName().compareToIgnoreCase(s2.getName());
    }
}
