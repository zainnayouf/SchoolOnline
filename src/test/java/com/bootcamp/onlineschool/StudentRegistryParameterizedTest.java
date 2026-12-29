package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Parameterized tests for the StudentRegistry class covering email validation,
 * GPA boundary values, and bulk student creation.
 */
@DisplayName("StudentRegistry Parameterized Tests")
public class StudentRegistryParameterizedTest {

    private StudentRegistry registry;

    @BeforeEach
    public void setUp() {
        registry = new StudentRegistry();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "alice@school.edu",
            "bob.smith@school.edu",
            "charlie@uni.edu",
            "diana@college.ac.uk",
            "user+tag@gmail.com",
            "student123@school.edu",
            "test.email@domain.org",
            "a@b.c",
            "john_doe@my-school.edu",
            "admin@server.local"
    })
    @DisplayName("Should accept valid email formats")
    public void testValidEmail(String email) {
        Student student = new Student("STU001", "Test Student", email);
        registry.addStudent(student);
        assertEquals(1, registry.getStudentCount());
        assertNotNull(registry.findStudentById("STU001"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "invalid-email",
            "user@gmail",
            "userexample.com",
            "",
            "user@",
            "a@b",
            ".com",
            "user@domain",
            "plainaddress",
            "nodot@com"
    })
    @DisplayName("Should reject invalid email formats")
    public void testInvalidEmail(String email) {
        Student student = new Student("STU001", "Test Student", email);
        assertThrows(IllegalArgumentException.class,
                () -> registry.addStudent(student));
    }

    @ParameterizedTest
    @CsvSource({
            "STU001, Alice, alice@school.edu, 0.0",
            "STU002, Bob, bob@school.edu, 1.5",
            "STU003, Charlie, charlie@school.edu, 2.0",
            "STU004, Diana, diana@school.edu, 2.5",
            "STU005, Edward, edward@school.edu, 3.0",
            "STU006, Fiona, fiona@school.edu, 3.5",
            "STU007, Gina, gina@school.edu, 4.0"
    })
    @DisplayName("Should assign and retrieve boundary GPA values")
    public void testGpaBoundary(String id, String name, String email, double gpa) {
        Student student = new Student(id, name, email, gpa);
        registry.addStudent(student);

        Student found = registry.findStudentById(id);
        assertNotNull(found);
        assertEquals(name, found.getName());
        assertEquals(email, found.getEmail());
        assertEquals(gpa, found.getGpa());
    }

    static Stream<Arguments> provideFifteenStudents() {
        return Stream.of(
                Arguments.of(new Student("STU101", "Alice", "alice@school.edu")),
                Arguments.of(new Student("STU102", "Bob", "bob@school.edu")),
                Arguments.of(new Student("STU103", "Charlie", "charlie@school.edu")),
                Arguments.of(new Student("STU104", "Diana", "diana@school.edu")),
                Arguments.of(new Student("STU105", "Edward", "edward@school.edu")),
                Arguments.of(new Student("STU106", "Fiona", "fiona@school.edu")),
                Arguments.of(new Student("STU107", "George", "george@school.edu")),
                Arguments.of(new Student("STU108", "Hannah", "hannah@school.edu")),
                Arguments.of(new Student("STU109", "Ian", "ian@school.edu")),
                Arguments.of(new Student("STU110", "Julia", "julia@school.edu")),
                Arguments.of(new Student("STU111", "Kevin", "kevin@school.edu")),
                Arguments.of(new Student("STU112", "Laura", "laura@school.edu")),
                Arguments.of(new Student("STU113", "Mike", "mike@school.edu")),
                Arguments.of(new Student("STU114", "Nina", "nina@school.edu")),
                Arguments.of(new Student("STU115", "Oscar", "oscar@school.edu"))
        );
    }

    @ParameterizedTest
    @MethodSource("provideFifteenStudents")
    @DisplayName("Should add each student and find by ID")
    public void testBulkStudentCreation(Student student) {
        registry.addStudent(student);
        assertEquals(1, registry.getStudentCount());
        Student found = registry.findStudentById(student.getStudentId());
        assertNotNull(found);
        assertEquals(student, found);
    }

    @Test
    @DisplayName("Should add all fifteen students and verify registry state")
    public void testBulkAddAllStudents() {
        provideFifteenStudents().forEach(args -> {
            Student student = (Student) args.get()[0];
            registry.addStudent(student);
        });

        assertEquals(15, registry.getStudentCount());

        provideFifteenStudents().forEach(args -> {
            Student student = (Student) args.get()[0];
            Student found = registry.findStudentById(student.getStudentId());
            assertNotNull(found);
            assertEquals(student, found);
        });
    }
}
