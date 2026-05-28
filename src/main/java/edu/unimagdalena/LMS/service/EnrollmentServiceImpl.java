package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Enrollment;
import edu.unimagdalena.LMS.repository.EnrollmentRepository;
import edu.unimagdalena.LMS.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;

    @Override
    public Enrollment save(Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

    @Override
    public Enrollment findById(UUID id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matrícula no encontrada"));
    }

    @Override
    public List<Enrollment> findAll() {
        return enrollmentRepository.findAll();
    }

    @Override
    public List<Enrollment> findByStudentId(UUID studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    @Override
    public List<Enrollment> findByCourseId(UUID courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    @Override
    public Enrollment findByStudentIdAndCourseId(UUID studentId, UUID courseId) {
        return enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId);
    }

    @Override
    public Enrollment update(Enrollment enrollment) {
        if (!enrollmentRepository.existsById(enrollment.getId())) {
            throw new RuntimeException("Matrícula no encontrada");
        }
        return enrollmentRepository.save(enrollment);
    }

    @Override
    public void deleteById(UUID id) {
        enrollmentRepository.deleteById(id);
    }
}
