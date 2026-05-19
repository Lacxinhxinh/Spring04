package com.example.session03.Repository;

import com.example.session03.Model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {

    private List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(1, "Alice", 1));
        enrollments.add(new Enrollment(2, "Bob", 2));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }
}