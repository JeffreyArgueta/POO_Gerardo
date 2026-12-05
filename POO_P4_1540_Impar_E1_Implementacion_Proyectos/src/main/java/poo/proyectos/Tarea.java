package poo.proyectos;

public abstract class Tarea {

    private String descripcion;
    private double costoBase;

    public Tarea(String descripcion, double costoBase) {
        this.descripcion = descripcion;
        this.costoBase = costoBase;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }

    public abstract double calcularCostoFinal();

    @Override
    public String toString() {
        return "Descripcion: " + descripcion + ", Costo base: " + costoBase;
    }
}
