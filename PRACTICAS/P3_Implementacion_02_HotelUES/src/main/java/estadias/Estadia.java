package estadias;

import hoteles.Habitacion;
import hoteles.TipoHabitacion;
import huespedes.Categoria;
import huespedes.Huesped;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Estadia {

    private final static double RECARGO_SUITE_NOCHE = 20;
    private final static double DESCUENTO_FRECUENTE = 0.05;
    private final static double DESCUENTO_VIP = 0.15;

    private LocalDate entrada;
    private LocalDate salida;
    private double monto;
    private Habitacion habitacion;
    private Huesped huesped;

    public Estadia(Habitacion habitacion, Huesped huesped, LocalDate entrada, LocalDate salida) {
        if (habitacion == null) {
            throw new IllegalArgumentException("La estadía debe tener una habitación");
        }
        if (huesped == null) {
            throw new IllegalArgumentException("La estadía debe tener un huésped");
        }
        if (entrada == null || salida == null || !salida.isAfter(entrada)) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de entrada");
        }
        this.habitacion = habitacion;
        this.huesped = huesped;
        this.entrada = entrada;
        this.salida = salida;
        this.monto = calcularMonto();
    }

    public LocalDate getEntrada() {
        return entrada;
    }

    public LocalDate getSalida() {
        return salida;
    }

    public double getMonto() {
        return monto;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public Huesped getHuesped() {
        return huesped;
    }

    /**
     * Monto = noches * tarifaNoche. Si la habitación es SUITE, + $20 por noche.
     * Luego, FRECUENTE descuenta 5 % y VIP 15 % sobre el monto acumulado.
     */
    public double calcularMonto() {
        long noches = ChronoUnit.DAYS.between(entrada, salida);
        double montoCalculado = noches * habitacion.getTarifaNoche();
        if (habitacion.getTipo() == TipoHabitacion.SUITE) {
            montoCalculado += noches * RECARGO_SUITE_NOCHE;
        }
        if (huesped.getCategoria() == Categoria.VIP) {
            montoCalculado -= montoCalculado * DESCUENTO_VIP;
        } else if (huesped.getCategoria() == Categoria.FRECUENTE) {
            montoCalculado -= montoCalculado * DESCUENTO_FRECUENTE;
        }
        return montoCalculado;
    }
}
