package reservas;

import clientes.Cliente;
import eventos.Evento;
import eventos.TipoEvento;
import java.time.LocalTime;
import java.util.Date;

public class Reserva {

    private final static double TARIFA_CORPORATIVO = 10;
    private final static double TARIFA_SOCIAL = 20;
    private final static double TARIFA_ACADEMICO = 30;

    private Date fechaEvento;
    private LocalTime horaInicio;
    private double montoTotal;
    private TipoEvento tipoEvento;
    private int cantidadPersonas;
    private Evento evento;
    private Cliente cliente;

    public Reserva(Date fechaEvento, LocalTime horaInicio, TipoEvento tipoEvento, int cantidadPersonas, Evento evento, Cliente cliente) {
        if (fechaEvento == null || horaInicio == null || tipoEvento == null) {
            throw new IllegalArgumentException("La fecha, la hora y el tipo de evento de la reserva son obligatorios");
        }
        if (evento == null) {
            throw new IllegalArgumentException("La reserva debe tener un evento");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("La reserva debe tener un cliente");
        }
        if (cantidadPersonas <= 0) {
            throw new IllegalArgumentException("La cantidad de personas debe ser mayor que 0");
        }
        if (!evento.getSalon().isDisponible()) {
            throw new IllegalStateException("El salón " + evento.getSalon().getNombre() + " no está disponible");
        }
        if (!evento.validarCupo(cantidadPersonas)) {
            throw new IllegalStateException("La cantidad de personas supera el cupo del salón " + evento.getSalon().getNombre());
        }
        this.fechaEvento = fechaEvento;
        this.horaInicio = horaInicio;
        this.tipoEvento = tipoEvento;
        this.cantidadPersonas = cantidadPersonas;
        this.evento = evento;
        this.cliente = cliente;
        this.montoTotal = calcularPago();
        evento.getSalon().setDisponible(false);
        evento.registrarReserva(this, cantidadPersonas);
        cliente.getReservas().add(this);
        System.out.println("Reserva creada para " + cliente.getNombre() + " en " + evento.getSalon().getNombre()
                + " (" + tipoEvento + ", " + cantidadPersonas + " personas). Monto a pagar: $" + montoTotal);
    }

    public Date getFechaEvento() {
        return fechaEvento;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public Evento getEvento() {
        return evento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Pago = tarifa según el tipo de evento (CORPORATIVO $10, SOCIAL $20, ACADEMICO $30) * cantidad de personas.
     */
    public double calcularPago() {
        double tarifa = switch (tipoEvento) {
            case CORPORATIVO -> TARIFA_CORPORATIVO;
            case SOCIAL -> TARIFA_SOCIAL;
            case ACADEMICO -> TARIFA_ACADEMICO;
        };
        return tarifa * cantidadPersonas;
    }

    public double calcularCosto() {
        return calcularPago();
    }
}
