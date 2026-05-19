package com.example.session03.Service;

import com.example.session03.Model.entity.Course;
import com.example.session03.Model.entity.Instructor;
import com.example.session03.Repository.CourseRepository;
import com.example.session03.Repository.InstructorRepository;
import com.example.session03.dto.CourseCreateRequest;
import com.example.session03.dto.CourseUpdateRequest;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public CourseService(CourseRepository courseRepository,
                         InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }


    public void createCourse(CourseCreateRequest req) {

        Instructor instructor = instructorRepository
                .findById(req.getInstructorId())
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        Course course = new Course();

        course.setTitle(req.getTitle());
        course.setStatus(req.getStatus());
        course.setInstructor(instructor);

        courseRepository.save(course);
    }


    public void updateCourse(Long id,
                             CourseUpdateRequest req) {

        Course course = courseRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));

        Instructor instructor = instructorRepository
                .findById(req.getInstructorId())
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        course.setTitle(req.getTitle());
        course.setStatus(req.getStatus());
        course.setInstructor(instructor);

        courseRepository.save(course);
    }
}