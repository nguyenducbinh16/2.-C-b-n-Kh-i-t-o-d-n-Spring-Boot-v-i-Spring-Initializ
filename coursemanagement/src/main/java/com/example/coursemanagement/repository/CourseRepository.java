package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {

        courses.add(
                new Course(
                        1L,
                        "Intro Java",
                        "ACTIVE",
                        1L
                )
        );

        courses.add(
                new Course(
                        2L,
                        "Spring Boot",
                        "INACTIVE",
                        2L
                )
        );
    }

    // FIND ALL
    public List<Course> findAll() {
        return courses;
    }

    // FIND BY ID
    public Course findById(Long id) {

        for (Course course : courses) {

            if (course.getId().equals(id)) {
                return course;
            }
        }

        return null;
    }

    // CREATE
    public Course create(Course course) {

        courses.add(course);

        return course;
    }

    // UPDATE
    public Course update(Long id, Course newCourse) {

        for (Course course : courses) {

            if (course.getId().equals(id)) {

                course.setTitle(newCourse.getTitle());
                course.setStatus(newCourse.getStatus());
                course.setInstructorId(newCourse.getInstructorId());

                return course;
            }
        }

        return null;
    }

    // DELETE
    public Course deleteById(Long id) {

        Course course = findById(id);

        if (course != null) {
            courses.remove(course);
        }

        return course;
    }
}