package poo.gimnasio;

public class RutinaFuerza extends Rutina {

    private final static double FACTOR_CARGA = 0.25;

    private boolean usaPesas;

    public RutinaFuerza(boolean usaPesas, String nombre, double caloriasEstimadas) {
        super(nombre, caloriasEstimadas);
        this.usaPesas = usaPesas;
    }

    public boolean isUsaPesas() {
        return usaPesas;
    }

    public void setUsaPesas(boolean usaPesas) {
        this.usaPesas = usaPesas;
    }

    /**
     * Con pesas: caloriasBase * (1 - FACTOR_CARGA) + caloriasCarga * FACTOR_CARGA.
     * Sin pesas: caloriasBase.
     */
    public void registrarSesionFuerza(Atleta atleta, double caloriasBase, double caloriasCarga) {
        if (atleta == null) {
            throw new IllegalArgumentException("El atleta no existe");
        }
        if (caloriasBase < 0 || caloriasCarga < 0) {
            throw new IllegalArgumentException("Las calorías deben ser mayores o igual a 0");
        }
        double caloriasTotales = usaPesas
                ? caloriasBase * (1 - FACTOR_CARGA) + caloriasCarga * FACTOR_CARGA
                : caloriasBase;
        registrarSesion(atleta, caloriasTotales);
    }

    @Override
    public String toString() {
        return super.toString() + ", Usa pesas: " + usaPesas;
    }
}
