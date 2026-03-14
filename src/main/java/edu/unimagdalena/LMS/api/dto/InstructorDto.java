package edu.unimagdalena.LMS.api.dto;

import java.time.Instant;
import java.util.UUID;

public record InstructorDto(
        UUID id,
        String email,
        String fullName,
        Instant createdAt,
        Instant updatedAt
) {}

