package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Student;
import edu.unimagdalena.LMS.repository.StudentRepository;
import edu.unimagdalena.LMS.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    @Override
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student findById(UUID id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student no encontrado"));
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public List<Student> findByEmail(String email) {
        return Collections.singletonList(studentRepository.findByEmail(email));
    }

    @Override
    public Student update(Student student) {
        if (!studentRepository.existsById(student.getId())) {
            throw new RuntimeException("Student no encontrado");
        }
        return studentRepository.save(student);
    }

    @Override
    public void deleteById(UUID id) {
        studentRepository.deleteById(id);
    }
}
