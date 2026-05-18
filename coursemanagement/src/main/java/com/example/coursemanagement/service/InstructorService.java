package com.example.coursemanagement.service;

import com.example.coursemanagement.model.Instructor;
import com.example.coursemanagement.repository.InstructorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    public InstructorService(
            InstructorRepository instructorRepository
    ) {
        this.instructorRepository = instructorRepository;
    }

    // GET ALL
    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

    // GET BY ID
    public Instructor getInstructorById(Long id) {
        return instructorRepository.findById(id);
    }

    // CREATE
    public Instructor createInstructor(
            Instructor instructor
    ) {
        return instructorRepository.create(instructor);
    }

    // UPDATE
    public Instructor updateInstructor(
            Long id,
            Instructor instructor
    ) {
        return instructorRepository.update(id, instructor);
    }

    // DELETE
    public Instructor deleteInstructorById(Long id) {
        return instructorRepository.deleteById(id);
    }
}