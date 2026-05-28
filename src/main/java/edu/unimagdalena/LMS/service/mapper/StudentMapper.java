package edu.unimagdalena.LMS.service.mapper;

import edu.unimagdalena.LMS.api.dto.StudentCreateDto;
import edu.unimagdalena.LMS.api.dto.StudentDto;
import edu.unimagdalena.LMS.entity.Student;
import java.time.Instant;

public class StudentMapper {

    public static Student toEntity(StudentCreateDto request) {
        return Student.builder()
                .email(request.email())
                .fullName(request.fullName())
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }

    public static StudentDto toDto(Student student) {
        return new StudentDto(
                student.getId(),
                student.getEmail(),
                student.getFullName(),
                student.getCreatedAt(),
                student.getUpdatedAt()
        );
    }

    public static void patch(Student entity, StudentCreateDto request) {
        if (request.email() != null) entity.setEmail(request.email());
        if (request.fullName() != null) entity.setFullName(request.fullName());
        entity.setUpdatedAt(Instant.now());
    }
}
