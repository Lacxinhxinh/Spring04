package com.example.session03.Repository;

import com.example.session03.Model.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}
//public class CourseRepository {
//
//    private List<Course> list = new ArrayList<>();
//
//    public Optional<Course> findById(int id) {
//        return list.stream()
//                .filter(c -> c.getId() == id)
//                .findFirst();
//    }
//
//    public List<Course> findAll() {
//        return list;
//    }
//
//    public Course create(Course c) {
//        list.add(c);
//        return c;
//    }
//
//
//    public Course update(int id, Course newData) {
//        Course old = findById(id)
//                .orElseThrow(() -> new RuntimeException("Course not found"));
//
//        list.remove(old);
//        list.add(newData);
//        return newData;
//    }
//
//
//    public Course deleteById(int id) {
//        Course old = findById(id)
//                .orElseThrow(() -> new RuntimeException("Course not found"));
//
//        list.remove(old);
//        return old;
//    }
//}