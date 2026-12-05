package poo.salon;

public class Corte extends ServicioBelleza {

    private int duracionMinutos;

    public Corte(int duracionMinutos, String nombre, double precioBase) {
        super(nombre, precioBase);
        this.duracionMinutos = duracionMinutos;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    @Override
    public String toString() {
        return super.toString() + ", Duracion: " + duracionMinutos + " min";
    }
}
