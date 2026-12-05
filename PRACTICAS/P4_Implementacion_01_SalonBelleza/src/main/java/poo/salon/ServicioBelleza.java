package poo.salon;

import java.util.ArrayList;
import java.util.List;

public abstract class ServicioBelleza {

    private String nombre;
    protected double precioBase;
    protected List<Cita> citas = new ArrayList<>();

    public ServicioBelleza(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public List<Cita> getCitas() {
        return citas;
    }

    /**
     * Crea una Cita y la agrega a la lista del servicio y a la del cliente.
     */
    public void registrarCita(Cliente cliente, double precioCita) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no existe");
        }
        if (precioCita < 0) {
            throw new IllegalArgumentException("El precio debe ser mayor o igual a 0");
        }
        Cita cita = new Cita(precioCita, cliente, this);
        citas.add(cita);
        cliente.getCitas().add(cita);
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Precio base: " + precioBase;
    }
}
