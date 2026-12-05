package poo.viajes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ViajesTest {

    private BoletoBus bus;
    private BoletoAvion avion;
    private Itinerario itinerario;

    @BeforeEach
    void setUp() {
        bus = new BoletoBus("Santa Ana", 100);
        avion = new BoletoAvion("Miami", 300);
        itinerario = new Itinerario("Sofía Reyes");
    }

    // 1. Instanciación

    @Test
    @DisplayName("Los boletos se crean con sus valores y sin seguro")
    void boletosInstanciados() {
        assertEquals("Santa Ana", bus.getDestino());
        assertEquals(100, bus.getPrecioBase(), 0.001);
        assertEquals(0, avion.getCostoSeguro(), 0.001);
    }

    @Test
    @DisplayName("Itinerario se crea con lista de boletos vacía")
    void itinerarioInstanciado() {
        assertEquals("Sofía Reyes", itinerario.getPasajero());
        assertTrue(itinerario.getBoletos().isEmpty());
    }

    // 2. Herencia y polimorfismo

    @Test
    @DisplayName("Los boletos heredan de Boleto, BoletoAvion es Asegurable y toString incluye datos propios")
    void herenciaYToString() {
        assertInstanceOf(Boleto.class, bus);
        assertInstanceOf(Boleto.class, avion);
        assertInstanceOf(Asegurable.class, avion);
        assertEquals("Destino: Santa Ana, Precio base: 100.0", bus.toString());
        assertEquals("Destino: Miami, Precio base: 300.0, Costo seguro: 0.0", avion.toString());
    }

    // 3. Operaciones principales

    @Test
    @DisplayName("Bus suma 5% de tasa de terminal")
    void precioBus() {
        assertEquals(105, bus.calcularPrecioFinal(), 0.001);
    }

    @Test
    @DisplayName("Avión suma tasa de aeropuerto y seguro")
    void precioAvion() {
        assertEquals(315, avion.calcularPrecioFinal(), 0.001);
        avion.contratarSeguro(25);
        assertEquals(340, avion.calcularPrecioFinal(), 0.001);
    }

    @Test
    @DisplayName("calcularTotal suma el precio final de los boletos")
    void total() {
        avion.contratarSeguro(25);
        itinerario.agregarBoleto(bus);
        itinerario.agregarBoleto(avion);
        assertEquals(445, itinerario.calcularTotal(), 0.001);
        assertEquals("Pasajero: Sofía Reyes, Cantidad de boletos: 2", itinerario.toString());
    }

    // 4. Validaciones

    @Test
    @DisplayName("agregarBoleto con null lanza excepción y no modifica la lista")
    void agregarBoletoNull() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> itinerario.agregarBoleto(null));
        assertEquals("El boleto no existe", e.getMessage());
        assertTrue(itinerario.getBoletos().isEmpty());
    }

    @Test
    @DisplayName("contratarSeguro rechaza costos no positivos y un segundo seguro")
    void contratarSeguroInvalido() {
        assertThrows(IllegalArgumentException.class, () -> avion.contratarSeguro(-5));
        assertThrows(IllegalArgumentException.class, () -> avion.contratarSeguro(0));
        assertEquals(0, avion.getCostoSeguro(), 0.001);
        avion.contratarSeguro(25);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> avion.contratarSeguro(10));
        assertEquals("No se puede contratar el seguro", e.getMessage());
        assertEquals(25, avion.getCostoSeguro(), 0.001);
    }

    // 5. Relaciones

    @Test
    @DisplayName("El boleto agregado aparece en la lista del itinerario")
    void relacionItinerarioBoleto() {
        itinerario.agregarBoleto(bus);
        assertTrue(itinerario.getBoletos().contains(bus));
    }
}
