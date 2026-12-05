import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import cursos.CursoIdioma;
import cursos.CursoIdioma.Nivel;
import cursos.Profesor;
import estudiantes.Estudiante;
import java.util.Date;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class IdiomasUESTest {

    private Profesor profesor;
    private CursoIdioma curso;
    private Estudiante activo;
    private Estudiante inactivo;

    @BeforeEach
    void setUp() {
        profesor = new Profesor(1, "Laura", "Inglés");
        curso = new CursoIdioma("CI-1", "Inglés", 1, Nivel.INTERMEDIO, 10, profesor);
        activo = new Estudiante("0123", "Ana", "Pérez", true);
        inactivo = new Estudiante("0456", "Rosa", "Díaz", false);
    }

    @Test
    @DisplayName("El curso se crea sin matriculados y con la lista vacía")
    void instanciacion() {
        assertEquals(0, curso.getMatriculados());
        assertTrue(curso.getMatriculas().isEmpty());
        assertEquals(profesor, curso.getProfesor());
    }

    @Test
    @DisplayName("Costo = precio por nivel + semanas * 4")
    void costo() {
        assertEquals(65, curso.calcularCostoMatricula(), 0.001);
        assertEquals(51, new CursoIdioma("X", "Y", 5, Nivel.BASICO, 9, profesor).calcularCostoMatricula(), 0.001);
        assertEquals(75, new CursoIdioma("X", "Y", 5, Nivel.AVANZADO, 10, profesor).calcularCostoMatricula(), 0.001);
    }

    @Test
    @DisplayName("Matricular incrementa matriculados y guarda la matrícula")
    void matricular() {
        curso.matricularEstudiante(activo, new Date());
        assertEquals(1, curso.getMatriculados());
        assertEquals(0, curso.getCupoDisponible());
        assertEquals(1, curso.getMatriculas().size());
    }

    @Test
    @DisplayName("Sin cupo la matrícula no se crea")
    void sinCupo() {
        curso.matricularEstudiante(activo, new Date());
        assertThrows(IllegalStateException.class,
                () -> curso.matricularEstudiante(new Estudiante("9", "Luis", "G", true), new Date()));
        assertEquals(1, curso.getMatriculas().size());
        assertEquals(1, curso.getMatriculados());
    }

    @Test
    @DisplayName("Estudiante inactivo: no se crea la matrícula")
    void inactivo() {
        assertThrows(IllegalStateException.class, () -> curso.matricularEstudiante(inactivo, new Date()));
        assertTrue(curso.getMatriculas().isEmpty());
        assertEquals(0, curso.getMatriculados());
    }

    @Test
    @DisplayName("Multiplicidades: profesor y estudiante son obligatorios")
    void multiplicidades() {
        assertThrows(IllegalArgumentException.class, () -> new CursoIdioma("C", "N", 5, Nivel.BASICO, 3, null));
        assertThrows(IllegalArgumentException.class, () -> curso.matricularEstudiante(null, new Date()));
        assertTrue(curso.getMatriculas().isEmpty());
    }
}
