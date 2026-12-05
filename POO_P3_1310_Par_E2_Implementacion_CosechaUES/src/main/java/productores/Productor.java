package productores;

import fincas.Finca;
import java.util.ArrayList;
import java.util.List;

public class Productor {

    private String dui;
    private String nombre;
    private String telefono;
    private List<Finca> fincas = new ArrayList<>();

    public Productor(String dui, String nombre, String telefono) {
        if (dui == null || dui.isBlank() || nombre == null || nombre.isBlank() || telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("El DUI, el nombre y el teléfono del productor son obligatorios");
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

    public List<Finca> getFincas() {
        return fincas;
    }
}
