package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import java.util.Comparator;

public class StudentEmailDomainComparator implements Comparator<Student> {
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
        String domain1 = extractDomain(s1.getEmail());
        String domain2 = extractDomain(s2.getEmail());
        int cmp = domain1.compareToIgnoreCase(domain2);
        if (cmp != 0) {
            return cmp;
        }
        return s1.getName().compareToIgnoreCase(s2.getName());
    }

    private String extractDomain(String email) {
        if (email == null || !email.contains("@")) {
            return "";
        }
        return email.substring(email.lastIndexOf('@') + 1);
    }
}
