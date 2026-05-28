package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Student;
import java.util.List;
import java.util.UUID;

public interface StudentService {
    Student save(Student student);
    Student findById(UUID id);
    List<Student> findAll();
    List<Student> findByEmail(String email);
    Student update(Student student);
    void deleteById(UUID id);
}
