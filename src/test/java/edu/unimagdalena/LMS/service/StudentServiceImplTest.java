package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Student;
import edu.unimagdalena.LMS.repository.StudentRepository;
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
class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    private Student student;
    private UUID id;

    @BeforeEach
    void setUp() {
        id = UUID.randomUUID();
        student = Student.builder()
                .id(id)
                .email("juan@test.com")
                .fullName("Juan Pérez")
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }

    @Test
    void save_debeRetornarStudentGuardado() {
        when(studentRepository.save(student)).thenReturn(student);

        Student result = studentService.save(student);

        assertThat(result).isNotNull();
        assertThat(result.getEmail()).isEqualTo("juan@test.com");
        verify(studentRepository).save(student);
    }

    @Test
    void findById_cuandoExiste_debeRetornarStudent() {
        when(studentRepository.findById(id)).thenReturn(Optional.of(student));

        Student result = studentService.findById(id);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(id);
    }

    @Test
    void findById_cuandoNoExiste_debeLanzarExcepcion() {
        when(studentRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.findById(id))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Student no encontrado");
    }

    @Test
    void findAll_debeRetornarListaDeStudents() {
        when(studentRepository.findAll()).thenReturn(List.of(student));

        List<Student> result = studentService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getFullName()).isEqualTo("Juan Pérez");
    }

    @Test
    void findByEmail_debeRetornarStudent() {
        when(studentRepository.findByEmail("juan@test.com")).thenReturn(student);

        List<Student> result = studentService.findByEmail("juan@test.com");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getEmail()).isEqualTo("juan@test.com");
    }

    @Test
    void update_cuandoExiste_debeActualizar() {
        when(studentRepository.existsById(id)).thenReturn(true);
        when(studentRepository.save(student)).thenReturn(student);

        Student result = studentService.update(student);

        assertThat(result).isNotNull();
        verify(studentRepository).save(student);
    }

    @Test
    void update_cuandoNoExiste_debeLanzarExcepcion() {
        when(studentRepository.existsById(id)).thenReturn(false);

        assertThatThrownBy(() -> studentService.update(student))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Student no encontrado");

        verify(studentRepository, never()).save(any());
    }

    @Test
    void deleteById_debeInvocarRepositorio() {
        doNothing().when(studentRepository).deleteById(id);

        studentService.deleteById(id);

        verify(studentRepository).deleteById(id);
    }
}
