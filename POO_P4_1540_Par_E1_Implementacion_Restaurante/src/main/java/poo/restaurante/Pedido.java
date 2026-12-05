package poo.restaurante;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private String cliente;
    private List<Plato> platos = new ArrayList<>();

    public Pedido(String cliente) {
        this.cliente = cliente;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public List<Plato> getPlatos() {
        return platos;
    }

    public void agregarPlato(Plato plato) {
        if (plato == null) {
            throw new IllegalArgumentException("El plato no existe");
        }
        platos.add(plato);
    }

    /**
     * Suma el precio final de cada plato del pedido.
     */
    public double calcularTotal() {
        double total = 0;
        for (Plato plato : platos) {
            total += plato.calcularPrecioFinal();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Cliente: " + cliente + ", Cantidad de platos: " + platos.size();
    }
}
