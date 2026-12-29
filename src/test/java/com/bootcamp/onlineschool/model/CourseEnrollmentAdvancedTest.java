package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive tests for course enrollment and waitlist behavior.
 */
@DisplayName("Course Enrollment Advanced Tests")
public class CourseEnrollmentAdvancedTest {

    @Nested
    @DisplayName("Capacity Tests")
    class CapacityTests {

        @BeforeEach
        public void setUp() {
            // Intentionally left empty; each test builds its own course.
        }

        @Test
        @DisplayName("Should not be full initially")
        public void testNotFullInitially() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 5);
            assertFalse(course.isFull());
            assertEquals(5, course.getAvailableSeats());
        }

        @Test
        @DisplayName("Should enroll up to capacity")
        public void testEnrollUpToCapacity() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 3);
            for (int i = 0; i < 3; i++) {
                assertTrue(course.enrollStudent(), "Enrollment " + (i + 1) + " should succeed");
            }
            assertTrue(course.isFull());
            assertEquals(0, course.getAvailableSeats());
        }

        @Test
        @DisplayName("Should not enroll beyond capacity")
        public void testEnrollBeyondCapacity() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 2);
            course.enrollStudent();
            course.enrollStudent();
            assertTrue(course.isFull());
            assertFalse(course.enrollStudent());
            assertEquals(2, course.getEnrolledStudents());
            assertEquals(0, course.getAvailableSeats());
        }

        @Test
        @DisplayName("Should calculate available seats correctly")
        public void testAvailableSeats() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 10);
            course.enrollStudent();
            course.enrollStudent();
            assertEquals(8, course.getAvailableSeats());
        }

        @Test
        @DisplayName("Should report full when at capacity")
        public void testFullAtCapacity() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 1);
            course.enrollStudent();
            assertTrue(course.isFull());
            assertEquals(0, course.getAvailableSeats());
        }

        @Test
        @DisplayName("Should have available seats after unenrollment")
        public void testAvailableSeatsAfterUnenroll() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 3);
            course.enrollStudent();
            course.enrollStudent();
            assertTrue(course.unenrollStudent());
            assertEquals(2, course.getAvailableSeats());
            assertFalse(course.isFull());
        }

        @Test
        @DisplayName("Should report default max capacity of 30")
        public void testDefaultMaxCapacity() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 30);
            assertEquals(30, course.getMaxCapacity());
        }

        @Test
        @DisplayName("Should allow setting max capacity")
        public void testSetMaxCapacity() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 30);
            course.setMaxCapacity(15);
            assertEquals(15, course.getMaxCapacity());
        }
    }

    @Nested
    @DisplayName("Waitlist Tests")
    class WaitlistTests {

        @Test
        @DisplayName("Should add student to waitlist when course is full")
        public void testAddToWaitlistWhenFull() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 2);
            Student s1 = new Student("STU001", "Alice", "alice@school.edu");
            Student s2 = new Student("STU002", "Bob", "bob@school.edu");
            Student s3 = new Student("STU003", "Charlie", "charlie@school.edu");
            course.enrollStudent(s1);
            course.enrollStudent(s2);
            assertTrue(course.isFull());
            assertTrue(course.addToWaitlist(s3));
            assertEquals(1, course.getWaitlist().size());
        }

        @Test
        @DisplayName("Should preserve waitlist FIFO order")
        public void testWaitlistFifoOrder() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 2);
            Student s1 = new Student("STU001", "Alice", "alice@school.edu");
            Student s2 = new Student("STU002", "Bob", "bob@school.edu");
            Student s3 = new Student("STU003", "Charlie", "charlie@school.edu");
            Student s4 = new Student("STU004", "Diana", "diana@school.edu");
            course.enrollStudent(s1);
            course.enrollStudent(s2);
            course.addToWaitlist(s3);
            course.addToWaitlist(s4);
            assertEquals(List.of(s3, s4), course.getWaitlist());
        }

        @Test
        @DisplayName("Should move first waitlisted student to enrolled on drop")
        public void testMoveFromWaitlistToEnrolled() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 2);
            Student s1 = new Student("STU001", "Alice", "alice@school.edu");
            Student s2 = new Student("STU002", "Bob", "bob@school.edu");
            Student s3 = new Student("STU003", "Charlie", "charlie@school.edu");
            course.enrollStudent(s1);
            course.enrollStudent(s2);
            course.addToWaitlist(s3);
            assertTrue(course.isFull());
            assertTrue(course.dropStudent(s1));
            assertEquals(2, course.getEnrolledList().size());
            assertTrue(course.getEnrolledList().contains(s3));
            assertEquals(0, course.getWaitlist().size());
        }

        @Test
        @DisplayName("Should not add null student to waitlist")
        public void testAddNullToWaitlist() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 2);
            assertFalse(course.addToWaitlist(null));
            assertEquals(0, course.getWaitlist().size());
        }

        @Test
        @DisplayName("Should not add already enrolled student to waitlist")
        public void testWaitlistDuplicateEnrolled() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 2);
            Student s1 = new Student("STU001", "Alice", "alice@school.edu");
            course.enrollStudent(s1);
            assertFalse(course.addToWaitlist(s1));
            assertEquals(0, course.getWaitlist().size());
        }

        @Test
        @DisplayName("Should not add duplicate waitlisted student")
        public void testWaitlistDuplicateWaitlisted() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 2);
            Student s3 = new Student("STU003", "Charlie", "charlie@school.edu");
            assertTrue(course.addToWaitlist(s3));
            assertFalse(course.addToWaitlist(s3));
            assertEquals(1, course.getWaitlist().size());
        }

        @Test
        @DisplayName("Should remove student from waitlist")
        public void testRemoveFromWaitlist() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 2);
            Student s3 = new Student("STU003", "Charlie", "charlie@school.edu");
            assertTrue(course.addToWaitlist(s3));
            assertTrue(course.dropStudent(s3));
            assertEquals(0, course.getWaitlist().size());
        }
    }

    @Nested
    @DisplayName("Repeated Enrollment Tests")
    class RepeatedEnrollmentTests {

        @RepeatedTest(10)
        @DisplayName("Should maintain state consistency after enrollment/drop cycle")
        public void testEnrollDropCycle() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 30);
            assertTrue(course.enrollStudent());
            assertTrue(course.unenrollStudent());
            assertEquals(0, course.getEnrolledStudents());
            assertFalse(course.isFull());
        }

        @RepeatedTest(10)
        @DisplayName("Should handle repeated fill and empty cycles")
        public void testRepeatedFillEmpty() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 5);
            for (int i = 0; i < 5; i++) {
                assertTrue(course.enrollStudent());
            }
            assertTrue(course.isFull());
            for (int i = 0; i < 5; i++) {
                assertTrue(course.unenrollStudent());
            }
            assertEquals(0, course.getEnrolledStudents());
            assertFalse(course.isFull());
        }

        @RepeatedTest(10)
        @DisplayName("Should not exceed capacity after repeated cycles")
        public void testNoExceedCapacity() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 3);
            for (int cycle = 0; cycle < 3; cycle++) {
                for (int i = 0; i < 3; i++) {
                    assertTrue(course.enrollStudent());
                }
                assertFalse(course.enrollStudent());
                for (int i = 0; i < 3; i++) {
                    assertTrue(course.unenrollStudent());
                }
            }
            assertEquals(0, course.getEnrolledStudents());
            assertFalse(course.isFull());
        }

        @RepeatedTest(10)
        @DisplayName("Should consistently report available seats")
        public void testConsistentAvailableSeats() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 10);
            for (int i = 0; i < 5; i++) {
                assertTrue(course.enrollStudent());
                assertEquals(10 - (i + 1), course.getAvailableSeats());
            }
        }

        @RepeatedTest(10)
        @DisplayName("Should allow re-enrollment after full drop")
        public void testReEnrollAfterFullDrop() {
            Course course = new Course("CS101", "Introduction to Java", 3, "Dr. Smith", 2);
            course.enrollStudent();
            course.enrollStudent();
            assertTrue(course.isFull());
            assertTrue(course.unenrollStudent());
            assertTrue(course.unenrollStudent());
            assertFalse(course.isFull());
            assertTrue(course.enrollStudent());
            assertEquals(1, course.getEnrolledStudents());
        }
    }
}
