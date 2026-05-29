package edu.unimagdalena.LMS.security;

import edu.unimagdalena.LMS.security.dto.AuthResponse;
import edu.unimagdalena.LMS.security.dto.LoginRequest;
import edu.unimagdalena.LMS.security.dto.RegisterRequest;
import edu.unimagdalena.LMS.security.entity.AppUser;
import edu.unimagdalena.LMS.security.entity.Role;
import edu.unimagdalena.LMS.security.jwt.JwtUtil;
import edu.unimagdalena.LMS.security.repository.AppUserRepository;
import edu.unimagdalena.LMS.security.service.AuthServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock private AppUserRepository appUserRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private JwtUtil jwtUtil;
    @Mock private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthServiceImpl authService;

    private AppUser user;

    @BeforeEach
    void setUp() {
        user = AppUser.builder()
                .id(UUID.randomUUID())
                .username("juanmiguel")
                .password("encoded_pass")
                .role(Role.ROLE_STUDENT)
                .build();
    }

    @Test
    void register_conUsuarioNuevo_debeRetornarToken() {
        RegisterRequest request = new RegisterRequest("juanmiguel", "pass123", Role.ROLE_STUDENT);

        when(appUserRepository.existsByUsername("juanmiguel")).thenReturn(false);
        when(passwordEncoder.encode("pass123")).thenReturn("encoded_pass");
        when(appUserRepository.save(any(AppUser.class))).thenReturn(user);
        when(jwtUtil.generateToken(any())).thenReturn("jwt_token_mock");

        AuthResponse response = authService.register(request);

        assertThat(response.token()).isEqualTo("jwt_token_mock");
        assertThat(response.username()).isEqualTo("juanmiguel");
        assertThat(response.role()).isEqualTo("ROLE_STUDENT");
        verify(appUserRepository).save(any(AppUser.class));
    }

    @Test
    void register_conUsuarioExistente_debeLanzarExcepcion() {
        RegisterRequest request = new RegisterRequest("juanmiguel", "pass123", Role.ROLE_STUDENT);
        when(appUserRepository.existsByUsername("juanmiguel")).thenReturn(true);

        assertThatThrownBy(() -> authService.register(request))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("ya existe");

        verify(appUserRepository, never()).save(any());
    }

    @Test
    void login_conCredencialesValidas_debeRetornarToken() {
        LoginRequest request = new LoginRequest("juanmiguel", "pass123");

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(null);
        when(appUserRepository.findByUsername("juanmiguel")).thenReturn(Optional.of(user));
        when(jwtUtil.generateToken(user)).thenReturn("jwt_token_mock");

        AuthResponse response = authService.login(request);

        assertThat(response.token()).isEqualTo("jwt_token_mock");
        assertThat(response.username()).isEqualTo("juanmiguel");
    }

    @Test
    void login_conUsuarioNoEncontrado_debeLanzarExcepcion() {
        LoginRequest request = new LoginRequest("noexiste", "pass123");

        when(authenticationManager.authenticate(any())).thenReturn(null);
        when(appUserRepository.findByUsername("noexiste")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authService.login(request))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("no encontrado");
    }
}
