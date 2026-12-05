package logistica;

import java.util.ArrayList;
import java.util.List;
import operaciones.Encomienda;

public class Sucursal {

    private String codigo;
    private String nombre;
    private String direccion;
    private String telefono;
    private String ciudad;
    private List<Vehiculo> vehiculos = new ArrayList<>();
    private List<Encomienda> encomiendasOrigen = new ArrayList<>();
    private List<Encomienda> encomiendasDestino = new ArrayList<>();

    public Sucursal(String codigo, String nombre, String direccion, String telefono, String ciudad) {
        if (codigo == null || codigo.isBlank() || nombre == null || nombre.isBlank() || direccion == null || direccion.isBlank()
                || telefono == null || telefono.isBlank() || ciudad == null || ciudad.isBlank()) {
            throw new IllegalArgumentException("Todos los datos de la sucursal son obligatorios");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.ciudad = ciudad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCiudad() {
        return ciudad;
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public List<Encomienda> getEncomiendasOrigen() {
        return encomiendasOrigen;
    }

    public List<Encomienda> getEncomiendasDestino() {
        return encomiendasDestino;
    }

    /**
     * Busca entre los vehículos de la sucursal el primero disponible cuya capacidad soporte
     * el peso de la encomienda; lo marca como no disponible y lo asigna a la encomienda.
     */
    public Vehiculo asignarVehiculo(Encomienda encomienda) {
        if (encomienda == null) {
            throw new IllegalArgumentException("La encomienda no existe");
        }
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.isDisponible() && vehiculo.getCapacidadKg() >= encomienda.calcularPesoTotal()) {
                vehiculo.setDisponible(false);
                vehiculo.getEncomiendas().add(encomienda);
                encomienda.setVehiculo(vehiculo);
                return vehiculo;
            }
        }
        throw new IllegalStateException("No hay un vehículo disponible con capacidad suficiente en " + nombre);
    }
}
