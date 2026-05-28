package edu.unimagdalena.LMS.api.dto;

import java.time.Instant;
import java.util.UUID;

public record StudentDto(
        UUID id,
        String email,
        String fullName,
        Instant createdAt,
        Instant updatedAt
) {}
