package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Lesson;
import edu.unimagdalena.LMS.repository.LessonRepository;
import edu.unimagdalena.LMS.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {
    private final LessonRepository lessonRepository;

    @Override
    public Lesson save(Lesson lesson) {
        return lessonRepository.save(lesson);
    }

    @Override
    public Lesson findById(UUID id) {
        return lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lección no encontrada"));
    }

    @Override
    public List<Lesson> findAll() {
        return lessonRepository.findAll();
    }

    @Override
    public List<Lesson> findByCourseIdOrdered(UUID courseId) {
        return lessonRepository.findByCourseIdOrderByOrderIndexAsc(courseId);
    }

    @Override
    public Lesson update(Lesson lesson) {
        if (!lessonRepository.existsById(lesson.getId())) {
            throw new RuntimeException("Lección no encontrada");
        }
        return lessonRepository.save(lesson);
    }

    @Override
    public void deleteById(UUID id) {
        lessonRepository.deleteById(id);
    }
}
