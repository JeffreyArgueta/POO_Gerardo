package hoteles;

import estadias.Estadia;
import huespedes.Huesped;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Habitacion {

    private String codigo;
    private TipoHabitacion tipo;
    private double tarifaNoche;
    private Hotel hotel;
    private List<Estadia> estadias = new ArrayList<>();

    public Habitacion(String codigo, TipoHabitacion tipo, double tarifaNoche, Hotel hotel) {
        if (codigo == null || codigo.isBlank() || tipo == null) {
            throw new IllegalArgumentException("El código y el tipo de la habitación son obligatorios");
        }
        if (tarifaNoche <= 0) {
            throw new IllegalArgumentException("La tarifa por noche debe ser mayor que 0");
        }
        if (hotel == null) {
            throw new IllegalArgumentException("La habitación debe pertenecer a un hotel");
        }
        this.codigo = codigo;
        this.tipo = tipo;
        this.tarifaNoche = tarifaNoche;
        this.hotel = hotel;
    }

    public String getCodigo() {
        return codigo;
    }

    public TipoHabitacion getTipo() {
        return tipo;
    }

    public double getTarifaNoche() {
        return tarifaNoche;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public List<Estadia> getEstadias() {
        return estadias;
    }

    /**
     * Hay traslape si entrada < salidaExistente y salida > entradaExistente.
     */
    public boolean seTraslapa(LocalDate entrada, LocalDate salida) {
        for (Estadia estadia : estadias) {
            if (entrada.isBefore(estadia.getSalida()) && salida.isAfter(estadia.getEntrada())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Valida salida posterior a entrada y ausencia de traslape; luego crea la estadía y la registra en la habitación y en el huésped.
     */
    public boolean reservar(Huesped huesped, LocalDate entrada, LocalDate salida) {
        if (huesped == null) {
            throw new IllegalArgumentException("La estadía debe tener un huésped");
        }
        if (entrada == null || salida == null) {
            throw new IllegalArgumentException("Las fechas de entrada y salida son obligatorias");
        }
        if (!salida.isAfter(entrada)) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de entrada");
        }
        if (seTraslapa(entrada, salida)) {
            throw new IllegalStateException("La habitación " + codigo + " ya está reservada en esas fechas");
        }
        Estadia estadia = new Estadia(this, huesped, entrada, salida);
        estadias.add(estadia);
        huesped.getEstadias().add(estadia);
        return true;
    }
}
