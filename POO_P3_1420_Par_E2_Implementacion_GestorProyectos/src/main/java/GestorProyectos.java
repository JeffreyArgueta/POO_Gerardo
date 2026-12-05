import asignaciones.Equipo;
import asignaciones.Participacion;
import java.time.LocalDate;
import personas.Empleado;
import proyectos.Proyecto;
import proyectos.Tarea;
import proyectos.Tarea.EstadoTarea;

public class GestorProyectos {

    public static void main(String[] args) {
        Empleado jefe = new Empleado("01234567-8", "Carla Mena", 20);
        Empleado ana = new Empleado("07654321-0", "Ana Pérez", 12.5);
        Empleado luis = new Empleado("01111111-1", "Luis Gómez", 10);

        System.out.println("=== Proyecto ===");
        Proyecto proyecto = new Proyecto("P-1", "Sistema Web", new Tarea("T-1", "Diseño", EstadoTarea.PENDIENTE));
        proyecto.agregarTarea(new Tarea("T-2", "Desarrollo", EstadoTarea.EN_PROCESO));
        try {
            new Proyecto("P-2", "Sin tareas", null);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== Participaciones ===");
        new Participacion(LocalDate.of(2026, 10, 1), 40, ana, proyecto);
        new Participacion(LocalDate.of(2026, 10, 1), 30, luis, proyecto);
        new Participacion(LocalDate.of(2026, 10, 5), 10, jefe, proyecto);
        System.out.println(proyecto);
        System.out.println("Total de horas: " + proyecto.calcularTotalHoras());
        System.out.println("Costo del proyecto: $" + proyecto.calcularCosto());
        try {
            new Participacion(LocalDate.now(), -5, ana, proyecto);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        try {
            new Participacion(LocalDate.now(), 5, null, proyecto);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== Equipo ===");
        Equipo equipo = new Equipo("Equipo Alfa", jefe, LocalDate.of(2026, 10, 1));
        equipo.agregarSubordinado(ana);
        equipo.agregarSubordinado(luis);
        System.out.println(equipo.getNombre() + " liderado por " + equipo.getJefe().getNombre()
                + " con " + equipo.getSubordinados().size() + " subordinados");
        try {
            new Equipo("Sin jefe", null, LocalDate.now());
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        try {
            equipo.agregarSubordinado(jefe);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
    }
}
