package eventos;

import java.util.ArrayList;
import java.util.List;
import reservas.Reserva;

public class Evento {

    private int codigo;
    private String nombre;
    private TipoEvento tipoEvento;
    private int inscripciones;
    private Salon salon;
    private List<Reserva> reservas = new ArrayList<>();

    public Evento(int codigo, String nombre, TipoEvento tipoEvento, Salon salon) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del evento es obligatorio");
        }
        if (tipoEvento == null) {
            throw new IllegalArgumentException("El tipo de evento es obligatorio");
        }
        if (salon == null) {
            throw new IllegalArgumentException("El evento debe tener un salón");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipoEvento = tipoEvento;
        this.salon = salon;
        salon.getEventos().add(this);
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public int getInscripciones() {
        return inscripciones;
    }

    public Salon getSalon() {
        return salon;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    /**
     * Devuelve false si inscripciones ya realizadas + cupo solicitado supera el cupo del salón.
     */
    public boolean validarCupo(int cupoSolicitado) {
        return inscripciones + cupoSolicitado <= salon.getCupo();
    }

    public void registrarReserva(Reserva reserva, int personas) {
        reservas.add(reserva);
        inscripciones += personas;
    }
}
