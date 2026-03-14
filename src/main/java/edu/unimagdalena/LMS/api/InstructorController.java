package edu.unimagdalena.LMS.api;

import edu.unimagdalena.LMS.api.dto.InstructorCreateDto;
import edu.unimagdalena.LMS.api.dto.InstructorDto;
import edu.unimagdalena.LMS.service.InstructorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/instructors")
@RequiredArgsConstructor
public class InstructorController {
    private final InstructorService instructorService;

    @PostMapping
    public ResponseEntity<InstructorDto> create(@Valid @RequestBody InstructorCreateDto dto) {
        // Convertir DTO a Entity, guardar, convertir a DTO
        return ResponseEntity.ok(new InstructorDto(null, null, null, null, null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstructorDto> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(new InstructorDto(null, null, null, null, null));
    }

    @GetMapping
    public ResponseEntity<List<InstructorDto>> findAll() {
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/search/email")
    public ResponseEntity<List<InstructorDto>> findByEmail(@RequestParam String email) {
        return ResponseEntity.ok(List.of());
    }

    @PutMapping("/{id}")
    public ResponseEntity<InstructorDto> update(@PathVariable UUID id, @Valid @RequestBody InstructorCreateDto dto) {
        return ResponseEntity.ok(new InstructorDto(null, null, null, null, null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        return ResponseEntity.noContent().build();
    }
}
