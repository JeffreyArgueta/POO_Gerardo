package proyectos;

import asignaciones.Participacion;
import java.util.ArrayList;
import java.util.List;

public class Proyecto {

    private String codigo;
    private String nombre;
    private List<Tarea> tareas = new ArrayList<>();
    private List<Participacion> participaciones = new ArrayList<>();

    /**
     * Un proyecto se compone de 1..* tareas: la primera es obligatoria al crearlo.
     */
    public Proyecto(String codigo, String nombre, Tarea tareaInicial) {
        if (codigo == null || codigo.isBlank() || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El código y el nombre del proyecto son obligatorios");
        }
        if (tareaInicial == null) {
            throw new IllegalArgumentException("El proyecto debe tener al menos una tarea");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.tareas.add(tareaInicial);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    public List<Participacion> getParticipaciones() {
        return participaciones;
    }

    public void agregarTarea(Tarea tarea) {
        if (tarea == null) {
            throw new IllegalArgumentException("La tarea no existe");
        }
        tareas.add(tarea);
    }

    /**
     * Suma las horas de todas las participaciones del proyecto.
     */
    public int calcularTotalHoras() {
        int total = 0;
        for (Participacion participacion : participaciones) {
            total += participacion.getHoras();
        }
        return total;
    }

    /**
     * Suma el costo (horas * pagoHora) de todas las participaciones del proyecto.
     */
    public double calcularCosto() {
        double total = 0;
        for (Participacion participacion : participaciones) {
            total += participacion.calcularCosto();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Proyecto " + codigo + " - " + nombre + " (" + tareas.size() + " tareas, " + calcularTotalHoras() + " horas)";
    }
}
