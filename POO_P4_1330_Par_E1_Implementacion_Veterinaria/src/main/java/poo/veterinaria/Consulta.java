package poo.veterinaria;

public class Consulta extends ServicioVeterinario {

    private int duracionMinutos;

    public Consulta(int duracionMinutos, String nombre, double costoBase) {
        super(nombre, costoBase);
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
