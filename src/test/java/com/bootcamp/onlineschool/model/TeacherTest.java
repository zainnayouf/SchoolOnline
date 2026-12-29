package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test suite for the Teacher class using nested test organization.
 */
@DisplayName("Teacher Class Tests")
public class TeacherTest {

    private Teacher teacher;

    @BeforeEach
    public void setUp() {
        teacher = new Teacher("T001", "John Doe", "john@school.edu", "Math", 8);
    }

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create teacher with valid data")
        public void testValidConstructor() {
            assertEquals("T001", teacher.getId());
            assertEquals("John Doe", teacher.getName());
            assertEquals("john@school.edu", teacher.getEmail());
            assertEquals("Math", teacher.getDepartment());
            assertEquals(8, teacher.getYearsOfExperience());
            assertEquals(0, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should throw exception for null email")
        public void testNullEmail() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Teacher("T002", "Jane", null, "Math", 5));
        }

        @Test
        @DisplayName("Should throw exception for email without @")
        public void testEmailWithoutAt() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Teacher("T002", "Jane", "johndoeschooledu", "Math", 5));
        }

        @Test
        @DisplayName("Should throw exception for negative years of experience")
        public void testNegativeYears() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Teacher("T002", "Jane", "jane@school.edu", "Math", -1));
        }

        @Test
        @DisplayName("Should accept zero years of experience (boundary)")
        public void testZeroYearsValid() {
            Teacher t = new Teacher("T002", "Jane", "jane@school.edu", "Math", 0);
            assertEquals(0, t.getYearsOfExperience());
            assertFalse(t.isExperienced());
        }
    }

    @Nested
    @DisplayName("Course Management Tests")
    class CourseManagementTests {

        @Test
        @DisplayName("Should add a course and increment count")
        public void testAddCourse() {
            assertTrue(teacher.addCourse("Algebra"));
            assertEquals(1, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should not add duplicate course")
        public void testAddDuplicateCourse() {
            teacher.addCourse("Algebra");
            assertFalse(teacher.addCourse("Algebra"));
            assertEquals(1, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should not add null course")
        public void testAddNullCourse() {
            assertFalse(teacher.addCourse(null));
            assertEquals(0, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should remove an assigned course")
        public void testRemoveCourse() {
            teacher.addCourse("Algebra");
            assertTrue(teacher.removeCourse("Algebra"));
            assertEquals(0, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should return false when removing non-existent course")
        public void testRemoveNonExistentCourse() {
            assertFalse(teacher.removeCourse("Algebra"));
            assertEquals(0, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should return correct course count after multiple adds")
        public void testGetCourseCount() {
            teacher.addCourse("Algebra");
            teacher.addCourse("Geometry");
            teacher.addCourse("Calculus");
            assertEquals(3, teacher.getCourseCount());
        }
    }

    @Nested
    @DisplayName("Experience Tests")
    class ExperienceTests {

        @Test
        @DisplayName("Should be experienced with 5 years (boundary)")
        public void testExperiencedAtFiveYears() {
            teacher.setYearsOfExperience(5);
            assertTrue(teacher.isExperienced());
        }

        @Test
        @DisplayName("Should not be experienced with 4 years")
        public void testNotExperiencedAtFourYears() {
            teacher.setYearsOfExperience(4);
            assertFalse(teacher.isExperienced());
        }

        @Test
        @DisplayName("Should be experienced with 10 years")
        public void testExperiencedAtTenYears() {
            teacher.setYearsOfExperience(10);
            assertTrue(teacher.isExperienced());
        }

        @Test
        @DisplayName("Should not be experienced with 0 years")
        public void testNotExperiencedAtZeroYears() {
            teacher.setYearsOfExperience(0);
            assertFalse(teacher.isExperienced());
        }
    }

    @Nested
    @DisplayName("Validation Tests")
    class ValidationTests {

        @Test
        @DisplayName("Should accept valid email via setter")
        public void testSetValidEmail() {
            teacher.setEmail("jane.doe@school.edu");
            assertEquals("jane.doe@school.edu", teacher.getEmail());
        }

        @Test
        @DisplayName("Should throw exception for email without @ via setter")
        public void testSetEmailWithoutAt() {
            assertThrows(IllegalArgumentException.class,
                    () -> teacher.setEmail("janedoeschooledu"));
        }

        @Test
        @DisplayName("Should throw exception for null email via setter")
        public void testSetNullEmail() {
            assertThrows(IllegalArgumentException.class, () -> teacher.setEmail(null));
        }

        @Test
        @DisplayName("Should throw exception for negative years via setter")
        public void testSetNegativeYears() {
            assertThrows(IllegalArgumentException.class, () -> teacher.setYearsOfExperience(-5));
        }

        @Test
        @DisplayName("Should accept zero years via setter")
        public void testSetZeroYearsValid() {
            teacher.setYearsOfExperience(0);
            assertEquals(0, teacher.getYearsOfExperience());
        }
    }
}
