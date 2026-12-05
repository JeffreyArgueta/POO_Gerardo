package poo.proyectos;

import java.util.ArrayList;
import java.util.List;

public class Proyecto {

    private String nombre;
    private List<Tarea> tareas = new ArrayList<>();

    public Proyecto(String nombre) {
        this.nombre = nombre;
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

    public void agregarTarea(Tarea tarea) {
        if (tarea == null) {
            throw new IllegalArgumentException("La tarea no existe");
        }
        tareas.add(tarea);
    }

    /**
     * Suma el costo final de cada tarea del proyecto.
     */
    public double calcularCostoTotal() {
        double costoTotal = 0;
        for (Tarea tarea : tareas) {
            costoTotal += tarea.calcularCostoFinal();
        }
        return costoTotal;
    }

    @Override
    public String toString() {
        return "Proyecto: " + nombre + ", Cantidad de tareas: " + tareas.size();
    }
}
