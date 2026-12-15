package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import java.util.Comparator;

public class StudentGpaNameComparator implements Comparator<Student> {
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
        int cmp = Double.compare(s2.getGpa(), s1.getGpa());
        if (cmp != 0) {
            return cmp;
        }
        return s1.getName().compareToIgnoreCase(s2.getName());
    }
}
