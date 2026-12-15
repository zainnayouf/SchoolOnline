package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;

public class Teacher extends User {
    private String department;
    private List<Course> coursesTaught;

    public Teacher(String id, String name, String email, String department) {
        super(id, name, email);
        this.department = department;
        this.coursesTaught = new ArrayList<>();
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void assignCourse(Course course) {
        if (course == null) {
            return;
        }
        if (!coursesTaught.contains(course)) {
            coursesTaught.add(course);
        }
    }

    public boolean removeCourse(Course course) {
        return coursesTaught.remove(course);
    }

    public List<Course> getCoursesTaught() {
        return coursesTaught;
    }

    @Override
    public String getRole() {
        return "Teacher";
    }
}
