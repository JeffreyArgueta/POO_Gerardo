package poo.gimnasio;

public class Sesion {

    private double calorias;
    private Atleta atleta;
    private Rutina rutina;

    public Sesion(double calorias, Atleta atleta, Rutina rutina) {
        this.calorias = calorias;
        this.atleta = atleta;
        this.rutina = rutina;
    }

    public double getCalorias() {
        return calorias;
    }

    public Atleta getAtleta() {
        return atleta;
    }

    public Rutina getRutina() {
        return rutina;
    }
}
