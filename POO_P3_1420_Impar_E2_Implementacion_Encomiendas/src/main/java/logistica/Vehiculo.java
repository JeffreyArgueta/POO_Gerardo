package logistica;

import java.util.ArrayList;
import java.util.List;
import operaciones.Encomienda;

public class Vehiculo {

    private String numeroPlaca;
    private double capacidadKg;
    private boolean disponible;
    private Sucursal sucursal;
    private List<Encomienda> encomiendas = new ArrayList<>();

    public Vehiculo(String numeroPlaca, double capacidadKg, boolean disponible, Sucursal sucursal) {
        if (numeroPlaca == null || numeroPlaca.isBlank()) {
            throw new IllegalArgumentException("La placa del vehículo es obligatoria");
        }
        if (capacidadKg <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que 0");
        }
        if (sucursal == null) {
            throw new IllegalArgumentException("El vehículo debe pertenecer a una sucursal");
        }
        this.numeroPlaca = numeroPlaca;
        this.capacidadKg = capacidadKg;
        this.disponible = disponible;
        this.sucursal = sucursal;
        sucursal.getVehiculos().add(this);
    }

    public String getNumeroPlaca() {
        return numeroPlaca;
    }

    public double getCapacidadKg() {
        return capacidadKg;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public Sucursal getSucursal() {
        return sucursal;
    }

    public List<Encomienda> getEncomiendas() {
        return encomiendas;
    }
}
