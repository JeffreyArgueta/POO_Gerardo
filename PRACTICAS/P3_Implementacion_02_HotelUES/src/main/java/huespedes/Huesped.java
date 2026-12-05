package huespedes;

import estadias.Estadia;
import java.util.ArrayList;
import java.util.List;

public class Huesped {

    private String dui;
    private String nombre;
    private Categoria categoria;
    private List<Estadia> estadias = new ArrayList<>();

    public Huesped(String dui, String nombre, Categoria categoria) {
        if (dui == null || dui.isBlank() || nombre == null || nombre.isBlank() || categoria == null) {
            throw new IllegalArgumentException("El DUI, el nombre y la categoría del huésped son obligatorios");
        }
        this.dui = dui;
        this.nombre = nombre;
        this.categoria = categoria;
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

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public List<Estadia> getEstadias() {
        return estadias;
    }
}
