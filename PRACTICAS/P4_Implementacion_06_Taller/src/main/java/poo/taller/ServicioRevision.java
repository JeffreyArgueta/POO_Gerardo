package poo.taller;

public class ServicioRevision extends Servicio {

    private int kilometraje;

    public ServicioRevision(int kilometraje, String nombre, double costoEstimado) {
        super(nombre, costoEstimado);
        this.kilometraje = kilometraje;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }

    @Override
    public String toString() {
        return super.toString() + ", Kilometraje: " + kilometraje;
    }
}
