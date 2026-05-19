package com.example.session03.Controller;

import com.example.session03.Model.entity.Course;
import com.example.session03.Service.CourseService;
import com.example.session03.dto.ApiResponse;
import com.example.session03.dto.CourseCreateRequest;
import com.example.session03.dto.CourseUpdateRequest;
import org.apache.tomcat.util.http.ResponseUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(
            CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>>
    createCourse(
            @RequestBody CourseCreateRequest req) {

        courseService.createCourse(req);

        ApiResponse<Void> response =
                new ApiResponse<>(
                        true,
                        "Course created successfully",
                        null
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>>
    updateCourse(
            @PathVariable Long id,
            @RequestBody CourseUpdateRequest req) {

        courseService.updateCourse(id, req);

        ApiResponse<Void> response =
                new ApiResponse<>(
                        true,
                        "Course updated successfully",
                        null
                );

        return ResponseEntity.ok(response);
    }
}
//@RestController
//@RequestMapping("/courses")
//public class CourseController {
//
//    private final CourseService service;
//
//    public CourseController(CourseService service) {
//        this.service = service;
//    }
//
//
//    @GetMapping("/{id}")
//    public ResponseEntity<ApiResponse<?>> getById(@PathVariable int id) {
//        try {
//            return ResponseUtil.success(
//                    service.getCourseById(id),
//                    "Get course successfully"
//            );
//        } catch (RuntimeException e) {
//            return ResponseUtil.error(e.getMessage(), 404);
//        }
//    }
//
//    // UPDATE
//    @PutMapping("/{id}")
//    public ResponseEntity<ApiResponse<?>> update(@PathVariable int id,
//                                                 @RequestBody Course c) {
//        try {
//            return ResponseUtil.success(
//                    service.updateCourse(id, c),
//                    "Update successfully"
//            );
//        } catch (RuntimeException e) {
//            return ResponseUtil.error(e.getMessage(), 404);
//        }
//    }
//
//    // DELETE
//    @DeleteMapping("/{id}")
//    public ResponseEntity<ApiResponse<?>> delete(@PathVariable int id) {
//        try {
//            service.deleteCourseById(id);
//            return ResponseUtil.noContent();
//        } catch (RuntimeException e) {
//            return ResponseUtil.error(e.getMessage(), 404);
//        }
//    }
//}