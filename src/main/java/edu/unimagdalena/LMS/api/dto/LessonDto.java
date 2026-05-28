package edu.unimagdalena.LMS.api.dto;

import java.util.UUID;

public record LessonDto(
        UUID id,
        UUID courseId,
        String title,
        int orderIndex
) {}
