package asignaciones;

import java.time.LocalDate;
import personas.Empleado;
import proyectos.Proyecto;

public class Participacion {

    private LocalDate fechaAsignacion;
    private int horas;
    private Empleado empleado;
    private Proyecto proyecto;

    public Participacion(LocalDate fechaAsignacion, int horas, Empleado empleado, Proyecto proyecto) {
        if (fechaAsignacion == null) {
            throw new IllegalArgumentException("La fecha de asignación es obligatoria");
        }
        if (horas < 0) {
            throw new IllegalArgumentException("Las horas deben ser mayores o iguales a 0");
        }
        if (empleado == null) {
            throw new IllegalArgumentException("La participación debe tener un empleado");
        }
        if (proyecto == null) {
            throw new IllegalArgumentException("La participación debe tener un proyecto");
        }
        this.fechaAsignacion = fechaAsignacion;
        this.horas = horas;
        this.empleado = empleado;
        this.proyecto = proyecto;
        empleado.getParticipaciones().add(this);
        proyecto.getParticipaciones().add(this);
    }

    public LocalDate getFechaAsignacion() {
        return fechaAsignacion;
    }

    public int getHoras() {
        return horas;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public Proyecto getProyecto() {
        return proyecto;
    }

    /**
     * Costo = horas * pagoHora del empleado.
     */
    public double calcularCosto() {
        return horas * empleado.getPagoHora();
    }
}
