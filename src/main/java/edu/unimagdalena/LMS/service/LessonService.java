package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Lesson;
import java.util.List;
import java.util.UUID;

public interface LessonService {
    Lesson save(Lesson lesson);
    Lesson findById(UUID id);
    List<Lesson> findAll();
    List<Lesson> findByCourseIdOrdered(UUID courseId);
    Lesson update(Lesson lesson);
    void deleteById(UUID id);
}
