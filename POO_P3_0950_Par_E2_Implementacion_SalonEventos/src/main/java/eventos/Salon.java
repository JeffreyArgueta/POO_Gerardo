package eventos;

import java.util.ArrayList;
import java.util.List;

public class Salon {

    private String codigo;
    private String nombre;
    private int cupo;
    private boolean disponible;
    private List<Evento> eventos = new ArrayList<>();

    public Salon(String codigo, String nombre, int cupo, boolean disponible) {
        if (codigo == null || codigo.isBlank() || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El código y el nombre del salón son obligatorios");
        }
        if (cupo <= 0) {
            throw new IllegalArgumentException("El cupo del salón debe ser mayor que 0");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.cupo = cupo;
        this.disponible = disponible;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCupo() {
        return cupo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public List<Evento> getEventos() {
        return eventos;
    }
}
