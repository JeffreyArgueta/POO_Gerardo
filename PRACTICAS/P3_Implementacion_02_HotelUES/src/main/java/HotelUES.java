import estadias.Estadia;
import hoteles.Habitacion;
import hoteles.Hotel;
import hoteles.TipoHabitacion;
import huespedes.Categoria;
import huespedes.Huesped;
import java.time.LocalDate;

public class HotelUES {

    public static void main(String[] args) {
        Hotel hotel = new Hotel("Hotel Cuscatlán", "San Salvador");
        Huesped ana = new Huesped("01234567-8", "Ana Pérez", Categoria.VIP);
        Huesped luis = new Huesped("07654321-0", "Luis Gómez", Categoria.FRECUENTE);
        Huesped rosa = new Huesped("01111111-1", "Rosa Díaz", Categoria.REGULAR);

        System.out.println("=== Habitaciones ===");
        hotel.agregarHabitacion("H-101", TipoHabitacion.SUITE, 100);
        hotel.agregarHabitacion("H-102", TipoHabitacion.DOBLE, 60);
        hotel.agregarHabitacion("H-103", TipoHabitacion.SENCILLA, 40);
        System.out.println("Habitaciones del hotel: " + hotel.getHabitaciones().size());
        try {
            hotel.agregarHabitacion("H-1004", TipoHabitacion.DOBLE, 60);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        try {
            hotel.agregarHabitacion("X-104", TipoHabitacion.DOBLE, 60);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        for (int i = 4; i <= 8; i++) {
            hotel.agregarHabitacion("H-10" + i, TipoHabitacion.SENCILLA, 40);
        }
        try {
            hotel.agregarHabitacion("H-109", TipoHabitacion.SENCILLA, 40);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== Reservas ===");
        Habitacion suite = hotel.getHabitaciones().get(0);
        Habitacion doble = hotel.getHabitaciones().get(1);
        suite.reservar(ana, LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 4));
        doble.reservar(luis, LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 3));
        doble.reservar(rosa, LocalDate.of(2026, 12, 3), LocalDate.of(2026, 12, 5));
        System.out.println("Estadía de Ana en la suite: $" + ana.getEstadias().get(0).getMonto());
        System.out.println("Estadía de Luis: $" + luis.getEstadias().get(0).getMonto());
        System.out.println("Estadía de Rosa: $" + rosa.getEstadias().get(0).getMonto());

        try {
            suite.reservar(luis, LocalDate.of(2026, 12, 3), LocalDate.of(2026, 12, 6));
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada (traslape): " + e.getMessage());
        }
        try {
            suite.reservar(luis, LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 10));
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada (fechas): " + e.getMessage());
        }
        try {
            suite.reservar(null, LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 12));
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada (huésped): " + e.getMessage());
        }
        try {
            new Estadia(null, ana, LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 12));
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada (habitación): " + e.getMessage());
        }

        System.out.println("\n=== Ocupación del hotel ===");
        hotel.imprimirOcupacion();
    }
}
