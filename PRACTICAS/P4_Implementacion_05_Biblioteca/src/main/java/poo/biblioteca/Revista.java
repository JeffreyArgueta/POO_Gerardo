package poo.biblioteca;

public class Revista extends Material {

    private final static int EDICION_ANTIGUA = 100;
    private final static double FACTOR_DESCUENTO = 0.8;

    private int numeroEdicion;

    public Revista(String titulo, double costoBase, int numeroEdicion) {
        super(titulo, costoBase);
        this.numeroEdicion = numeroEdicion;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    /**
     * Si la edición es menor que 100: costoBase * 0.8. En caso contrario: costoBase.
     */
    @Override
    public double calcularCostoFinal() {
        return numeroEdicion < EDICION_ANTIGUA ? getCostoBase() * FACTOR_DESCUENTO : getCostoBase();
    }

    @Override
    public String toString() {
        return super.toString() + ", Edicion: " + numeroEdicion;
    }
}
