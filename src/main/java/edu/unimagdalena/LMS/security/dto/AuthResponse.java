package edu.unimagdalena.LMS.security.dto;

public record AuthResponse(
        String token,
        String username,
        String role
) {}
