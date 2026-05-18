package com.example.coursemanagement.dto;

import com.example.coursemanagement.model.Course;

public class EnrollmentDetail {

    private Long id;
    private String studentName;
    private Course course;

    public EnrollmentDetail() {
    }

    public EnrollmentDetail(Long id, String studentName, Course course) {
        this.id = id;
        this.studentName = studentName;
        this.course = course;
    }

    public Long getId() {
        return id;
    }

    public String getStudentName() {
        return studentName;
    }

    public Course getCourse() {
        return course;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}