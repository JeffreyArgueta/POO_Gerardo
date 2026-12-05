package polizas;

import asegurados.Asegurado;
import java.time.LocalDate;
import vehiculos.Vehiculo;

public class Poliza {

    private int numero;
    private LocalDate fechaEmision;
    private double prima;
    private Asegurado asegurado;
    private CoberturaPoliza cobertura;
    private Vehiculo vehiculo;

    /**
     * Asigna número, fecha, asegurado y cobertura; crea el vehículo con placa, marca y año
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
        if (cobertura == null) {
            throw new IllegalArgumentException("La póliza debe tener una cobertura");
        }
        this.vehiculo = new Vehiculo(placa, marca, anio);
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.asegurado = asegurado;
        this.cobertura = cobertura;
        this.prima = calcularPrima();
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

    public CoberturaPoliza getCobertura() {
        return cobertura;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    /**
     * Prima = prima base de la cobertura + recargo por la edad del vehículo (según el año recibido).
     */
    public double calcularPrima(int anioActual) {
        return cobertura.calcularPrima(vehiculo.getEdad(anioActual));
    }

    public double calcularPrima() {
        return calcularPrima(LocalDate.now().getYear());
    }
}
