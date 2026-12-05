package poo.tienda;

public class ProductoElectronico extends Producto implements Descontable {

    private final static double FACTOR_IVA = 1.13;
    private final static int DESCUENTO_MINIMO = 5;
    private final static int DESCUENTO_MAXIMO = 50;

    private int descuento;

    public ProductoElectronico(String nombre, double precioBase) {
        super(nombre, precioBase);
    }

    public int getDescuento() {
        return descuento;
    }

    /**
     * Precio final = precioBase * 1.13 (IVA) * (1 - descuento / 100.0).
     */
    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * FACTOR_IVA * (1 - descuento / 100.0);
    }

    /**
     * Solo se aplica si no hay descuento previo (> 0) y el porcentaje está entre 5 y 50 inclusive.
     */
    @Override
    public void aplicarDescuento(int porcentaje) {
        if (descuento > 0 || porcentaje < DESCUENTO_MINIMO || porcentaje > DESCUENTO_MAXIMO) {
            throw new IllegalArgumentException("No se puede aplicar el descuento");
        }
        descuento = porcentaje;
    }

    @Override
    public String toString() {
        return super.toString() + ", Descuento: " + descuento + "%";
    }
}
