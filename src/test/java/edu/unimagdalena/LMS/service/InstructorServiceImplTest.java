package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Instructor;
import edu.unimagdalena.LMS.repository.InstructorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InstructorServiceImplTest {

    @Mock
    private InstructorRepository instructorRepository;

    @InjectMocks
    private InstructorServiceImpl instructorService;

    private Instructor instructor;
    private UUID id;

    @BeforeEach
    void setUp() {
        id = UUID.randomUUID();
        instructor = Instructor.builder()
                .id(id)
                .email("prof@test.com")
                .fullName("Profesor Test")
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }

    @Test
    void save_debeRetornarInstructorGuardado() {
        when(instructorRepository.save(instructor)).thenReturn(instructor);

        Instructor result = instructorService.save(instructor);

        assertThat(result).isNotNull();
        assertThat(result.getEmail()).isEqualTo("prof@test.com");
        verify(instructorRepository).save(instructor);
    }

    @Test
    void findById_cuandoExiste_debeRetornarInstructor() {
        when(instructorRepository.findById(id)).thenReturn(Optional.of(instructor));

        Instructor result = instructorService.findById(id);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(id);
    }

    @Test
    void findById_cuandoNoExiste_debeLanzarExcepcion() {
        when(instructorRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> instructorService.findById(id))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Instructor no encontrado");
    }

    @Test
    void findAll_debeRetornarListaDeInstructores() {
        when(instructorRepository.findAll()).thenReturn(List.of(instructor));

        List<Instructor> result = instructorService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getFullName()).isEqualTo("Profesor Test");
    }

    @Test
    void findByEmail_debeRetornarInstructor() {
        when(instructorRepository.findByEmail("prof@test.com")).thenReturn(instructor);

        List<Instructor> result = instructorService.findByEmail("prof@test.com");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getEmail()).isEqualTo("prof@test.com");
    }

    @Test
    void update_cuandoExiste_debeActualizar() {
        when(instructorRepository.existsById(id)).thenReturn(true);
        when(instructorRepository.save(instructor)).thenReturn(instructor);

        Instructor result = instructorService.update(instructor);

        assertThat(result).isNotNull();
        verify(instructorRepository).save(instructor);
    }

    @Test
    void update_cuandoNoExiste_debeLanzarExcepcion() {
        when(instructorRepository.existsById(id)).thenReturn(false);

        assertThatThrownBy(() -> instructorService.update(instructor))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Instructor no encontrado");

        verify(instructorRepository, never()).save(any());
    }

    @Test
    void deleteById_debeInvocarRepositorio() {
        doNothing().when(instructorRepository).deleteById(id);

        instructorService.deleteById(id);

        verify(instructorRepository).deleteById(id);
    }
}
