package com.example.session03.Controller;

import com.example.session03.Service.StudentService;
import com.example.session03.dto.ApiResponse;
import com.example.session03.dto.StudentCreateRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(
            StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>>
    createStudent(
            @RequestBody StudentCreateRequest req) {

        studentService.createStudent(req);

        ApiResponse<Void> response =
                new ApiResponse<>(
                        true,
                        "Student created successfully",
                        null
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}