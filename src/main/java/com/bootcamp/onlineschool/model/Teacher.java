package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Teacher class representing a school teacher with assigned courses and experience.
 */
public class Teacher {
    private String id;
    private String name;
    private String email;
    private String department;
    private int yearsOfExperience;
    private List<String> courses;

    /**
     * Constructs a Teacher with validation.
     *
     * @param id                 the teacher id
     * @param name               the teacher name
     * @param email              the teacher email (must contain @)
     * @param department         the teacher department
     * @param yearsOfExperience  the years of experience (must be >= 0)
     * @throws IllegalArgumentException if email is null or does not contain @,
     *                                  or if yearsOfExperience is negative
     */
    public Teacher(String id, String name, String email, String department, int yearsOfExperience) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email must contain @");
        }
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience must be >= 0");
        }
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.yearsOfExperience = yearsOfExperience;
        this.courses = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    /**
     * Sets the email address.
     *
     * @param email the new email (must contain @)
     * @throws IllegalArgumentException if email is null or does not contain @
     */
    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email must contain @");
        }
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    /**
     * Sets the years of experience.
     *
     * @param yearsOfExperience the new years of experience (must be >= 0)
     * @throws IllegalArgumentException if yearsOfExperience is negative
     */
    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience must be >= 0");
        }
        this.yearsOfExperience = yearsOfExperience;
    }

    public List<String> getCourses() {
        return new ArrayList<>(courses);
    }

    /**
     * Adds a course if it is not null and not already assigned.
     *
     * @param course the course to add
     * @return true if the course was added, false if it was null or a duplicate
     */
    public boolean addCourse(String course) {
        if (course == null || courses.contains(course)) {
            return false;
        }
        return courses.add(course);
    }

    /**
     * Removes an assigned course.
     *
     * @param course the course to remove
     * @return true if the course was removed, false if it was not assigned
     */
    public boolean removeCourse(String course) {
        return courses.remove(course);
    }

    public int getCourseCount() {
        return courses.size();
    }

    /**
     * Indicates whether the teacher is experienced (5 or more years).
     *
     * @return true if yearsOfExperience is >= 5
     */
    public boolean isExperienced() {
        return yearsOfExperience >= 5;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Teacher teacher = (Teacher) o;
        return yearsOfExperience == teacher.yearsOfExperience
                && Objects.equals(id, teacher.id)
                && Objects.equals(name, teacher.name)
                && Objects.equals(email, teacher.email)
                && Objects.equals(department, teacher.department)
                && Objects.equals(courses, teacher.courses);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email, department, yearsOfExperience, courses);
    }

    @Override
    public String toString() {
        return String.format("Teacher{id='%s', name='%s', email='%s', department='%s', yearsOfExperience=%d, courses=%s}",
                id, name, email, department, yearsOfExperience, courses);
    }
}
