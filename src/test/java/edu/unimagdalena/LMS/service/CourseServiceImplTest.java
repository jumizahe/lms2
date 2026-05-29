package edu.unimagdalena.LMS.service;

import edu.unimagdalena.LMS.entity.Course;
import edu.unimagdalena.LMS.entity.Instructor;
import edu.unimagdalena.LMS.repository.CourseRepository;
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
class CourseServiceImplTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseServiceImpl courseService;

    private Course course;
    private UUID courseId;
    private UUID instructorId;

    @BeforeEach
    void setUp() {
        courseId = UUID.randomUUID();
        instructorId = UUID.randomUUID();

        Instructor instructor = Instructor.builder()
                .id(instructorId)
                .email("instructor@test.com")
                .fullName("Instructor Test")
                .build();

        course = Course.builder()
                .id(courseId)
                .title("Programación Web")
                .status("ACTIVE")
                .active(true)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .instructor(instructor)
                .build();
    }

    @Test
    void save_debeRetornarCursoGuardado() {
        when(courseRepository.save(course)).thenReturn(course);

        Course result = courseService.save(course);

        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Programación Web");
        verify(courseRepository).save(course);
    }

    @Test
    void findById_cuandoExiste_debeRetornarCurso() {
        when(courseRepository.findById(courseId)).thenReturn(Optional.of(course));

        Course result = courseService.findById(courseId);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(courseId);
    }

    @Test
    void findById_cuandoNoExiste_debeLanzarExcepcion() {
        when(courseRepository.findById(courseId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> courseService.findById(courseId))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Curso no encontrado");
    }

    @Test
    void findAll_debeRetornarListaDeCursos() {
        when(courseRepository.findAll()).thenReturn(List.of(course));

        List<Course> result = courseService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Programación Web");
    }

    @Test
    void findByInstructorId_debeRetornarCursosDelInstructor() {
        when(courseRepository.findByInstructorId(instructorId)).thenReturn(List.of(course));

        List<Course> result = courseService.findByInstructorId(instructorId);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getInstructor().getId()).isEqualTo(instructorId);
    }

    @Test
    void findActiveByInstructorId_debeRetornarSoloCursosActivos() {
        when(courseRepository.findByInstructorIdAndActiveTrue(instructorId)).thenReturn(List.of(course));

        List<Course> result = courseService.findActiveByInstructorId(instructorId);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getActive()).isTrue();
    }

    @Test
    void update_cuandoExiste_debeActualizarCurso() {
        when(courseRepository.existsById(courseId)).thenReturn(true);
        when(courseRepository.save(course)).thenReturn(course);

        Course result = courseService.update(course);

        assertThat(result).isNotNull();
        verify(courseRepository).save(course);
    }

    @Test
    void update_cuandoNoExiste_debeLanzarExcepcion() {
        when(courseRepository.existsById(courseId)).thenReturn(false);

        assertThatThrownBy(() -> courseService.update(course))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Curso no encontrado");

        verify(courseRepository, never()).save(any());
    }

    @Test
    void deleteById_debeInvocarRepositorio() {
        doNothing().when(courseRepository).deleteById(courseId);

        courseService.deleteById(courseId);

        verify(courseRepository).deleteById(courseId);
    }
}
