package poo.proyectos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ProyectosTest {

    private TareaDesarrollo desarrollo;
    private TareaDisenio disenio;
    private Proyecto proyecto;

    @BeforeEach
    void setUp() {
        desarrollo = new TareaDesarrollo("Backend API", 1000);
        disenio = new TareaDisenio("UI/UX Mobile", 800);
        proyecto = new Proyecto("Redisenio App");
    }

    // 1. Instanciación

    @Test
    @DisplayName("Las tareas se crean con sus valores y prioridad 0")
    void tareasInstanciadas() {
        assertEquals("Backend API", desarrollo.getDescripcion());
        assertEquals(1000, desarrollo.getCostoBase(), 0.001);
        assertEquals(0, disenio.getPrioridad());
    }

    @Test
    @DisplayName("Proyecto se crea con lista de tareas vacía")
    void proyectoInstanciado() {
        assertEquals("Redisenio App", proyecto.getNombre());
        assertTrue(proyecto.getTareas().isEmpty());
    }

    // 2. Herencia y polimorfismo

    @Test
    @DisplayName("Las tareas heredan de Tarea, TareaDisenio es Priorizable y toString incluye datos propios")
    void herenciaYToString() {
        assertInstanceOf(Tarea.class, desarrollo);
        assertInstanceOf(Tarea.class, disenio);
        assertInstanceOf(Priorizable.class, disenio);
        assertEquals("Descripcion: Backend API, Costo base: 1000.0", desarrollo.toString());
        assertEquals("Descripcion: UI/UX Mobile, Costo base: 800.0, Prioridad: 0", disenio.toString());
    }

    // 3. Operaciones principales

    @Test
    @DisplayName("Desarrollo suma 15% de overhead")
    void costoDesarrollo() {
        assertEquals(1150, desarrollo.calcularCostoFinal(), 0.001);
    }

    @Test
    @DisplayName("Diseño sin prioridad cuesta el costo base y con prioridad 3 suma 15%")
    void costoDisenio() {
        assertEquals(800, disenio.calcularCostoFinal(), 0.001);
        disenio.asignarPrioridad(3);
        assertEquals(920, disenio.calcularCostoFinal(), 0.001);
    }

    @Test
    @DisplayName("calcularCostoTotal suma el costo final de las tareas")
    void costoTotal() {
        disenio.asignarPrioridad(3);
        proyecto.agregarTarea(desarrollo);
        proyecto.agregarTarea(disenio);
        assertEquals(2070, proyecto.calcularCostoTotal(), 0.001);
        assertEquals("Proyecto: Redisenio App, Cantidad de tareas: 2", proyecto.toString());
    }

    // 4. Validaciones

    @Test
    @DisplayName("agregarTarea con null lanza excepción y no modifica la lista")
    void agregarTareaNull() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> proyecto.agregarTarea(null));
        assertEquals("La tarea no existe", e.getMessage());
        assertTrue(proyecto.getTareas().isEmpty());
    }

    @Test
    @DisplayName("asignarPrioridad rechaza niveles fuera de 1..5 y asignaciones repetidas")
    void asignarPrioridadInvalida() {
        assertThrows(IllegalArgumentException.class, () -> disenio.asignarPrioridad(0));
        assertThrows(IllegalArgumentException.class, () -> disenio.asignarPrioridad(6));
        assertEquals(0, disenio.getPrioridad());
        disenio.asignarPrioridad(3);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> disenio.asignarPrioridad(2));
        assertEquals("No se puede asignar la prioridad", e.getMessage());
        assertEquals(3, disenio.getPrioridad());
    }

    // 5. Relaciones

    @Test
    @DisplayName("La tarea agregada aparece en la lista del proyecto")
    void relacionProyectoTarea() {
        proyecto.agregarTarea(desarrollo);
        assertTrue(proyecto.getTareas().contains(desarrollo));
    }
}
