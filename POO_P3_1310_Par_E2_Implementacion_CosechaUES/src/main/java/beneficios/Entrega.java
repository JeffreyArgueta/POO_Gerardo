package beneficios;

import fincas.Lote;
import fincas.Variedad;
import java.time.LocalDate;

public class Entrega {

    private final static int ALTITUD_ESTRICTA_ALTURA = 1200;
    private final static double RECARGO_ALTURA = 0.25;
    private final static double BONO_PACAMARA_POR_QUINTAL = 10;

    private LocalDate fecha;
    private double quintales;
    private double monto;
    private Beneficio beneficio;
    private Lote lote;

    public Entrega(Beneficio beneficio, Lote lote, LocalDate fecha, double quintales) {
        if (beneficio == null) {
            throw new IllegalArgumentException("La entrega debe tener un beneficio");
        }
        if (lote == null) {
            throw new IllegalArgumentException("La entrega debe tener un lote");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de la entrega es obligatoria");
        }
        if (quintales <= 0) {
            throw new IllegalArgumentException("Los quintales deben ser mayores que 0");
        }
        this.beneficio = beneficio;
        this.lote = lote;
        this.fecha = fecha;
        this.quintales = quintales;
        this.monto = calcularMonto();
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public double getQuintales() {
        return quintales;
    }

    public double getMonto() {
        return monto;
    }

    public Beneficio getBeneficio() {
        return beneficio;
    }

    public Lote getLote() {
        return lote;
    }

    /**
     * Monto base = quintales * precioQuintal. Si la altitud es >= 1200 m, +25 %.
     * Si la variedad es PACAMARA, + $10 por quintal.
     */
    public double calcularMonto() {
        double montoCalculado = quintales * beneficio.getPrecioQuintal();
        if (lote.getAltitud() >= ALTITUD_ESTRICTA_ALTURA) {
            montoCalculado += montoCalculado * RECARGO_ALTURA;
        }
        if (lote.getVariedad() == Variedad.PACAMARA) {
            montoCalculado += quintales * BONO_PACAMARA_POR_QUINTAL;
        }
        return montoCalculado;
    }
}
