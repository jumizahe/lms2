package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Course;
import java.util.List;
import java.util.UUID;

public interface CourseService {
    Course save(Course course);
    Course findById(UUID id);
    List<Course> findAll();
    List<Course> findByInstructorId(UUID instructorId);
    List<Course> findActiveByInstructorId(UUID instructorId);
    Course update(Course course);
    void deleteById(UUID id);
}
