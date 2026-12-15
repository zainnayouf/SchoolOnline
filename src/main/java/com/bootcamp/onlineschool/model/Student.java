package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student extends User {
    private int age;
    private double gpa;
    private List<Course> enrolledCourses;

    // Constructor with required fields
    public Student(String studentId, String name, String email, int age) {
        super(studentId, name, email);
        setAge(age);
        this.gpa = 0.0;
        this.enrolledCourses = new ArrayList<>();
    }

    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa, int age) {
        super(studentId, name, email);
        setAge(age);
        setGpa(gpa);
        this.enrolledCourses = new ArrayList<>();
    }

    // Getters and Setters
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 16 || age > 100) {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }
        this.age = age;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
        this.gpa = gpa;
    }

    public String getStudentId() {
        return getId();
    }

    public void setStudentId(String studentId) {
        setId(studentId);
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    // Validate email format
    public boolean isValidEmail() {
        return getEmail() != null && getEmail().contains("@") && getEmail().contains(".")
                && getEmail().endsWith("@school.edu");
    }

    public void enrollInCourse(Course course) {
        if (course == null) {
            return;
        }
        for (Course c : enrolledCourses) {
            if (c.getCourseId().equals(course.getCourseId())) {
                return;
            }
        }
        enrolledCourses.add(course);
    }

    public boolean dropCourse(String courseId) {
        return enrolledCourses.removeIf(c -> c.getCourseId().equals(courseId));
    }

    public double getTotalCredits() {
        return enrolledCourses.stream().mapToInt(Course::getCredits).sum();
    }

    public void calculateGpa(Map<Course, String> grades) {
        if (grades == null || grades.isEmpty()) {
            setGpa(0.0);
            return;
        }
        double totalPoints = 0.0;
        int totalCredits = 0;
        for (Map.Entry<Course, String> entry : grades.entrySet()) {
            Course course = entry.getKey();
            String grade = entry.getValue();
            double points = gradePoints(grade);
            if (points < 0) {
                continue;
            }
            totalPoints += points * course.getCredits();
            totalCredits += course.getCredits();
        }
        if (totalCredits == 0) {
            setGpa(0.0);
        } else {
            setGpa(totalPoints / totalCredits);
        }
    }

    private double gradePoints(String grade) {
        switch (grade) {
            case "A":
                return 4.0;
            case "B":
                return 3.0;
            case "C":
                return 2.0;
            case "D":
                return 1.0;
            case "F":
                return 0.0;
            default:
                return -1.0;
        }
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', gpa=%.2f, age=%d}",
                getId(), getName(), getEmail(), gpa, age);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(getId(), student.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
}
