package poo.salon;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SalonTest {

    private Cliente cliente;
    private Corte corte;
    private Tintura sinProducto;
    private Tintura conProducto;

    @BeforeEach
    void setUp() {
        cliente = new Cliente("Lucía");
        corte = new Corte(45, "CORTE1", 10);
        sinProducto = new Tintura(false, "TINT1", 40);
        conProducto = new Tintura(true, "TINT2", 40);
    }

    // 1. Instanciación

    @Test
    @DisplayName("Cliente se crea con lista de citas vacía")
    void clienteInstanciado() {
        assertEquals("Lucía", cliente.getNombre());
        assertTrue(cliente.getCitas().isEmpty());
    }

    @Test
    @DisplayName("Corte y Tintura se crean con sus valores y listas vacías")
    void serviciosInstanciados() {
        assertEquals(45, corte.getDuracionMinutos());
        assertEquals(10, corte.getPrecioBase(), 0.001);
        assertTrue(corte.getCitas().isEmpty());
        assertTrue(conProducto.isIncluyeProducto());
        assertTrue(sinProducto.getCitas().isEmpty());
    }

    // 2. Herencia y polimorfismo

    @Test
    @DisplayName("Los servicios heredan de ServicioBelleza y toString incluye datos propios")
    void herenciaYToString() {
        assertInstanceOf(ServicioBelleza.class, corte);
        assertInstanceOf(ServicioBelleza.class, conProducto);
        assertEquals("Nombre: CORTE1, Precio base: 10.0, Duracion: 45 min", corte.toString());
        assertEquals("Nombre: TINT2, Precio base: 40.0, Incluye producto: true", conProducto.toString());
    }

    // 3. Operaciones principales

    @Test
    @DisplayName("registrarCita guarda la cita con el precio recibido")
    void registrarCitaValida() {
        corte.registrarCita(cliente, 12);
        assertEquals(12, cliente.getCitas().get(0).getPrecio(), 0.001);
    }

    @Test
    @DisplayName("Tintura sin producto cobra solo el servicio")
    void tinturaSinProducto() {
        sinProducto.registrarTintura(cliente, 35, 20);
        assertEquals(35, cliente.getCitas().get(0).getPrecio(), 0.001);
    }

    @Test
    @DisplayName("Tintura con producto pondera 65% servicio y 35% producto")
    void tinturaConProducto() {
        conProducto.registrarTintura(cliente, 100, 200);
        assertEquals(135, cliente.getCitas().get(0).getPrecio(), 0.001);
    }

    // 4. Validaciones

    @Test
    @DisplayName("registrarCita con cliente null o precio negativo lanza excepción sin modificar estado")
    void registrarCitaInvalida() {
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> corte.registrarCita(null, 15));
        assertEquals("El cliente no existe", e1.getMessage());
        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> corte.registrarCita(cliente, -5));
        assertEquals("El precio debe ser mayor o igual a 0", e2.getMessage());
        assertTrue(corte.getCitas().isEmpty());
        assertTrue(cliente.getCitas().isEmpty());
    }

    @Test
    @DisplayName("registrarTintura valida cliente y ambos precios")
    void registrarTinturaInvalida() {
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> conProducto.registrarTintura(null, 30, 20));
        assertEquals("El cliente no existe", e1.getMessage());
        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> conProducto.registrarTintura(cliente, 30, -1));
        assertEquals("Los precios deben ser mayores o igual a 0", e2.getMessage());
        assertTrue(conProducto.getCitas().isEmpty());
        assertTrue(cliente.getCitas().isEmpty());
    }

    // 5. Relaciones bidireccionales

    @Test
    @DisplayName("La misma Cita aparece en el servicio y en el cliente")
    void relacionBidireccional() {
        corte.registrarCita(cliente, 12);
        Cita cita = corte.getCitas().get(0);
        assertTrue(cliente.getCitas().contains(cita));
        assertEquals(cliente, cita.getCliente());
        assertEquals(corte, cita.getServicio());
    }
}
