package seguros;

import vehiculos.Vehiculo;

public class CoberturaPoliza {

    private final static int EDAD_RECARGO_ALTO = 10;
    private final static int EDAD_RECARGO_MEDIO = 5;
    private final static double RECARGO_ALTO = 0.15;
    private final static double RECARGO_MEDIO = 0.08;

    private TipoCobertura tipo;
    private double primaBase;
    private int mesesVigencia;
    private Vehiculo vehiculo;

    public CoberturaPoliza(TipoCobertura tipo, double primaBase, int mesesVigencia) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de cobertura es obligatorio");
        }
        if (primaBase < 0) {
            throw new IllegalArgumentException("La prima base no puede ser negativa");
        }
        if (mesesVigencia <= 0) {
            throw new IllegalArgumentException("Los meses de vigencia deben ser mayores que 0");
        }
        this.tipo = tipo;
        this.primaBase = primaBase;
        this.mesesVigencia = mesesVigencia;
    }

    public TipoCobertura getTipo() {
        return tipo;
    }

    public double getPrimaBase() {
        return primaBase;
    }

    public int getMesesVigencia() {
        return mesesVigencia;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    /**
     * Edad > 10 años: 15 % de la prima base. Edad > 5 años: 8 %. En caso contrario: 0.
     */
    public double calcularRecargoPorEdad(int edad) {
        if (edad > EDAD_RECARGO_ALTO) {
            return primaBase * RECARGO_ALTO;
        }
        if (edad > EDAD_RECARGO_MEDIO) {
            return primaBase * RECARGO_MEDIO;
        }
        return 0;
    }

    /**
     * Prima de la cobertura = prima base + recargo por la edad del vehículo cubierto (sin vehículo, sin recargo).
     */
    public double calcularPrima(int anioActual) {
        int edad = vehiculo == null ? 0 : vehiculo.getEdad(anioActual);
        return primaBase + calcularRecargoPorEdad(edad);
    }
}
