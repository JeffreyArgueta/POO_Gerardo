package poo.taller;

import java.util.ArrayList;
import java.util.List;

public abstract class Servicio {

    private String nombre;
    protected double costoEstimado;
    protected List<Intervencion> intervenciones = new ArrayList<>();

    public Servicio(String nombre, double costoEstimado) {
        this.nombre = nombre;
        this.costoEstimado = costoEstimado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCostoEstimado() {
        return costoEstimado;
    }

    public void setCostoEstimado(double costoEstimado) {
        this.costoEstimado = costoEstimado;
    }

    public List<Intervencion> getIntervenciones() {
        return intervenciones;
    }

    /**
     * Crea una Intervencion y la agrega a la lista del servicio y a la del vehículo.
     */
    public void registrarIntervencion(Vehiculo vehiculo, double costo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no existe");
        }
        if (costo < 0) {
            throw new IllegalArgumentException("El costo debe ser mayor o igual a 0");
        }
        Intervencion intervencion = new Intervencion(costo, vehiculo, this);
        intervenciones.add(intervencion);
        vehiculo.getIntervenciones().add(intervencion);
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Costo estimado: " + costoEstimado;
    }
}
