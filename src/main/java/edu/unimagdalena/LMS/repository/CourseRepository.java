package edu.unimagdalena.LMS.repository;

import edu.unimagdalena.LMS.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface CourseRepository extends JpaRepository<Course, UUID> {
    List<Course> findByInstructorId(UUID instructorId);
    List<Course> findByInstructorIdAndActiveTrue(UUID instructorId);
}
