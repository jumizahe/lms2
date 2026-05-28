package edu.unimagdalena.LMS.api;

import edu.unimagdalena.LMS.api.dto.InstructorCreateDto;
import edu.unimagdalena.LMS.api.dto.InstructorDto;
import edu.unimagdalena.LMS.entity.Instructor;
import edu.unimagdalena.LMS.repository.InstructorRepository;  // ← CAMBIA
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.ZoneId;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/instructors")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorRepository instructorRepository;  // ← Repository directo

    // ✅ LISTA TODOS - FUNCIONA CON DB REAL
    @GetMapping
    public ResponseEntity<List<InstructorDto>> findAll() {
        List<Instructor> instructors = instructorRepository.findAll();
        List<InstructorDto> dtos = instructors.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // ✅ POR ID
    @GetMapping("/{id}")
    public ResponseEntity<InstructorDto> findById(@PathVariable UUID id) {
        return instructorRepository.findById(id)
                .map(instructor -> ResponseEntity.ok(toDto(instructor)))
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ POR EMAIL
    @GetMapping("/search/email")
    public ResponseEntity<List<InstructorDto>> findByEmail(@RequestParam String email) {
        List<Instructor> instructors = instructorRepository.findByEmailContainingIgnoreCase(email);
        List<InstructorDto> dtos = instructors.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // ✅ Mapeador


    // Stubs temporales (borra después)
    @PostMapping
    public ResponseEntity<InstructorDto> create(@Valid @RequestBody InstructorCreateDto dto) {
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<InstructorDto> update(@PathVariable UUID id, @Valid @RequestBody InstructorCreateDto dto) {
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        return ResponseEntity.noContent().build();
    }
}
