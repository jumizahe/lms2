package edu.unimagdalena.LMS.repository;

import edu.unimagdalena.LMS.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface InstructorRepository extends JpaRepository<Instructor, UUID> {
    Instructor findByEmail(String email);
}