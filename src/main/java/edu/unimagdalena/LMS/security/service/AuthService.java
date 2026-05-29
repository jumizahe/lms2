package edu.unimagdalena.LMS.security.service;

import edu.unimagdalena.LMS.security.dto.AuthResponse;
import edu.unimagdalena.LMS.security.dto.LoginRequest;
import edu.unimagdalena.LMS.security.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
