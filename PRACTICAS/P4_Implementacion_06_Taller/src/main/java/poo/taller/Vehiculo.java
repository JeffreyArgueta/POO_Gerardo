package poo.taller;

import java.util.ArrayList;
import java.util.List;

public class Vehiculo {

    private String placa;
    protected List<Intervencion> intervenciones = new ArrayList<>();

    public Vehiculo(String placa) {
        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public List<Intervencion> getIntervenciones() {
        return intervenciones;
    }

    /**
     * Suma los costos de todas las intervenciones registradas del vehículo.
     */
    public double calcularGastoTotal() {
        double total = 0;
        for (Intervencion intervencion : intervenciones) {
            total += intervencion.getCosto();
        }
        return total;
    }
}
