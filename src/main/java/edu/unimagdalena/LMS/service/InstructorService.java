package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Instructor;
import java.util.List;
import java.util.UUID;

public interface InstructorService {
    Instructor save(Instructor instructor);
    Instructor findById(UUID id);
    List<Instructor> findAll();
    List<Instructor> findByEmail(String email);
    Instructor update(Instructor instructor);
    void deleteById(UUID id);
}

