package edu.unimagdalena.LMS.api;

import edu.unimagdalena.LMS.api.dto.StudentCreateDto;
import edu.unimagdalena.LMS.api.dto.StudentDto;
import edu.unimagdalena.LMS.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentDto> create(@Valid @RequestBody StudentCreateDto dto) {
        return ResponseEntity.ok(new StudentDto(null, null, null, null, null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(new StudentDto(null, null, null, null, null));
    }

    @GetMapping
    public ResponseEntity<List<StudentDto>> findAll() {
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/search/email")
    public ResponseEntity<List<StudentDto>> findByEmail(@RequestParam String email) {
        return ResponseEntity.ok(List.of());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> update(@PathVariable UUID id, @Valid @RequestBody StudentCreateDto dto) {
        return ResponseEntity.ok(new StudentDto(null, null, null, null, null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        return ResponseEntity.noContent().build();
    }
}
