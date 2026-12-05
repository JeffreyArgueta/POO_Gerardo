package poo.viajes;

public class BoletoAvion extends Boleto implements Asegurable {

    private final static double TASA_AEROPUERTO = 15;

    private double costoSeguro;

    public BoletoAvion(String destino, double precioBase) {
        super(destino, precioBase);
    }

    public double getCostoSeguro() {
        return costoSeguro;
    }

    /**
     * Precio final = precioBase + TASA_AEROPUERTO + costoSeguro.
     */
    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() + TASA_AEROPUERTO + costoSeguro;
    }

    /**
     * Solo se contrata si no hay seguro previo (> 0) y el costo recibido es mayor que 0.
     */
    @Override
    public void contratarSeguro(double costoSeguro) {
        if (this.costoSeguro > 0 || costoSeguro <= 0) {
            throw new IllegalArgumentException("No se puede contratar el seguro");
        }
        this.costoSeguro = costoSeguro;
    }

    @Override
    public String toString() {
        return super.toString() + ", Costo seguro: " + costoSeguro;
    }
}
