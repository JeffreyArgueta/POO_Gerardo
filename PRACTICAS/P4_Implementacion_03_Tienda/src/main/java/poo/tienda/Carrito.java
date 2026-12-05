package poo.tienda;

import java.util.ArrayList;
import java.util.List;

public class Carrito {

    private String cliente;
    private List<Producto> productos = new ArrayList<>();

    public Carrito(String cliente) {
        this.cliente = cliente;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void agregarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no existe");
        }
        productos.add(producto);
    }

    /**
     * Suma el precio final de cada producto, en el orden en que fueron agregados.
     */
    public double calcularTotal() {
        double total = 0;
        for (Producto producto : productos) {
            total += producto.calcularPrecioFinal();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Cliente: " + cliente + ", Cantidad de productos: " + productos.size();
    }
}
