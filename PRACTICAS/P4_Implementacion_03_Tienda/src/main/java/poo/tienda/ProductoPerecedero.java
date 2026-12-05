package poo.tienda;

public class ProductoPerecedero extends Producto {

    private final static int DIAS_REBAJA = 3;
    private final static double FACTOR_REBAJA = 0.7;

    private int diasParaVencer;

    public ProductoPerecedero(String nombre, double precioBase, int diasParaVencer) {
        super(nombre, precioBase);
        this.diasParaVencer = diasParaVencer;
    }

    public int getDiasParaVencer() {
        return diasParaVencer;
    }

    public void setDiasParaVencer(int diasParaVencer) {
        this.diasParaVencer = diasParaVencer;
    }

    /**
     * Si faltan 3 días o menos para vencer: precioBase * 0.7 (30% de rebaja). Si no: precioBase.
     */
    @Override
    public double calcularPrecioFinal() {
        return diasParaVencer <= DIAS_REBAJA ? getPrecioBase() * FACTOR_REBAJA : getPrecioBase();
    }

    @Override
    public String toString() {
        return super.toString() + ", Dias para vencer: " + diasParaVencer;
    }
}
