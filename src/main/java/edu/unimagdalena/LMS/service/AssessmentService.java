package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Assessment;
import java.util.List;
import java.util.UUID;

public interface AssessmentService {
    Assessment save(Assessment assessment);
    Assessment findById(UUID id);
    List<Assessment> findAll();
    List<Assessment> findByStudentId(UUID studentId);
    List<Assessment> findByCourseId(UUID courseId);
    List<Assessment> findByStudentIdAndCourseId(UUID studentId, UUID courseId);
    Assessment update(Assessment assessment);
    void deleteById(UUID id);
}
