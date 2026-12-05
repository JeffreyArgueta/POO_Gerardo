package poo.restaurante;

public class PlatoFrio extends Plato {

    private final static double FACTOR_REFRIGERACION = 1.08;

    public PlatoFrio(String nombre, double precioBase) {
        super(nombre, precioBase);
    }

    /**
     * Precio final = precioBase * 1.08 (8% de servicio de refrigeración).
     */
    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * FACTOR_REFRIGERACION;
    }
}
