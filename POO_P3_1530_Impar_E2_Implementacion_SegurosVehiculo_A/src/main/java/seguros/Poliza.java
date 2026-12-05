package seguros;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import personas.Asegurado;
import vehiculos.Vehiculo;

public class Poliza {

    private int numero;
    private LocalDate fechaEmision;
    private double prima;
    private Asegurado asegurado;
    private List<CoberturaPoliza> coberturas = new ArrayList<>();

    /**
     * Asigna número, fecha y asegurado; crea el vehículo con placa, marca y año, lo enlaza a la cobertura recibida
     * y calcula la prima con calcularPrima().
     */
    public Poliza(int numero, LocalDate fechaEmision, Asegurado asegurado, CoberturaPoliza cobertura,
            String placa, String marca, int anio) {
        if (fechaEmision == null) {
            throw new IllegalArgumentException("La fecha de emisión es obligatoria");
        }
        if (asegurado == null) {
            throw new IllegalArgumentException("La póliza debe tener un asegurado");
        }
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.asegurado = asegurado;
        agregarCobertura(cobertura, placa, marca, anio);
        asegurado.getPolizas().add(this);
    }

    public int getNumero() {
        return numero;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public double getPrima() {
        return prima;
    }

    public Asegurado getAsegurado() {
        return asegurado;
    }

    public List<CoberturaPoliza> getCoberturas() {
        return coberturas;
    }

    public void agregarCobertura(CoberturaPoliza cobertura, String placa, String marca, int anio) {
        if (cobertura == null) {
            throw new IllegalArgumentException("La cobertura no existe");
        }
        cobertura.setVehiculo(new Vehiculo(placa, marca, anio));
        coberturas.add(cobertura);
        prima = calcularPrima();
    }

    /**
     * Prima = suma de (prima base + recargo por edad del vehículo) de cada cobertura, usando el año recibido.
     */
    public double calcularPrima(int anioActual) {
        double total = 0;
        for (CoberturaPoliza cobertura : coberturas) {
            total += cobertura.calcularPrima(anioActual);
        }
        return total;
    }

    public double calcularPrima() {
        return calcularPrima(LocalDate.now().getYear());
    }
}
