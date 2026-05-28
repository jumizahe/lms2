package edu.unimagdalena.LMS.repository;

import edu.unimagdalena.LMS.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface StudentRepository extends JpaRepository<Student, UUID> {
    Student findByEmail(String email);
}
