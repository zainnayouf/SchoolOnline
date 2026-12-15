package com.bootcamp.onlineschool.model;

import com.bootcamp.onlineschool.model.Course;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {

    private Student student;

    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", "john@school.edu",23);
    }

    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        assertTrue(student.isValidEmail());

        Student invalidStudent = new Student("STU002", "Jane Doe", "invalid-email",22);
        assertFalse(invalidStudent.isValidEmail());
    }

    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());

        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());

        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }

    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");

        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }

    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();

        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.80"));
    }

    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu",22);
        Student student3 = new Student("STU002", "John Doe", "john@school.edu",23);

        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }

    @Test
    @DisplayName("Should accept valid age values")
    public void testValidAge() {
        student.setAge(16);
        assertEquals(16, student.getAge());

        student.setAge(50);
        assertEquals(50, student.getAge());

        student.setAge(100);
        assertEquals(100, student.getAge());
    }

    @Test
    @DisplayName("Should throw exception for invalid age values")
    public void testInvalidAge() {
        assertThrows(IllegalArgumentException.class, () -> student.setAge(15));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(101));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(-5));
    }

    @Test
    @DisplayName("Should throw exception when constructing with invalid age")
    public void testConstructorInvalidAge() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student("STU002", "Jane", "jane@school.edu", 15));
    }

    @Test
    @DisplayName("Should update age through setter")
    public void testAgeSetterUpdate() {
        student.setAge(30);
        assertEquals(30, student.getAge());

        student.setAge(45);
        assertEquals(45, student.getAge());
    }

    @Test
    @DisplayName("Should accept only school.edu emails")
    public void testSchoolEmailDomain() {
        assertTrue(student.isValidEmail());

        assertFalse(new Student("STU002", "Jane", "student@gmail.com",20).isValidEmail());
        assertFalse(new Student("STU003", "Jane", "student@school.com",20).isValidEmail());
        assertFalse(new Student("STU004", "Jane", "invalid",20).isValidEmail());
    }

    @Test
    @DisplayName("Should enroll in courses and calculate total credits")
    public void testEnrollInCourse() {
        Course math = new Course("C101", "Math", 3);
        Course science = new Course("C102", "Science", 4);

        student.enrollInCourse(math);
        student.enrollInCourse(science);

        assertEquals(2, student.getEnrolledCourses().size());
        assertEquals(7, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should prevent duplicate enrollment")
    public void testDuplicateEnrollment() {
        Course math = new Course("C101", "Math", 3);

        student.enrollInCourse(math);
        student.enrollInCourse(math);

        assertEquals(1, student.getEnrolledCourses().size());
    }

    @Test
    @DisplayName("Should drop an enrolled course")
    public void testDropCourse() {
        Course math = new Course("C101", "Math", 3);
        Course science = new Course("C102", "Science", 4);

        student.enrollInCourse(math);
        student.enrollInCourse(science);

        assertTrue(student.dropCourse("C101"));
        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(4, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should return false when dropping non-existent course")
    public void testDropNonExistentCourse() {
        assertFalse(student.dropCourse("C999"));
    }

    @Test
    @DisplayName("Should calculate perfect GPA")
    public void testPerfectGpa() {
        Course math = new Course("C101", "Math", 3);
        Course science = new Course("C102", "Science", 4);

        Map<Course, String> grades = new HashMap<>();
        grades.put(math, "A");
        grades.put(science, "A");

        student.calculateGpa(grades);
        assertEquals(4.0, student.getGpa());
    }

    @Test
    @DisplayName("Should calculate mixed GPA weighted by credits")
    public void testMixedGpa() {
        Course math = new Course("C101", "Math", 3);
        Course science = new Course("C102", "Science", 2);

        Map<Course, String> grades = new HashMap<>();
        grades.put(math, "A");
        grades.put(science, "B");

        student.calculateGpa(grades);
        assertEquals(3.6, student.getGpa());
    }

    @Test
    @DisplayName("Should handle invalid grades gracefully")
    public void testInvalidGrade() {
        Course math = new Course("C101", "Math", 3);

        Map<Course, String> grades = new HashMap<>();
        grades.put(math, "X");

        student.calculateGpa(grades);
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should return zero GPA for empty grade map")
    public void testEmptyGrades() {
        student.calculateGpa(new HashMap<>());
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should handle null grade map")
    public void testNullGrades() {
        student.calculateGpa(null);
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should implement getRole")
    public void testGetRole() {
        assertEquals("Student", student.getRole());
    }
}
