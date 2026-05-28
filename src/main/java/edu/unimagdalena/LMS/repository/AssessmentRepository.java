package edu.unimagdalena.LMS.repository;

import edu.unimagdalena.LMS.entity.Assessment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface AssessmentRepository extends JpaRepository<Assessment, UUID> {
    List<Assessment> findByStudentId(UUID studentId);
    List<Assessment> findByCourseId(UUID courseId);
    List<Assessment> findByStudentIdAndCourseId(UUID studentId, UUID courseId);
}
