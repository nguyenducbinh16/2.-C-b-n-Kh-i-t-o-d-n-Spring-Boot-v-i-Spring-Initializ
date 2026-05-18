package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.EnrollCourseRequest;
import com.example.coursemanagement.dto.EnrollmentDetail;
import com.example.coursemanagement.payload.ApiResponse;
import com.example.coursemanagement.service.CourseService;
import com.example.coursemanagement.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;
    private final CourseService courseService;

    public EnrollmentController(
            EnrollmentService enrollmentService,
            CourseService courseService
    ) {
        this.enrollmentService = enrollmentService;
        this.courseService = courseService;
    }

    @PostMapping("/enroll-course")
    public ResponseEntity<ApiResponse<EnrollmentDetail>>
    enrollCourse(
            @RequestBody EnrollCourseRequest request
    ) {

        // CHECK COURSE EXISTS
        if (courseService.getCourseById(
                request.getCourseId()) == null) {

            ApiResponse<EnrollmentDetail> response =
                    new ApiResponse<>(
                            false,
                            "Course not found",
                            null
                    );

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(response);
        }

        // CALL SERVICE
        EnrollmentDetail detail =
                enrollmentService.enrollCourse(request);

        // INACTIVE
        if (detail == null) {

            ApiResponse<EnrollmentDetail> response =
                    new ApiResponse<>(
                            false,
                            "Cannot enroll in an inactive course",
                            null
                    );

            return ResponseEntity
                    .badRequest()
                    .body(response);
        }

        ApiResponse<EnrollmentDetail> response =
                new ApiResponse<>(
                        true,
                        "Enrollment successful",
                        detail
                );

        return ResponseEntity.ok(response);
    }
}