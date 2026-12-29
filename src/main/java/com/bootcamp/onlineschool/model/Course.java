package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Course class demonstrating:
 * - Encapsulation
 * - Validation
 * - Object equality
 * - Enrollment and waitlist management
 */
public class Course {
    private String courseId;
    private String courseName;
    private int credits;
    private String instructor;
    private int maxStudents;
    private int enrolledStudents;
    private int maxCapacity = 30;
    private List<Student> waitlist = new ArrayList<>();
    private List<Student> enrolledList = new ArrayList<>();
    
    public Course(String courseId, String courseName, int credits, String instructor, int maxStudents) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.instructor = instructor;
        this.maxStudents = maxStudents;
        this.enrolledStudents = 0;
    }
    
    public String getCourseId() {
        return courseId;
    }
    
    public String getCourseName() {
        return courseName;
    }
    
    public int getCredits() {
        return credits;
    }
    
    public String getInstructor() {
        return instructor;
    }
    
    public int getMaxStudents() {
        return maxStudents;
    }
    
    public int getEnrolledStudents() {
        return enrolledStudents;
    }
    
    public int getAvailableSeats() {
        return maxStudents - enrolledStudents;
    }
    
    public boolean isFull() {
        return enrolledStudents >= maxStudents;
    }
    
    public boolean enrollStudent() {
        if (isFull()) {
            return false;
        }
        enrolledStudents++;
        return true;
    }
    
    public boolean unenrollStudent() {
        if (enrolledStudents <= 0) {
            return false;
        }
        enrolledStudents--;
        return true;
    }
    
    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    /**
     * Enrolls a student if not null, not already enrolled, and the course is not full.
     *
     * @param student the student to enroll
     * @return true if enrolled, false if null, duplicate, or course is full
     */
    public boolean enrollStudent(Student student) {
        if (student == null || enrolledList.contains(student) || isFull()) {
            return false;
        }
        enrolledList.add(student);
        enrolledStudents++;
        return true;
    }

    /**
     * Drops an enrolled student, promoting the first waitlisted student (FIFO) if any.
     *
     * @param student the student to drop
     * @return true if the student was enrolled or waitlisted and removed
     */
    public boolean dropStudent(Student student) {
        if (enrolledList.remove(student)) {
            enrolledStudents--;
            if (!waitlist.isEmpty()) {
                Student next = waitlist.remove(0);
                enrolledList.add(next);
                enrolledStudents++;
            }
            return true;
        }
        return waitlist.remove(student);
    }

    /**
     * Adds a student to the waitlist if not null, not already enrolled or waitlisted.
     *
     * @param student the student to waitlist
     * @return true if added to the waitlist, false otherwise
     */
    public boolean addToWaitlist(Student student) {
        if (student == null || enrolledList.contains(student) || waitlist.contains(student)) {
            return false;
        }
        return waitlist.add(student);
    }

    public List<Student> getWaitlist() {
        return new ArrayList<>(waitlist);
    }

    public List<Student> getEnrolledList() {
        return new ArrayList<>(enrolledList);
    }
    
    @Override
    public String toString() {
        return String.format("Course{id='%s', name='%s', credits=%d, instructor='%s', enrolled=%d/%d}",
                courseId, courseName, credits, instructor, enrolledStudents, maxStudents);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(courseId, course.courseId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }
}
