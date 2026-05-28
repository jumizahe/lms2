package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Course;
import edu.unimagdalena.LMS.repository.CourseRepository;
import edu.unimagdalena.LMS.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;

    @Override
    public Course save(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public Course findById(UUID id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
    }

    @Override
    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    @Override
    public List<Course> findByInstructorId(UUID instructorId) {
        return courseRepository.findByInstructorId(instructorId);
    }

    @Override
    public List<Course> findActiveByInstructorId(UUID instructorId) {
        return courseRepository.findByInstructorIdAndActiveTrue(instructorId);
    }

    @Override
    public Course update(Course course) {
        if (!courseRepository.existsById(course.getId())) {
            throw new RuntimeException("Curso no encontrado");
        }
        return courseRepository.save(course);
    }

    @Override
    public void deleteById(UUID id) {
        courseRepository.deleteById(id);
    }
}
