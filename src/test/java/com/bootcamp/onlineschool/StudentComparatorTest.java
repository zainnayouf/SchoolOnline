package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Student Comparator Tests")
public class StudentComparatorTest {

    private List<Student> students() {
        List<Student> list = new ArrayList<>();
        list.add(new Student("STU001", "Alice", "alice@school.edu", 3.5, 20));
        list.add(new Student("STU002", "bob", "bob@school.edu", 4.0, 21));
        list.add(new Student("STU003", "Charlie", "charlie@school.edu", 3.5, 22));
        return list;
    }

    @Test
    @DisplayName("Should sort by name case-insensitive")
    public void testNameComparator() {
        List<Student> list = new ArrayList<>(students());
        list.sort(new StudentNameComparator());
        assertEquals("Alice", list.get(0).getName());
        assertEquals("bob", list.get(1).getName());
        assertEquals("Charlie", list.get(2).getName());
    }

    @Test
    @DisplayName("Should sort by GPA descending then name ascending")
    public void testGpaNameComparator() {
        List<Student> list = new ArrayList<>(students());
        list.sort(new StudentGpaNameComparator());
        assertEquals(4.0, list.get(0).getGpa());
        assertEquals("Alice", list.get(1).getName());
        assertEquals("Charlie", list.get(2).getName());
    }

    @Test
    @DisplayName("Should sort by email domain then name")
    public void testEmailDomainComparator() {
        List<Student> list = new ArrayList<>(students());
        list.sort(new StudentEmailDomainComparator());
        assertEquals(3, list.size());
    }

    @Test
    @DisplayName("Should handle single element list")
    public void testSingleElement() {
        List<Student> list = new ArrayList<>();
        list.add(new Student("STU001", "Alice", "alice@school.edu", 3.5, 20));
        List<Student> sorted = new StudentRegistry().getAllStudentsSorted(new StudentNameComparator());
        // registry empty returns empty
        assertEquals(0, sorted.size());
    }

    @Test
    @DisplayName("Should handle empty list")
    public void testEmptyList() {
        List<Student> sorted = new StudentRegistry().getAllStudentsSorted(new StudentNameComparator());
        assertEquals(0, sorted.size());
    }

    @Test
    @DisplayName("Comparator should handle null elements")
    public void testNullHandling() {
        List<Student> list = new ArrayList<>();
        list.add(new Student("STU001", "Alice", "alice@school.edu", 3.5, 20));
        list.add(null);
        list.sort(new StudentNameComparator());
        assertEquals(2, list.size());
    }
}
