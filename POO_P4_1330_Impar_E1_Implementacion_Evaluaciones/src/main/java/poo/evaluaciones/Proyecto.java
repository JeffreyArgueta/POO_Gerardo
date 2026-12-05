package poo.evaluaciones;

public class Proyecto extends Evaluacion {

    private final static double PORCENTAJE_DEFENSA = 0.4;

    private boolean requiereDefensa;

    public Proyecto(boolean requiereDefensa, String nombre, double ponderacion) {
        super(nombre, ponderacion);
        this.requiereDefensa = requiereDefensa;
    }

    public boolean isRequiereDefensa() {
        return requiereDefensa;
    }

    public void setRequiereDefensa(boolean requiereDefensa) {
        this.requiereDefensa = requiereDefensa;
    }

    /**
     * Con defensa: notaDocumento * (1 - PORCENTAJE_DEFENSA) + notaDefensa * PORCENTAJE_DEFENSA.
     * Sin defensa: notaDocumento (la nota de defensa se ignora).
     */
    public void calificarProyecto(Alumno alumno, double notaDocumento, double notaDefensa) {
        if (alumno == null) {
            throw new IllegalArgumentException("El alumno no existe");
        }
        if (notaDocumento < 0 || notaDefensa < 0) {
            throw new IllegalArgumentException("Las notas deben ser mayores o igual a 0");
        }
        double notaProyecto = requiereDefensa
                ? notaDocumento * (1 - PORCENTAJE_DEFENSA) + notaDefensa * PORCENTAJE_DEFENSA
                : notaDocumento;
        calificar(alumno, notaProyecto);
    }

    @Override
    public String toString() {
        return super.toString() + ", Requiere defensa: " + requiereDefensa;
    }
}
