package poo.biblioteca;

public abstract class Material {

    private String titulo;
    private double costoBase;

    public Material(String titulo, double costoBase) {
        this.titulo = titulo;
        this.costoBase = costoBase;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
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
        return "Titulo: " + titulo + ", Costo base: " + costoBase;
    }
}
