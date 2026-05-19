package com.example.session03.Service;


import com.example.session03.Model.entity.Student;
import com.example.session03.Repository.StudentRepository;
import com.example.session03.dto.StudentCreateRequest;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void createStudent(StudentCreateRequest req) {

        Student student = new Student();

        student.setName(req.getName());
        student.setEmail(req.getEmail());

        studentRepository.save(student);
    }
}