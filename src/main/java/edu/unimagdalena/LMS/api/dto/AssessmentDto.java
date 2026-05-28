package edu.unimagdalena.LMS.api.dto;

import java.time.Instant;
import java.util.UUID;

public record AssessmentDto(
        UUID id,
        UUID studentId,
        UUID courseId,
        String type,
        int score,
        Instant takenAt
) {}
