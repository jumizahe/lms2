package edu.unimagdalena.LMS.api.dto;

import edu.unimagdalena.LMS.entity.Instructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InstructorDto {
    private UUID id;
    private String email;
    private String fullName;
    private Instant createdAt;
    private Instant updatedAt;
}
