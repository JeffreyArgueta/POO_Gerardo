package poo.gimnasio;

import java.util.ArrayList;
import java.util.List;

public abstract class Rutina {

    private String nombre;
    protected double caloriasEstimadas;
    protected List<Sesion> sesiones = new ArrayList<>();

    public Rutina(String nombre, double caloriasEstimadas) {
        this.nombre = nombre;
        this.caloriasEstimadas = caloriasEstimadas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCaloriasEstimadas() {
        return caloriasEstimadas;
    }

    public void setCaloriasEstimadas(double caloriasEstimadas) {
        this.caloriasEstimadas = caloriasEstimadas;
    }

    public List<Sesion> getSesiones() {
        return sesiones;
    }

    /**
     * Crea una Sesion y la agrega a la lista de la rutina y a la del atleta.
     */
    public void registrarSesion(Atleta atleta, double caloriasQuemadas) {
        if (atleta == null) {
            throw new IllegalArgumentException("El atleta no existe");
        }
        if (caloriasQuemadas < 0) {
            throw new IllegalArgumentException("Las calorías deben ser mayores o igual a 0");
        }
        Sesion sesion = new Sesion(caloriasQuemadas, atleta, this);
        sesiones.add(sesion);
        atleta.getSesiones().add(sesion);
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Calorias estimadas: " + caloriasEstimadas;
    }
}
