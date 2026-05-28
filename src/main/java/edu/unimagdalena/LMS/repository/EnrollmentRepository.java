package edu.unimagdalena.LMS.repository;

import edu.unimagdalena.LMS.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface EnrollmentRepository extends JpaRepository<Enrollment, UUID> {
    List<Enrollment> findByStudentId(UUID studentId);
    List<Enrollment> findByCourseId(UUID courseId);
    Enrollment findByStudentIdAndCourseId(UUID studentId, UUID courseId);
}
