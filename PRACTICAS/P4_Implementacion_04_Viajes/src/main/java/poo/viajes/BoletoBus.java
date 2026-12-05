package poo.viajes;

public class BoletoBus extends Boleto {

    private final static double FACTOR_TERMINAL = 1.05;

    public BoletoBus(String destino, double precioBase) {
        super(destino, precioBase);
    }

    /**
     * Precio final = precioBase * 1.05 (5% de tasa de terminal).
     */
    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * FACTOR_TERMINAL;
    }
}
