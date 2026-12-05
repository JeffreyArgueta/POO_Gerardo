package poo.salon;

public class Cita {

    private double precio;
    private Cliente cliente;
    private ServicioBelleza servicio;

    public Cita(double precio, Cliente cliente, ServicioBelleza servicio) {
        this.precio = precio;
        this.cliente = cliente;
        this.servicio = servicio;
    }

    public double getPrecio() {
        return precio;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ServicioBelleza getServicio() {
        return servicio;
    }
}
