package edu.unimagdalena.LMS.api.dto;

import java.util.UUID;

public record CourseCreateDto(
        UUID instructorId,
        String title,
        String status,
        Boolean active
) {}
