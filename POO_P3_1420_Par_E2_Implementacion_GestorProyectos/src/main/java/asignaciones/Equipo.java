package asignaciones;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import personas.Empleado;

public class Equipo {

    private String nombre;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Empleado jefe;
    private List<Empleado> subordinados = new ArrayList<>();

    public Equipo(String nombre, Empleado jefe, LocalDate fechaInicio) {
        if (nombre == null || nombre.isBlank() || fechaInicio == null) {
            throw new IllegalArgumentException("El nombre y la fecha de inicio del equipo son obligatorios");
        }
        if (jefe == null) {
            throw new IllegalArgumentException("El equipo debe tener un jefe");
        }
        this.nombre = nombre;
        this.jefe = jefe;
        this.fechaInicio = fechaInicio;
        jefe.getEquiposLiderados().add(this);
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        if (fechaFin != null && fechaFin.isBefore(fechaInicio)) {
            throw new IllegalArgumentException("La fecha de fin no puede ser anterior a la de inicio");
        }
        this.fechaFin = fechaFin;
    }

    public Empleado getJefe() {
        return jefe;
    }

    public List<Empleado> getSubordinados() {
        return subordinados;
    }

    public void agregarSubordinado(Empleado subordinado) {
        if (subordinado == null) {
            throw new IllegalArgumentException("El subordinado no existe");
        }
        if (subordinado == jefe) {
            throw new IllegalArgumentException("El jefe no puede ser su propio subordinado");
        }
        if (subordinados.contains(subordinado)) {
            throw new IllegalArgumentException("El empleado ya pertenece al equipo");
        }
        subordinados.add(subordinado);
        subordinado.getEquiposIntegrados().add(this);
    }
}
