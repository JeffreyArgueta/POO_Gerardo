package poo.evaluaciones;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EvaluacionesTest {

    private Alumno alumno;
    private ExamenParcial parcial;
    private Proyecto sinDefensa;
    private Proyecto conDefensa;

    @BeforeEach
    void setUp() {
        alumno = new Alumno("Ana");
        parcial = new ExamenParcial(20, "PARC1", 0.2);
        sinDefensa = new Proyecto(false, "PROY1", 0.3);
        conDefensa = new Proyecto(true, "PROY2", 0.3);
    }

    // 1. Instanciación

    @Test
    @DisplayName("Alumno se crea con listas vacías")
    void alumnoInstanciado() {
        assertEquals("Ana", alumno.getNombre());
        assertTrue(alumno.getNotas().isEmpty());
    }

    @Test
    @DisplayName("ExamenParcial y Proyecto se crean con sus valores y listas vacías")
    void evaluacionesInstanciadas() {
        assertEquals(20, parcial.getPreguntas());
        assertEquals(0.2, parcial.getPonderacion(), 0.001);
        assertTrue(parcial.getNotas().isEmpty());
        assertTrue(conDefensa.isRequiereDefensa());
        assertTrue(sinDefensa.getNotas().isEmpty());
    }

    // 2. Herencia y polimorfismo

    @Test
    @DisplayName("Las evaluaciones heredan de Evaluacion y toString incluye datos propios")
    void herenciaYToString() {
        assertInstanceOf(Evaluacion.class, parcial);
        assertInstanceOf(Evaluacion.class, conDefensa);
        assertEquals("Nombre: PARC1, Ponderacion: 0.2, Preguntas: 20", parcial.toString());
        assertEquals("Nombre: PROY2, Ponderacion: 0.3, Requiere defensa: true", conDefensa.toString());
    }

    // 3. Operaciones principales

    @Test
    @DisplayName("calificar registra la nota en la evaluación y en el alumno")
    void calificarValido() {
        parcial.calificar(alumno, 7.5);
        assertEquals(1, parcial.getNotas().size());
        assertEquals(7.5, alumno.getNotas().get(0).getNota(), 0.001);
    }

    @Test
    @DisplayName("Proyecto sin defensa usa solo la nota del documento")
    void proyectoSinDefensa() {
        sinDefensa.calificarProyecto(alumno, 8.0, 3.5);
        assertEquals(8.0, alumno.getNotas().get(0).getNota(), 0.001);
    }

    @Test
    @DisplayName("Proyecto con defensa pondera 60% documento y 40% defensa")
    void proyectoConDefensa() {
        conDefensa.calificarProyecto(alumno, 10, 5);
        assertEquals(8.0, alumno.getNotas().get(0).getNota(), 0.001);
    }

    // 4. Validaciones

    @Test
    @DisplayName("calificar con alumno null o nota negativa lanza excepción y no modifica el estado")
    void calificarInvalido() {
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> parcial.calificar(null, 8));
        assertEquals("El alumno no existe", e1.getMessage());
        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> parcial.calificar(alumno, -2));
        assertEquals("Las notas deben ser mayores o igual a 0", e2.getMessage());
        assertTrue(parcial.getNotas().isEmpty());
        assertTrue(alumno.getNotas().isEmpty());
    }

    @Test
    @DisplayName("calificarProyecto valida alumno y ambas notas")
    void calificarProyectoInvalido() {
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class,
                () -> conDefensa.calificarProyecto(null, 9, 7.5));
        assertEquals("El alumno no existe", e1.getMessage());
        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> conDefensa.calificarProyecto(alumno, 10, -2));
        assertEquals("Las notas deben ser mayores o igual a 0", e2.getMessage());
        assertTrue(conDefensa.getNotas().isEmpty());
        assertTrue(alumno.getNotas().isEmpty());
    }

    // 5. Relaciones bidireccionales

    @Test
    @DisplayName("La misma Nota aparece en la evaluación y en el alumno")
    void relacionBidireccional() {
        parcial.calificar(alumno, 9);
        Nota nota = parcial.getNotas().get(0);
        assertTrue(alumno.getNotas().contains(nota));
        assertEquals(alumno, nota.getAlumno());
        assertEquals(parcial, nota.getEvaluacion());
    }
}
