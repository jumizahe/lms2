package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Enrollment;
import java.util.List;
import java.util.UUID;

public interface EnrollmentService {
    Enrollment save(Enrollment enrollment);
    Enrollment findById(UUID id);
    List<Enrollment> findAll();
    List<Enrollment> findByStudentId(UUID studentId);
    List<Enrollment> findByCourseId(UUID courseId);
    Enrollment findByStudentIdAndCourseId(UUID studentId, UUID courseId);
    Enrollment update(Enrollment enrollment);
    void deleteById(UUID id);
}
