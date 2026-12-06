package poo.biblioteca;

public class Libro extends Material implements Renovable {

    private final static double CARGO_DIA = 0.5;
    private final static int MIN_DIAS_EXTRA = 1;
    private final static int MAX_DIAS_EXTRA = 7;

    private int diasExtra;

    public Libro(String titulo, double costoBase) {
        super(titulo, costoBase);
    }

    public int getDiasExtra() {
        return diasExtra;
    }

    /**
     * Costo final = costoBase + diasExtra * CARGO_DIA.
     */
    @Override
    public double calcularCostoFinal() {
        return getCostoBase() + diasExtra * CARGO_DIA;
    }

    /**
     * Solo se renueva si no hay renovación previa (diasExtra > 0) y los días están entre 1 y 7.
     */
    @Override
    public void renovar(int diasExtra) {
        if (this.diasExtra > 0 || diasExtra < MIN_DIAS_EXTRA || diasExtra > MAX_DIAS_EXTRA) {
            throw new IllegalArgumentException("No se puede renovar el libro");
        }
        this.diasExtra = diasExtra;
    }

    @Override
    public String toString() {
        return super.toString() + ", Dias extra: " + diasExtra;
    }
}
