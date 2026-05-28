package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Assessment;
import edu.unimagdalena.LMS.repository.AssessmentRepository;
import edu.unimagdalena.LMS.service.AssessmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AssessmentServiceImpl implements AssessmentService {
    private final AssessmentRepository assessmentRepository;

    @Override
    public Assessment save(Assessment assessment) {
        return assessmentRepository.save(assessment);
    }

    @Override
    public Assessment findById(UUID id) {
        return assessmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evaluación no encontrada"));
    }

    @Override
    public List<Assessment> findAll() {
        return assessmentRepository.findAll();
    }

    @Override
    public List<Assessment> findByStudentId(UUID studentId) {
        return assessmentRepository.findByStudentId(studentId);
    }

    @Override
    public List<Assessment> findByCourseId(UUID courseId) {
        return assessmentRepository.findByCourseId(courseId);
    }

    @Override
    public List<Assessment> findByStudentIdAndCourseId(UUID studentId, UUID courseId) {
        return assessmentRepository.findByStudentIdAndCourseId(studentId, courseId);
    }

    @Override
    public Assessment update(Assessment assessment) {
        if (!assessmentRepository.existsById(assessment.getId())) {
            throw new RuntimeException("Evaluación no encontrada");
        }
        return assessmentRepository.save(assessment);
    }

    @Override
    public void deleteById(UUID id) {
        assessmentRepository.deleteById(id);
    }
}
