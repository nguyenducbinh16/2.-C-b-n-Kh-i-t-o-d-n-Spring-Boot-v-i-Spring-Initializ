package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository() {

        enrollments.add(
                new Enrollment(
                        1L,
                        "Nguyen Van A",
                        1L
                )
        );

        enrollments.add(
                new Enrollment(
                        2L,
                        "Tran Thi B",
                        2L
                )
        );
    }

    // FIND ALL
    public List<Enrollment> findAll() {
        return enrollments;
    }

    // FIND BY ID
    public Enrollment findById(Long id) {

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getId().equals(id)) {
                return enrollment;
            }
        }

        return null;
    }

    // CREATE
    public Enrollment create(Enrollment enrollment) {

        enrollments.add(enrollment);

        return enrollment;
    }

    // UPDATE
    public Enrollment update(Long id, Enrollment newEnrollment) {

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getId().equals(id)) {

                enrollment.setStudentName(
                        newEnrollment.getStudentName()
                );

                enrollment.setCourseId(
                        newEnrollment.getCourseId()
                );

                return enrollment;
            }
        }

        return null;
    }

    // DELETE
    public Enrollment deleteById(Long id) {

        Enrollment enrollment = findById(id);

        if (enrollment != null) {
            enrollments.remove(enrollment);
        }

        return enrollment;
    }
}