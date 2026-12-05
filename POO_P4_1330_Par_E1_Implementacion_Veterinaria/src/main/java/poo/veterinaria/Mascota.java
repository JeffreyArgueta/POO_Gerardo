package poo.veterinaria;

import java.util.ArrayList;
import java.util.List;

public class Mascota {

    private String nombre;
    protected List<Atencion> atenciones = new ArrayList<>();

    public Mascota(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Atencion> getAtenciones() {
        return atenciones;
    }
}
