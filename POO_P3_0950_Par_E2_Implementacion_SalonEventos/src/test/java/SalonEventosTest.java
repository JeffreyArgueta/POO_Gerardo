import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import clientes.Cliente;
import eventos.Evento;
import eventos.Salon;
import eventos.TipoEvento;
import java.time.LocalTime;
import java.util.Date;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import reservas.Reserva;

class SalonEventosTest {

    private Salon salon;
    private Evento evento;
    private Cliente cliente;

    @BeforeEach
    void setUp() {
        salon = new Salon("S-1", "Jade", 100, true);
        evento = new Evento(1, "Boda", TipoEvento.SOCIAL, salon);
        cliente = new Cliente("0123", "Marta", "7777");
    }

    @Test
    @DisplayName("Evento se enlaza con su salón y empieza sin inscripciones")
    void instanciacion() {
        assertTrue(salon.getEventos().contains(evento));
        assertEquals(0, evento.getInscripciones());
        assertTrue(evento.getReservas().isEmpty());
    }

    @Test
    @DisplayName("validarCupo compara inscripciones + solicitado con el cupo")
    void validarCupo() {
        assertTrue(evento.validarCupo(100));
        assertFalse(evento.validarCupo(101));
    }

    @Test
    @DisplayName("Reserva válida calcula el pago, ocupa el salón y se registra en ambos lados")
    void reservaValida() {
        Reserva r = new Reserva(new Date(), LocalTime.NOON, TipoEvento.ACADEMICO, 10, evento, cliente);
        assertEquals(300, r.getMontoTotal(), 0.001);
        assertFalse(salon.isDisponible());
        assertEquals(10, evento.getInscripciones());
        assertTrue(cliente.getReservas().contains(r));
        assertTrue(evento.getReservas().contains(r));
    }

    @Test
    @DisplayName("Tarifas: corporativo 10, social 20, académico 30 por persona")
    void tarifas() {
        assertEquals(50, new Reserva(new Date(), LocalTime.NOON, TipoEvento.CORPORATIVO, 5, evento, cliente).calcularPago(), 0.001);
    }

    @Test
    @DisplayName("Salón no disponible o capacidad excedida: lanza excepción y no crea nada")
    void invalidas() {
        assertThrows(IllegalStateException.class, () -> new Reserva(new Date(), LocalTime.NOON, TipoEvento.SOCIAL, 101, evento, cliente));
        assertTrue(salon.isDisponible());
        salon.setDisponible(false);
        assertThrows(IllegalStateException.class, () -> new Reserva(new Date(), LocalTime.NOON, TipoEvento.SOCIAL, 5, evento, cliente));
        assertTrue(cliente.getReservas().isEmpty());
    }

    @Test
    @DisplayName("Multiplicidades: evento y cliente son obligatorios")
    void multiplicidades() {
        assertThrows(IllegalArgumentException.class, () -> new Reserva(new Date(), LocalTime.NOON, TipoEvento.SOCIAL, 5, null, cliente));
        assertThrows(IllegalArgumentException.class, () -> new Reserva(new Date(), LocalTime.NOON, TipoEvento.SOCIAL, 5, evento, null));
        assertThrows(IllegalArgumentException.class, () -> new Evento(2, "X", TipoEvento.SOCIAL, null));
    }
}
