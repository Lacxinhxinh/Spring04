package com.example.session03.Service;


import com.example.session03.Model.entity.Instructor;
import com.example.session03.Repository.InstructorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class InstructorService {

    private final InstructorRepository instructorRepository;

    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    // Find by id
    public Instructor findInstructorById(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));
    }

    // Find all
    public List<Instructor> findAllInstructors() {
        return instructorRepository.findAll();
    }

    // Create
    public Instructor createInstructor(InstructorCreateRequest req) {

        Instructor instructor = new Instructor();

        instructor.setName(req.getName());
        instructor.setEmail(req.getEmail());

        return instructorRepository.save(instructor);
    }
}
//public class InstructorService {
//
//    private final InstructorRepository repo;
//
//    public InstructorService(InstructorRepository repo) {
//        this.repo = repo;
//    }
//
//    public List<Instructor> getAllInstructor() {
//        return repo.findAll();
//    }
//
//    public Instructor getInstructorById(int id) {
//        return repo.findById(id);
//    }
//
//    public Instructor createInstructor(Instructor i) {
//        return repo.create(i);
//    }
//
//    public Instructor updateInstructor(int id, Instructor i) {
//        return repo.update(id, i);
//    }
//
//    public Instructor deleteInstructorById(int id) {
//        return repo.deleteById(id);
//    }
//}