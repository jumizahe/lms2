package edu.unimagdalena.LMS.service.mapper;

import edu.unimagdalena.LMS.dto.CourseCreateDto;
import edu.unimagdalena.LMS.dto.CourseDto;
import edu.unimagdalena.LMS.entity.Course;
import java.time.Instant;

public class CourseMapper {

    public static Course toEntity(CourseCreateDto request) {
        return Course.builder()
                .instructorId(request.instructorId())
                .title(request.title())
                .status(request.status())
                .active(request.active())
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }

    public static CourseDto toDto(Course course) {
        return new CourseDto(
                course.getId(),
                course.getInstructorId(),
                course.getTitle(),
                course.getStatus(),
                course.getActive(),
                course.getCreatedAt(),
                course.getUpdatedAt()
        );
    }

    public static void patch(Course entity, CourseCreateDto request) {
        if (request.instructorId() != null) entity.setInstructorId(request.instructorId());
        if (request.title() != null) entity.setTitle(request.title());
        if (request.status() != null) entity.setStatus(request.status());
        if (request.active() != null) entity.setActive(request.active());
        entity.setUpdatedAt(Instant.now());
    }
}
