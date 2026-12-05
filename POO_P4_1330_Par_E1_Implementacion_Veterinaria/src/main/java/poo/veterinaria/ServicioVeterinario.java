package poo.veterinaria;

import java.util.ArrayList;
import java.util.List;

public abstract class ServicioVeterinario {

    private String nombre;
    protected double costoBase;
    protected List<Atencion> atenciones = new ArrayList<>();

    public ServicioVeterinario(String nombre, double costoBase) {
        this.nombre = nombre;
        this.costoBase = costoBase;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }

    public List<Atencion> getAtenciones() {
        return atenciones;
    }

    /**
     * Crea una Atencion y la agrega a la lista del servicio y a la de la mascota.
     */
    public void registrarAtencion(Mascota mascota, double costoAtencion) {
        if (mascota == null) {
            throw new IllegalArgumentException("La mascota no existe");
        }
        if (costoAtencion < 0) {
            throw new IllegalArgumentException("El costo debe ser mayor o igual a 0");
        }
        Atencion atencion = new Atencion(costoAtencion, mascota, this);
        atenciones.add(atencion);
        mascota.getAtenciones().add(atencion);
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Costo base: " + costoBase;
    }
}
