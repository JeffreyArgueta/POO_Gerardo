import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import asignaciones.Equipo;
import asignaciones.Participacion;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personas.Empleado;
import proyectos.Proyecto;
import proyectos.Tarea;
import proyectos.Tarea.EstadoTarea;

class GestorProyectosTest {

    private Empleado ana;
    private Empleado jefe;
    private Proyecto proyecto;

    @BeforeEach
    void setUp() {
        ana = new Empleado("1", "Ana", 12.5);
        jefe = new Empleado("2", "Carla", 20);
        proyecto = new Proyecto("P-1", "Web", new Tarea("T-1", "Diseño", EstadoTarea.PENDIENTE));
    }

    @Test
    @DisplayName("Proyecto exige al menos una tarea")
    void tareaObligatoria() {
        assertEquals(1, proyecto.getTareas().size());
        assertThrows(IllegalArgumentException.class, () -> new Proyecto("P", "N", null));
        assertThrows(IllegalArgumentException.class, () -> proyecto.agregarTarea(null));
    }

    @Test
    @DisplayName("Participación se registra en empleado y proyecto")
    void participacion() {
        Participacion p = new Participacion(LocalDate.now(), 10, ana, proyecto);
        assertTrue(ana.getParticipaciones().contains(p));
        assertTrue(proyecto.getParticipaciones().contains(p));
    }

    @Test
    @DisplayName("calcularCosto = horas * pagoHora; el proyecto suma horas y costos")
    void costos() {
        new Participacion(LocalDate.now(), 10, ana, proyecto);
        new Participacion(LocalDate.now(), 5, jefe, proyecto);
        assertEquals(125, proyecto.getParticipaciones().get(0).calcularCosto(), 0.001);
        assertEquals(15, proyecto.calcularTotalHoras());
        assertEquals(225, proyecto.calcularCosto(), 0.001);
    }

    @Test
    @DisplayName("Participación inválida no se crea")
    void invalidas() {
        assertThrows(IllegalArgumentException.class, () -> new Participacion(LocalDate.now(), -1, ana, proyecto));
        assertThrows(IllegalArgumentException.class, () -> new Participacion(LocalDate.now(), 1, null, proyecto));
        assertThrows(IllegalArgumentException.class, () -> new Participacion(LocalDate.now(), 1, ana, null));
        assertTrue(proyecto.getParticipaciones().isEmpty());
        assertEquals(0, proyecto.calcularTotalHoras());
    }

    @Test
    @DisplayName("Equipo requiere jefe y enlaza subordinados en ambos sentidos")
    void equipo() {
        assertThrows(IllegalArgumentException.class, () -> new Equipo("E", null, LocalDate.now()));
        Equipo e = new Equipo("Alfa", jefe, LocalDate.of(2026, 1, 1));
        e.agregarSubordinado(ana);
        assertTrue(jefe.getEquiposLiderados().contains(e));
        assertTrue(ana.getEquiposIntegrados().contains(e));
        assertThrows(IllegalArgumentException.class, () -> e.agregarSubordinado(jefe));
        assertThrows(IllegalArgumentException.class, () -> e.agregarSubordinado(ana));
        assertThrows(IllegalArgumentException.class, () -> e.setFechaFin(LocalDate.of(2025, 1, 1)));
    }
}
