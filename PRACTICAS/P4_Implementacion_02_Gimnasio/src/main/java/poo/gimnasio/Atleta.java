package poo.gimnasio;

import java.util.ArrayList;
import java.util.List;

public class Atleta {

    private String nombre;
    protected List<Sesion> sesiones = new ArrayList<>();

    public Atleta(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Sesion> getSesiones() {
        return sesiones;
    }

    /**
     * Suma las calorías de todas las sesiones registradas del atleta.
     */
    public double calcularCaloriasTotales() {
        double total = 0;
        for (Sesion sesion : sesiones) {
            total += sesion.getCalorias();
        }
        return total;
    }
}
