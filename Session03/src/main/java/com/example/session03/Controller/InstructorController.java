package com.example.session03.Controller;

import com.example.session03.Model.entity.Instructor;
import com.example.session03.Service.InstructorService;
import com.example.session03.dto.ApiResponse;
import com.example.session03.dto.InstructorCreateRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(
            InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>>
    createInstructor(
            @RequestBody InstructorCreateRequest req) {

        instructorService.createInstructor(req);

        ApiResponse<Void> response =
                new ApiResponse<>(
                        true,
                        "Instructor created successfully",
                        null
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
//@RestController
//@RequestMapping("/instructors")
//public class InstructorController {
//
//    private final InstructorService service;
//
//    public InstructorController(InstructorService service) {
//        this.service = service;
//    }
//
//
//    @GetMapping
//    public ResponseEntity<List<Instructor>> getAll() {
//        return ResponseEntity.ok(service.getAllInstructor());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<?> getById(@PathVariable int id) {
//        Instructor data = service.getInstructorById(id);
//        if (data == null) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not found");
//        }
//        return ResponseEntity.ok(data);
//    }
//
//    /
//    @PostMapping
//    public ResponseEntity<?> create(@RequestBody Instructor i) {
//        if (i.getName() == null || i.getEmail() == null) {
//            return ResponseEntity.badRequest().body("Invalid data");
//        }
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(service.createInstructor(i));
//    }
//
//
//    @PutMapping("/{id}")
//    public ResponseEntity<?> update(@PathVariable int id, @RequestBody Instructor i) {
//        Instructor updated = service.updateInstructor(id, i);
//        if (updated == null) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not found");
//        }
//        return ResponseEntity.ok(updated);
//    }
//
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> delete(@PathVariable int id) {
//        Instructor deleted = service.deleteInstructorById(id);
//        if (deleted == null) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not found");
//        }
//        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
//    }
//}