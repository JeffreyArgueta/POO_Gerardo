import clientes.Cliente;
import eventos.Evento;
import eventos.Salon;
import eventos.TipoEvento;
import java.time.LocalTime;
import java.util.Date;
import reservas.Reserva;

public class SalonEventos {

    public static void main(String[] args) {
        Salon salonA = new Salon("S-1", "Salón Jade", 100, true);
        Salon salonB = new Salon("S-2", "Salón Ópalo", 50, true);
        Salon salonC = new Salon("S-3", "Salón Rubí", 80, false);
        Evento boda = new Evento(1, "Boda Pérez", TipoEvento.SOCIAL, salonA);
        Evento congreso = new Evento(2, "Congreso TI", TipoEvento.ACADEMICO, salonB);
        Evento reunion = new Evento(3, "Reunión anual", TipoEvento.CORPORATIVO, salonC);
        Cliente cliente = new Cliente("01234567-8", "Marta López", "7777-8888");

        System.out.println("=== Reserva válida ===");
        try {
            new Reserva(new Date(), LocalTime.of(18, 0), TipoEvento.SOCIAL, 80, boda, cliente);
            System.out.println("Salón disponible después de reservar: " + salonA.isDisponible());
        } catch (RuntimeException e) {
            System.out.println("ERROR inesperado: " + e.getMessage());
        }

        System.out.println("\n=== Salón no disponible (ya reservado) ===");
        try {
            new Reserva(new Date(), LocalTime.of(10, 0), TipoEvento.SOCIAL, 10, boda, cliente);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== Supera el cupo del salón ===");
        try {
            new Reserva(new Date(), LocalTime.of(9, 0), TipoEvento.ACADEMICO, 60, congreso, cliente);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
            System.out.println("El objeto no se creó. Reservas del evento: " + congreso.getReservas().size());
        }

        System.out.println("\n=== Salón marcado como no disponible ===");
        try {
            new Reserva(new Date(), LocalTime.of(9, 0), TipoEvento.CORPORATIVO, 20, reunion, cliente);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== Multiplicidad: reserva sin cliente ===");
        try {
            new Reserva(new Date(), LocalTime.of(9, 0), TipoEvento.SOCIAL, 5, congreso, null);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }

        System.out.println("\nReservas del cliente: " + cliente.getReservas().size());
    }
}
