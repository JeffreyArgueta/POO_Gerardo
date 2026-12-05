package poo.restaurante;

public class PlatoCaliente extends Plato implements Personalizable {

    private double costoExtras;

    public PlatoCaliente(String nombre, double precioBase) {
        super(nombre, precioBase);
    }

    public double getCostoExtras() {
        return costoExtras;
    }

    /**
     * Precio final = precioBase + costoExtras.
     */
    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() + costoExtras;
    }

    /**
     * Solo se agrega si no hay extra previo (> 0) y el costo recibido es mayor que 0.
     */
    @Override
    public void agregarExtra(double costoExtra) {
        if (costoExtras > 0 || costoExtra <= 0) {
            throw new IllegalArgumentException("No se puede agregar el extra");
        }
        costoExtras = costoExtra;
    }

    @Override
    public String toString() {
        return super.toString() + ", Costo extras: " + costoExtras;
    }
}
