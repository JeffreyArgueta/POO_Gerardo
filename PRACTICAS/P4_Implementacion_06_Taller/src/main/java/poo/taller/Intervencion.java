package poo.taller;

public class Intervencion {

    private double costo;
    private Vehiculo vehiculo;
    private Servicio servicio;

    public Intervencion(double costo, Vehiculo vehiculo, Servicio servicio) {
        this.costo = costo;
        this.vehiculo = vehiculo;
        this.servicio = servicio;
    }

    public double getCosto() {
        return costo;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public Servicio getServicio() {
        return servicio;
    }
}
