package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Course Class Tests")
public class CourseTest {

    @Test
    @DisplayName("Should create course with valid data")
    public void testCourseCreation() {
        Course course = new Course("C101", "Math", 3);

        assertNotNull(course);
        assertEquals("C101", course.getCourseId());
        assertEquals("Math", course.getName());
        assertEquals(3, course.getCredits());
    }

    @Test
    @DisplayName("Should set and get course fields")
    public void testSettersAndGetters() {
        Course course = new Course("C101", "Math", 3);

        course.setCourseId("C102");
        course.setName("Science");
        course.setCredits(4);

        assertEquals("C102", course.getCourseId());
        assertEquals("Science", course.getName());
        assertEquals(4, course.getCredits());
    }

    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        Course course = new Course("C101", "Math", 3);
        String result = course.toString();

        assertTrue(result.contains("C101"));
        assertTrue(result.contains("Math"));
        assertTrue(result.contains("3"));
    }

    @Test
    @DisplayName("Should compare courses by id, name and credits")
    public void testEqualsAndHashCode() {
        Course course1 = new Course("C101", "Math", 3);
        Course course2 = new Course("C101", "Math", 3);
        Course course3 = new Course("C102", "Science", 4);

        assertEquals(course1, course2);
        assertNotEquals(course1, course3);
        assertEquals(course1.hashCode(), course2.hashCode());
    }
}
