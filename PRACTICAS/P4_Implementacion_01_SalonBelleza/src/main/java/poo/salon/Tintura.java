package poo.salon;

public class Tintura extends ServicioBelleza {

    private final static double PORCENTAJE_PRODUCTO = 0.35;

    private boolean incluyeProducto;

    public Tintura(boolean incluyeProducto, String nombre, double precioBase) {
        super(nombre, precioBase);
        this.incluyeProducto = incluyeProducto;
    }

    public boolean isIncluyeProducto() {
        return incluyeProducto;
    }

    public void setIncluyeProducto(boolean incluyeProducto) {
        this.incluyeProducto = incluyeProducto;
    }

    /**
     * Con producto: precioServicio * (1 - PORCENTAJE_PRODUCTO) + precioProducto * PORCENTAJE_PRODUCTO.
     * Sin producto: precioServicio.
     */
    public void registrarTintura(Cliente cliente, double precioServicio, double precioProducto) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no existe");
        }
        if (precioServicio < 0 || precioProducto < 0) {
            throw new IllegalArgumentException("Los precios deben ser mayores o igual a 0");
        }
        double precioTotal = incluyeProducto
                ? precioServicio * (1 - PORCENTAJE_PRODUCTO) + precioProducto * PORCENTAJE_PRODUCTO
                : precioServicio;
        registrarCita(cliente, precioTotal);
    }

    @Override
    public String toString() {
        return super.toString() + ", Incluye producto: " + incluyeProducto;
    }
}
