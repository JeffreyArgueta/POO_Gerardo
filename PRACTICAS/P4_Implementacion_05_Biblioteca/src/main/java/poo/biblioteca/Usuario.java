package poo.biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private String nombre;
    private List<Material> materiales = new ArrayList<>();

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Material> getMateriales() {
        return materiales;
    }

    public void agregarMaterial(Material material) {
        if (material == null) {
            throw new IllegalArgumentException("El material no existe");
        }
        materiales.add(material);
    }

    /**
     * Suma el costo final de cada material del usuario, en el orden en que fueron agregados.
     */
    public double calcularTotal() {
        double total = 0;
        for (Material material : materiales) {
            total += material.calcularCostoFinal();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Cantidad de materiales: " + materiales.size();
    }
}
