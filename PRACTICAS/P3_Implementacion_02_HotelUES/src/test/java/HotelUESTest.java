import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import estadias.Estadia;
import hoteles.Habitacion;
import hoteles.Hotel;
import hoteles.TipoHabitacion;
import huespedes.Categoria;
import huespedes.Huesped;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class HotelUESTest {

    private Hotel hotel;
    private Habitacion suite;
    private Habitacion sencilla;

    @BeforeEach
    void setUp() {
        hotel = new Hotel("Cuscatlán", "SS");
        hotel.agregarHabitacion("H-101", TipoHabitacion.SUITE, 100);
        hotel.agregarHabitacion("H-102", TipoHabitacion.SENCILLA, 40);
        suite = hotel.getHabitaciones().get(0);
        sencilla = hotel.getHabitaciones().get(1);
    }

    private static LocalDate d(int dia) {
        return LocalDate.of(2026, 12, dia);
    }

    @Test
    @DisplayName("Habitación se enlaza al hotel y empieza sin estadías")
    void instanciacion() {
        assertEquals(2, hotel.getHabitaciones().size());
        assertTrue(suite.getEstadias().isEmpty());
        assertEquals(hotel, suite.getHotel());
    }

    @Test
    @DisplayName("agregarHabitacion valida código y máximo de 8 habitaciones")
    void agregarHabitacion() {
        assertThrows(IllegalArgumentException.class, () -> hotel.agregarHabitacion("H-1003", TipoHabitacion.DOBLE, 50));
        assertThrows(IllegalArgumentException.class, () -> hotel.agregarHabitacion("X-103", TipoHabitacion.DOBLE, 50));
        for (int i = 3; i <= 8; i++) {
            hotel.agregarHabitacion("H-10" + i, TipoHabitacion.DOBLE, 50);
        }
        assertThrows(IllegalStateException.class, () -> hotel.agregarHabitacion("H-109", TipoHabitacion.DOBLE, 50));
        assertEquals(8, hotel.getHabitaciones().size());
    }

    @Test
    @DisplayName("Monto del ejemplo del enunciado: 3 noches SUITE $100 VIP = $306")
    void montoEjemplo() {
        Huesped vip = new Huesped("1", "Ana", Categoria.VIP);
        suite.reservar(vip, d(1), d(4));
        assertEquals(306, vip.getEstadias().get(0).getMonto(), 0.001);
    }

    @Test
    @DisplayName("Descuentos: REGULAR 0 %, FRECUENTE 5 %")
    void descuentos() {
        Huesped regular = new Huesped("1", "R", Categoria.REGULAR);
        Huesped frecuente = new Huesped("2", "F", Categoria.FRECUENTE);
        assertEquals(80, new Estadia(sencilla, regular, d(1), d(3)).calcularMonto(), 0.001);
        assertEquals(76, new Estadia(sencilla, frecuente, d(1), d(3)).calcularMonto(), 0.001);
    }

    @Test
    @DisplayName("reservar registra la estadía en habitación y huésped")
    void reservar() {
        Huesped h = new Huesped("1", "Ana", Categoria.REGULAR);
        assertTrue(sencilla.reservar(h, d(1), d(3)));
        assertEquals(1, sencilla.getEstadias().size());
        assertTrue(h.getEstadias().contains(sencilla.getEstadias().get(0)));
        assertTrue(sencilla.reservar(h, d(3), d(5)));
    }

    @Test
    @DisplayName("Traslape, fechas inválidas o huésped nulo: no se crea la estadía")
    void invalidas() {
        Huesped h = new Huesped("1", "Ana", Categoria.REGULAR);
        sencilla.reservar(h, d(5), d(10));
        assertThrows(IllegalStateException.class, () -> sencilla.reservar(h, d(8), d(12)));
        assertThrows(IllegalStateException.class, () -> sencilla.reservar(h, d(1), d(6)));
        assertThrows(IllegalArgumentException.class, () -> sencilla.reservar(h, d(20), d(20)));
        assertThrows(IllegalArgumentException.class, () -> sencilla.reservar(null, d(20), d(22)));
        assertEquals(1, sencilla.getEstadias().size());
        assertEquals(1, h.getEstadias().size());
    }
}
