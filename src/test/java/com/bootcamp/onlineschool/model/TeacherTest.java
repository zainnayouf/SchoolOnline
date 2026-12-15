package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Teacher Class Tests")
public class TeacherTest {

    @Test
    @DisplayName("Should create teacher and implement getRole")
    public void testTeacherCreation() {
        Teacher teacher = new Teacher("T001", "Mr. Smith", "smith@school.edu", "Math");

        assertNotNull(teacher);
        assertEquals("T001", teacher.getId());
        assertEquals("Mr. Smith", teacher.getName());
        assertEquals("smith@school.edu", teacher.getEmail());
        assertEquals("Math", teacher.getDepartment());
        assertEquals("Teacher", teacher.getRole());
    }

    @Test
    @DisplayName("Should assign and remove courses taught")
    public void testAssignAndRemoveCourse() {
        Teacher teacher = new Teacher("T001", "Mr. Smith", "smith@school.edu", "Math");
        Course math = new Course("C101", "Math", 3);
        Course science = new Course("C102", "Science", 4);

        teacher.assignCourse(math);
        teacher.assignCourse(science);

        assertEquals(2, teacher.getCoursesTaught().size());

        assertTrue(teacher.removeCourse(math));
        assertEquals(1, teacher.getCoursesTaught().size());

        assertFalse(teacher.removeCourse(math));
    }

    @Test
    @DisplayName("Should not assign duplicate course")
    public void testDuplicateCourse() {
        Teacher teacher = new Teacher("T001", "Mr. Smith", "smith@school.edu", "Math");
        Course math = new Course("C101", "Math", 3);

        teacher.assignCourse(math);
        teacher.assignCourse(math);

        assertEquals(1, teacher.getCoursesTaught().size());
    }

    @Test
    @DisplayName("Should support user polymorphism")
    public void testPolymorphism() {
        User student = new Student("STU001", "John", "john@school.edu", 20);
        User teacher = new Teacher("T001", "Mr. Smith", "smith@school.edu", "Math");

        assertEquals("Student", student.getRole());
        assertEquals("Teacher", teacher.getRole());
    }

    @Test
    @DisplayName("Should compare teachers by id")
    public void testEqualsAndHashCode() {
        Teacher t1 = new Teacher("T001", "Mr. Smith", "smith@school.edu", "Math");
        Teacher t2 = new Teacher("T001", "Other", "other@school.edu", "Science");

        assertEquals(t1, t2);
        assertEquals(t1.hashCode(), t2.hashCode());
    }
}
