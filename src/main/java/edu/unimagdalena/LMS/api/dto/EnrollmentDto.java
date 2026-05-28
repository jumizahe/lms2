package edu.unimagdalena.LMS.api.dto;

import java.time.Instant;
import java.util.UUID;

public record EnrollmentDto(
        UUID id,
        UUID studentId,
        UUID courseId,
        String status,
        Instant enrolledAt
) {}
