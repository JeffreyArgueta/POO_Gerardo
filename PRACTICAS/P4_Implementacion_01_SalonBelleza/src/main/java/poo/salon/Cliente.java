package poo.salon;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nombre;
    protected List<Cita> citas = new ArrayList<>();

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Cita> getCitas() {
        return citas;
    }
}
