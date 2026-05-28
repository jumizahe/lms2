package edu.unimagdalena.LMS.api.dto;

import java.time.Instant;
import java.util.UUID;

public record CourseDto(
        UUID id,
        //UUID instructorId,
        String title,
        String status,
        Boolean active,
        Instant createdAt,
        Instant updatedAt
) {}
