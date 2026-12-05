package poo.proyectos;

public class TareaDisenio extends Tarea implements Priorizable {

    private final static double INCREMENTO_POR_PRIORIDAD = 0.05;
    private final static int PRIORIDAD_MINIMA = 1;
    private final static int PRIORIDAD_MAXIMA = 5;

    private int prioridad;

    public TareaDisenio(String descripcion, double costoBase) {
        super(descripcion, costoBase);
    }

    public int getPrioridad() {
        return prioridad;
    }

    /**
     * Costo final = costoBase * (1 + 0.05 * prioridad). Con prioridad 0 es el costo base.
     */
    @Override
    public double calcularCostoFinal() {
        return getCostoBase() * (1 + INCREMENTO_POR_PRIORIDAD * prioridad);
    }

    /**
     * Solo se asigna si no hay prioridad previa (> 0) y el nivel está entre 1 y 5.
     */
    @Override
    public void asignarPrioridad(int nivel) {
        if (prioridad > 0 || nivel < PRIORIDAD_MINIMA || nivel > PRIORIDAD_MAXIMA) {
            throw new IllegalArgumentException("No se puede asignar la prioridad");
        }
        prioridad = nivel;
    }

    @Override
    public String toString() {
        return super.toString() + ", Prioridad: " + prioridad;
    }
}
