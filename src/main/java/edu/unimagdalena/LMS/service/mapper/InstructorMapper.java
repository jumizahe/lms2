package edu.unimagdalena.LMS.service.mapper;

import edu.unimagdalena.LMS.dto.InstructorCreateDto;
import edu.unimagdalena.LMS.dto.InstructorDto;
import edu.unimagdalena.LMS.entity.Instructor;
import java.time.Instant;

public class InstructorMapper {

    public static Instructor toEntity(InstructorCreateDto request) {
        return Instructor.builder()
                .email(request.email())
                .fullName(request.fullName())
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }

    public static InstructorDto toDto(Instructor instructor) {
        return new InstructorDto(
                instructor.getId(),
                instructor.getEmail(),
                instructor.getFullName(),
                instructor.getCreatedAt(),
                instructor.getUpdatedAt()
        );
    }

    public static void patch(Instructor entity, InstructorCreateDto request) {
        if (request.email() != null) entity.setEmail(request.email());
        if (request.fullName() != null) entity.setFullName(request.fullName());
        entity.setUpdatedAt(Instant.now());
    }
}
