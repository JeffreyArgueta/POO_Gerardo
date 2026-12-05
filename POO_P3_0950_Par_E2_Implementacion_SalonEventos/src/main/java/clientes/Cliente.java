package clientes;

import java.util.ArrayList;
import java.util.List;
import reservas.Reserva;

public class Cliente {

    private String dui;
    private String nombre;
    private String telefono;
    private List<Reserva> reservas = new ArrayList<>();

    public Cliente(String dui, String nombre, String telefono) {
        if (dui == null || dui.isBlank() || nombre == null || nombre.isBlank() || telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("El DUI, el nombre y el teléfono del cliente son obligatorios");
        }
        this.dui = dui;
        this.nombre = nombre;
        this.telefono = telefono;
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
}
