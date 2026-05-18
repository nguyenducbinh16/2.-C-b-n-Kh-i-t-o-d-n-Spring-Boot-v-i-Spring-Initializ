// =======================
// InstructorController.java
// package: controller
// =======================

package com.example.coursemanagement.controller;

import com.example.coursemanagement.model.Instructor;
import com.example.coursemanagement.payload.ApiResponse;
import com.example.coursemanagement.service.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructors() {

        List<Instructor> instructors =
                instructorService.getAllInstructors();

        ApiResponse<List<Instructor>> response =
                new ApiResponse<>(
                        true,
                        "Fetched instructors successfully",
                        instructors
                );

        return ResponseEntity.ok(response);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(
            @PathVariable Long id
    ) {

        Instructor instructor =
                instructorService.getInstructorById(id);

        if (instructor == null) {

            ApiResponse<Instructor> response =
                    new ApiResponse<>(
                            false,
                            "Instructor not found",
                            null
                    );

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(response);
        }

        ApiResponse<Instructor> response =
                new ApiResponse<>(
                        true,
                        "Instructor fetched successfully",
                        instructor
                );

        return ResponseEntity.ok(response);
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(
            @RequestBody Instructor instructor
    ) {

        Instructor createdInstructor =
                instructorService.createInstructor(instructor);

        ApiResponse<Instructor> response =
                new ApiResponse<>(
                        true,
                        "Instructor created successfully",
                        createdInstructor
                );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructor(
            @PathVariable Long id,
            @RequestBody Instructor instructor
    ) {

        Instructor updatedInstructor =
                instructorService.updateInstructor(id, instructor);

        if (updatedInstructor == null) {

            ApiResponse<Instructor> response =
                    new ApiResponse<>(
                            false,
                            "Instructor not found",
                            null
                    );

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(response);
        }

        ApiResponse<Instructor> response =
                new ApiResponse<>(
                        true,
                        "Instructor updated successfully",
                        updatedInstructor
                );

        return ResponseEntity.ok(response);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> deleteInstructor(
            @PathVariable Long id
    ) {

        Instructor deletedInstructor =
                instructorService.deleteInstructorById(id);

        if (deletedInstructor == null) {

            ApiResponse<Instructor> response =
                    new ApiResponse<>(
                            false,
                            "Instructor not found",
                            null
                    );

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(response);
        }

        ApiResponse<Instructor> response =
                new ApiResponse<>(
                        true,
                        "Instructor deleted successfully",
                        deletedInstructor
                );

        return ResponseEntity.ok(response);
    }
}