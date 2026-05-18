package com.example.coursemanagement.service;

import com.example.coursemanagement.dto.EnrollCourseRequest;
import com.example.coursemanagement.dto.EnrollmentDetail;
import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.model.Enrollment;
import com.example.coursemanagement.model.Instructor;
import com.example.coursemanagement.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseService courseService;
    private final InstructorService instructorService;

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            CourseService courseService,
            InstructorService instructorService
    ) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseService = courseService;
        this.instructorService = instructorService;
    }

    public EnrollmentDetail enrollCourse(
            EnrollCourseRequest request
    ) {

        // CHECK COURSE EXISTS
        Course course =
                courseService.getCourseById(
                        request.getCourseId()
                );

        if (course == null) {
            return null;
        }

        // CHECK ACTIVE
        if (!course.getStatus()
                .equalsIgnoreCase("ACTIVE")) {

            return null;
        }

        // CHECK INSTRUCTOR EXISTS
        Instructor instructor =
                instructorService.getInstructorById(
                        course.getInstructorId()
                );

        if (instructor == null) {
            return null;
        }

        // CREATE ENROLLMENT
        Enrollment enrollment =
                new Enrollment(
                        request.getId(),
                        request.getStudentName(),
                        request.getCourseId()
                );

        enrollmentRepository.create(enrollment);

        // RETURN DETAIL
        return new EnrollmentDetail(
                enrollment.getId(),
                enrollment.getStudentName(),
                course
        );
    }
}