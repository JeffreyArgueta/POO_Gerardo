package poo.gimnasio;

public class RutinaCardio extends Rutina {

    private double distanciaKm;

    public RutinaCardio(double distanciaKm, String nombre, double caloriasEstimadas) {
        super(nombre, caloriasEstimadas);
        this.distanciaKm = distanciaKm;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    @Override
    public String toString() {
        return super.toString() + ", Distancia: " + distanciaKm + " km";
    }
}
