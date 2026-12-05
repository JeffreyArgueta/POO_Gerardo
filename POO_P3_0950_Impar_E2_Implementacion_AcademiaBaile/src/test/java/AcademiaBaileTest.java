import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import alumnos.Alumno;
import clases.ClaseBaile;
import clases.ClaseBaile.NivelBaile;
import clases.Instructor;
import java.util.Date;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AcademiaBaileTest {

    private Instructor instructor;
    private ClaseBaile clase;
    private Alumno alumno;

    @BeforeEach
    void setUp() {
        instructor = new Instructor(1, "Carla", "Salsa");
        clase = new ClaseBaile("CB-1", "Salsa", 1, NivelBaile.INTERMEDIO, 4, instructor);
        alumno = new Alumno("0123", "Ana", "Pérez");
    }

    @Test
    @DisplayName("La clase se crea sin inscritos y con la lista vacía")
    void instanciacion() {
        assertEquals(0, clase.getInscritos());
        assertTrue(clase.getInscripciones().isEmpty());
        assertEquals(instructor, clase.getInstructor());
    }

    @Test
    @DisplayName("Costo = precio por nivel + semanas * 5")
    void costo() {
        assertEquals(40, clase.calcularCostoInscripcion(), 0.001);
        assertEquals(60, new ClaseBaile("X-1", "Y", 5, NivelBaile.AVANZADO, 6, instructor).calcularCostoInscripcion(), 0.001);
    }

    @Test
    @DisplayName("Inscribir incrementa inscritos y guarda la inscripción")
    void inscribir() {
        clase.inscribirAlumno(alumno, new Date());
        assertEquals(1, clase.getInscritos());
        assertEquals(0, clase.getCuposDisponibles());
        assertEquals(1, clase.getInscripciones().size());
    }

    @Test
    @DisplayName("Sin cupo la inscripción no se crea")
    void sinCupo() {
        clase.inscribirAlumno(alumno, new Date());
        assertThrows(RuntimeException.class, () -> clase.inscribirAlumno(new Alumno("9", "Luis", "G"), new Date()));
        assertEquals(1, clase.getInscripciones().size());
        assertEquals(1, clase.getInscritos());
    }

    @Test
    @DisplayName("Multiplicidades: instructor y alumno son obligatorios")
    void multiplicidades() {
        assertThrows(IllegalArgumentException.class, () -> new ClaseBaile("C", "N", 5, NivelBaile.AVANZADO, 3, null));
        assertThrows(IllegalArgumentException.class, () -> clase.inscribirAlumno(null, new Date()));
        assertTrue(clase.getInscripciones().isEmpty());
    }
}
