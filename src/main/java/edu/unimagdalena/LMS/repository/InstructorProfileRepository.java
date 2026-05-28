package edu.unimagdalena.LMS.repository;

import edu.unimagdalena.LMS.entity.Instructor_Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface InstructorProfileRepository extends JpaRepository<Instructor_Profile, UUID> {
}