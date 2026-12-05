import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import logistica.Sucursal;
import logistica.Vehiculo;
import operaciones.Encomienda;
import operaciones.Encomienda.EstadoEncomienda;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personas.Cliente;

class EncomiendasTest {

    private Cliente remitente;
    private Cliente destinatario;
    private Sucursal origen;
    private Sucursal destino;

    @BeforeEach
    void setUp() {
        remitente = new Cliente("1", "Ana", "7", "Dir");
        destinatario = new Cliente("2", "Luis", "7", "Dir");
        origen = new Sucursal("S-1", "Central", "Dir", "2", "SS");
        destino = new Sucursal("S-2", "Occ", "Dir", "2", "SA");
    }

    private Encomienda nueva() {
        return new Encomienda("Caja", 10, remitente, destinatario, origen, destino, "PQ-1", 10);
    }

    @Test
    @DisplayName("Encomienda nace REGISTRADA, con guía y un paquete")
    void creacion() {
        Encomienda e = nueva();
        assertEquals(EstadoEncomienda.REGISTRADA, e.getEstado());
        assertTrue(e.getNumeroGuia().startsWith("GUIA-"));
        assertEquals(1, e.getPaquetes().size());
        assertNotEquals(e.getNumeroGuia(), nueva().getNumeroGuia());
    }

    @Test
    @DisplayName("Se registra en remitente, destinatario y ambas sucursales")
    void relaciones() {
        Encomienda e = nueva();
        assertTrue(remitente.getEncomiendasEnviadas().contains(e));
        assertTrue(destinatario.getEncomiendasRecibidas().contains(e));
        assertTrue(origen.getEncomiendasOrigen().contains(e));
        assertTrue(destino.getEncomiendasDestino().contains(e));
    }

    @Test
    @DisplayName("calcularPesoTotal suma los paquetes")
    void peso() {
        Encomienda e = nueva();
        e.agregarPaquete("PQ-2", 2.5);
        assertEquals(12.5, e.calcularPesoTotal(), 0.001);
    }

    @Test
    @DisplayName("Sin remitente, destinatario, sucursales o paquete no se crea y nada se enlaza")
    void invalidas() {
        assertThrows(IllegalArgumentException.class, () -> new Encomienda("C", 1, null, destinatario, origen, destino, "P", 1));
        assertThrows(IllegalArgumentException.class, () -> new Encomienda("C", 1, remitente, null, origen, destino, "P", 1));
        assertThrows(IllegalArgumentException.class, () -> new Encomienda("C", 1, remitente, destinatario, null, destino, "P", 1));
        assertThrows(IllegalArgumentException.class, () -> new Encomienda("C", 1, remitente, destinatario, origen, null, "P", 1));
        assertThrows(IllegalArgumentException.class, () -> new Encomienda("C", 1, remitente, destinatario, origen, destino, null, 1));
        assertTrue(remitente.getEncomiendasEnviadas().isEmpty());
    }

    @Test
    @DisplayName("asignarVehiculo elige uno disponible con capacidad y lo marca ocupado")
    void asignarVehiculo() {
        new Vehiculo("P-1", 5, true, origen);
        Vehiculo grande = new Vehiculo("P-2", 100, true, origen);
        Encomienda e = nueva();
        assertEquals(grande, origen.asignarVehiculo(e));
        assertFalse(grande.isDisponible());
        assertEquals(grande, e.getVehiculo());
        assertTrue(grande.getEncomiendas().contains(e));
        assertThrows(IllegalStateException.class, () -> origen.asignarVehiculo(e));
    }
}
