// =======================
// InstructorRepository.java
// package: repository
// =======================

package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {

        instructors.add(new Instructor(1L, "Nguyen Van A", "a@gmail.com"));
        instructors.add(new Instructor(2L, "Tran Thi B", "b@gmail.com"));
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Instructor findById(Long id) {

        for (Instructor instructor : instructors) {

            if (instructor.getId().equals(id)) {
                return instructor;
            }
        }

        return null;
    }

    public Instructor create(Instructor instructor) {

        instructors.add(instructor);

        return instructor;
    }

    public Instructor update(Long id, Instructor newInstructor) {

        for (Instructor instructor : instructors) {

            if (instructor.getId().equals(id)) {

                instructor.setName(newInstructor.getName());
                instructor.setEmail(newInstructor.getEmail());

                return instructor;
            }
        }

        return null;
    }

    public Instructor deleteById(Long id) {

        Instructor instructor = findById(id);

        if (instructor != null) {
            instructors.remove(instructor);
        }

        return instructor;
    }
}