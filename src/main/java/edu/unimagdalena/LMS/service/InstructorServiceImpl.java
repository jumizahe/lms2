package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Instructor;
import edu.unimagdalena.LMS.repository.InstructorRepository;
import edu.unimagdalena.LMS.service.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {
    private final InstructorRepository instructorRepository;

    @Override
    public Instructor save(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    @Override
    public Instructor findById(UUID id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor no encontrado"));
    }

    @Override
    public List<Instructor> findAll() {
        return instructorRepository.findAll();
    }

    @Override
    public List<Instructor> findByEmail(String email) {
        return Collections.singletonList(instructorRepository.findByEmail(email));
    }

    @Override
    public Instructor update(Instructor instructor) {
        if (!instructorRepository.existsById(instructor.getId())) {
            throw new RuntimeException("Instructor no encontrado");
        }
        return instructorRepository.save(instructor);
    }

    @Override
    public void deleteById(UUID id) {
        instructorRepository.deleteById(id);
    }
}
