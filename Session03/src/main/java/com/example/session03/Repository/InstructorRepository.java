package com.example.session03.Repository;


import com.example.session03.Model.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Long> {
}
//public class InstructorRepository {
//
//    private List<Instructor> list = new ArrayList<>();
//
//    public InstructorRepository() {
//        list.add(new Instructor(1, "John", "john@gmail.com"));
//        list.add(new Instructor(2, "Anna", "anna@gmail.com"));
//    }
//
//    public List<Instructor> findAll() {
//        return list;
//    }
//
//    public Instructor findById(int id) {
//        return list.stream()
//                .filter(i -> i.getId() == id)
//                .findFirst()
//                .orElse(null);
//    }
//
//    public Instructor create(Instructor instructor) {
//        list.add(instructor);
//        return instructor;
//    }
//
//    public Instructor update(int id, Instructor newData) {
//        Instructor old = findById(id);
//        if (old != null) {
//            list.remove(old);
//            list.add(newData);
//            return newData;
//        }
//        return null;
//    }
//
//    public Instructor deleteById(int id) {
//        Instructor old = findById(id);
//        if (old != null) {
//            list.remove(old);
//        }
//        return old;
//    }
//}