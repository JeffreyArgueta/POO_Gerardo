package poo.restaurante;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RestauranteTest {

    private PlatoFrio frio;
    private PlatoCaliente caliente;
    private Pedido pedido;

    @BeforeEach
    void setUp() {
        frio = new PlatoFrio("Ceviche", 100);
        caliente = new PlatoCaliente("Milanesa", 250);
        pedido = new Pedido("María López");
    }

    // 1. Instanciación

    @Test
    @DisplayName("Los platos se crean con sus valores y sin extras")
    void platosInstanciados() {
        assertEquals("Ceviche", frio.getNombre());
        assertEquals(100, frio.getPrecioBase(), 0.001);
        assertEquals(0, caliente.getCostoExtras(), 0.001);
    }

    @Test
    @DisplayName("Pedido se crea con lista de platos vacía")
    void pedidoInstanciado() {
        assertEquals("María López", pedido.getCliente());
        assertTrue(pedido.getPlatos().isEmpty());
    }

    // 2. Herencia y polimorfismo

    @Test
    @DisplayName("Los platos heredan de Plato, PlatoCaliente es Personalizable y toString incluye datos propios")
    void herenciaYToString() {
        assertInstanceOf(Plato.class, frio);
        assertInstanceOf(Plato.class, caliente);
        assertInstanceOf(Personalizable.class, caliente);
        assertEquals("Nombre: Ceviche, Precio base: 100.0", frio.toString());
        assertEquals("Nombre: Milanesa, Precio base: 250.0, Costo extras: 0.0", caliente.toString());
    }

    // 3. Operaciones principales

    @Test
    @DisplayName("Plato frío suma 8% de refrigeración")
    void precioFrio() {
        assertEquals(108, frio.calcularPrecioFinal(), 0.001);
    }

    @Test
    @DisplayName("Plato caliente suma el extra al precio base")
    void precioCaliente() {
        assertEquals(250, caliente.calcularPrecioFinal(), 0.001);
        caliente.agregarExtra(30);
        assertEquals(280, caliente.calcularPrecioFinal(), 0.001);
    }

    @Test
    @DisplayName("calcularTotal suma el precio final de los platos")
    void total() {
        caliente.agregarExtra(30);
        pedido.agregarPlato(frio);
        pedido.agregarPlato(caliente);
        assertEquals(388, pedido.calcularTotal(), 0.001);
        assertEquals("Cliente: María López, Cantidad de platos: 2", pedido.toString());
    }

    // 4. Validaciones

    @Test
    @DisplayName("agregarPlato con null lanza excepción y no modifica la lista")
    void agregarPlatoNull() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> pedido.agregarPlato(null));
        assertEquals("El plato no existe", e.getMessage());
        assertTrue(pedido.getPlatos().isEmpty());
    }

    @Test
    @DisplayName("agregarExtra rechaza costos no positivos y un segundo extra")
    void agregarExtraInvalido() {
        assertThrows(IllegalArgumentException.class, () -> caliente.agregarExtra(-5));
        assertThrows(IllegalArgumentException.class, () -> caliente.agregarExtra(0));
        assertEquals(0, caliente.getCostoExtras(), 0.001);
        caliente.agregarExtra(30);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> caliente.agregarExtra(10));
        assertEquals("No se puede agregar el extra", e.getMessage());
        assertEquals(30, caliente.getCostoExtras(), 0.001);
    }

    // 5. Relaciones

    @Test
    @DisplayName("El plato agregado aparece en la lista del pedido")
    void relacionPedidoPlato() {
        pedido.agregarPlato(frio);
        assertTrue(pedido.getPlatos().contains(frio));
    }
}
