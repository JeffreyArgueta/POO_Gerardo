package poo.proyectos;

public class TareaDesarrollo extends Tarea {

    private final static double FACTOR_OVERHEAD = 1.15;

    public TareaDesarrollo(String descripcion, double costoBase) {
        super(descripcion, costoBase);
    }

    /**
     * Costo final = costoBase * 1.15 (15% de overhead técnico).
     */
    @Override
    public double calcularCostoFinal() {
        return getCostoBase() * FACTOR_OVERHEAD;
    }
}
