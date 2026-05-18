package com.example.coursemanagement.service;

import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // GET ALL
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // GET BY ID
    public Course getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    // CREATE
    public Course createCourse(Course course) {
        return courseRepository.create(course);
    }

    // UPDATE
    public Course updateCourse(Long id, Course course) {
        return courseRepository.update(id, course);
    }

    // DELETE
    public Course deleteCourseById(Long id) {
        return courseRepository.deleteById(id);
    }
}