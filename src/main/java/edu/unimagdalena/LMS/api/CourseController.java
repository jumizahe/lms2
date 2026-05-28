package edu.unimagdalena.LMS.api;

import edu.unimagdalena.LMS.api.dto.CourseCreateDto;
import edu.unimagdalena.LMS.api.dto.CourseDto;
import edu.unimagdalena.LMS.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<CourseDto> create(@Valid @RequestBody CourseCreateDto dto) {
        return ResponseEntity.ok(new CourseDto(null, null, null, null, null, null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDto> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(new CourseDto( null, null, null, null, null, null));
    }

    @GetMapping
    public ResponseEntity<List<CourseDto>> findAll() {
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/instructor/{instructorId}")
    public ResponseEntity<List<CourseDto>> findByInstructorId(@PathVariable UUID instructorId) {
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/instructor/{instructorId}/active")
    public ResponseEntity<List<CourseDto>> findActiveByInstructorId(@PathVariable UUID instructorId) {
        return ResponseEntity.ok(List.of());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseDto> update(@PathVariable UUID id, @Valid @RequestBody CourseCreateDto dto) {
        return ResponseEntity.ok(new CourseDto( null, null, null, null, null, null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        return ResponseEntity.noContent().build();
    }
}
