package poo.viajes;

public abstract class Boleto {

    private String destino;
    private double precioBase;

    public Boleto(String destino, double precioBase) {
        this.destino = destino;
        this.precioBase = precioBase;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public abstract double calcularPrecioFinal();

    @Override
    public String toString() {
        return "Destino: " + destino + ", Precio base: " + precioBase;
    }
}
