package personas;

import asignaciones.Equipo;
import asignaciones.Participacion;
import java.util.ArrayList;
import java.util.List;

public class Empleado {

    private String dui;
    private String nombre;
    private double pagoHora;
    private List<Participacion> participaciones = new ArrayList<>();
    private List<Equipo> equiposLiderados = new ArrayList<>();
    private List<Equipo> equiposIntegrados = new ArrayList<>();

    public Empleado(String dui, String nombre, double pagoHora) {
        if (dui == null || dui.isBlank() || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El DUI y el nombre del empleado son obligatorios");
        }
        if (pagoHora < 0) {
            throw new IllegalArgumentException("El pago por hora no puede ser negativo");
        }
        this.dui = dui;
        this.nombre = nombre;
        this.pagoHora = pagoHora;
    }

    public String getDui() {
        return dui;
    }

    public void setDui(String dui) {
        this.dui = dui;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPagoHora() {
        return pagoHora;
    }

    public void setPagoHora(double pagoHora) {
        this.pagoHora = pagoHora;
    }

    public List<Participacion> getParticipaciones() {
        return participaciones;
    }

    public List<Equipo> getEquiposLiderados() {
        return equiposLiderados;
    }

    public List<Equipo> getEquiposIntegrados() {
        return equiposIntegrados;
    }
}
