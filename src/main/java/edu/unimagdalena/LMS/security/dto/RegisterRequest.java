package edu.unimagdalena.LMS.security.dto;

import edu.unimagdalena.LMS.security.entity.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterRequest(
        @NotBlank String username,
        @NotBlank String password,
        @NotNull  Role role
) {}
