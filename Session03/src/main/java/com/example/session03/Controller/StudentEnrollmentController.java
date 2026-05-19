package com.example.session03.Controller;


import com.example.session03.Service.StudentEnrollmentService;
import com.example.session03.dto.ApiResponse;
import com.example.session03.dto.StudentEnrollmentRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students-enrollments")
public class StudentEnrollmentController {

    private final StudentEnrollmentService enrollmentService;

    public StudentEnrollmentController(
            StudentEnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>>
    enrollStudent(
            @RequestBody StudentEnrollmentRequest req) {

        enrollmentService.enrollStudent(
                req.getStudentId(),
                req.getCourseId()
        );

        ApiResponse<Void> response =
                new ApiResponse<>(
                        true,
                        "Student enrolled successfully",
                        null
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
