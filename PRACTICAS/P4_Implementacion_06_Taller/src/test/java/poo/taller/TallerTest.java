package poo.taller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TallerTest {

    private Vehiculo vehiculo;
    private ServicioRevision revision;
    private ServicioReparacion nacional;
    private ServicioReparacion importado;

    @BeforeEach
    void setUp() {
        vehiculo = new Vehiculo("P123-456");
        revision = new ServicioRevision(50000, "REV1", 20);
        nacional = new ServicioReparacion(false, "REP1", 150);
        importado = new ServicioReparacion(true, "REP2", 150);
    }

    // 1. Instanciación

    @Test
    @DisplayName("Vehiculo se crea con lista de intervenciones vacía")
    void vehiculoInstanciado() {
        assertEquals("P123-456", vehiculo.getPlaca());
        assertTrue(vehiculo.getIntervenciones().isEmpty());
        assertEquals(0, vehiculo.calcularGastoTotal(), 0.001);
    }

    @Test
    @DisplayName("Los servicios se crean con sus valores y listas vacías")
    void serviciosInstanciados() {
        assertEquals(50000, revision.getKilometraje());
        assertEquals(20, revision.getCostoEstimado(), 0.001);
        assertTrue(revision.getIntervenciones().isEmpty());
        assertTrue(importado.isUsaRepuestosImportados());
    }

    // 2. Herencia y polimorfismo

    @Test
    @DisplayName("Los servicios heredan de Servicio y toString incluye datos propios")
    void herenciaYToString() {
        assertInstanceOf(Servicio.class, revision);
        assertInstanceOf(Servicio.class, importado);
        assertEquals("Nombre: REV1, Costo estimado: 20.0, Kilometraje: 50000", revision.toString());
        assertEquals("Nombre: REP2, Costo estimado: 150.0, Usa repuestos importados: true", importado.toString());
    }

    // 3. Operaciones principales

    @Test
    @DisplayName("registrarIntervencion guarda la intervención con el costo recibido")
    void registrarIntervencionValida() {
        revision.registrarIntervencion(vehiculo, 25);
        assertEquals(25, vehiculo.getIntervenciones().get(0).getCosto(), 0.001);
    }

    @Test
    @DisplayName("Reparación sin importados suma mano de obra y repuestos")
    void reparacionNacional() {
        nacional.registrarReparacion(vehiculo, 80, 100);
        assertEquals(180, vehiculo.getIntervenciones().get(0).getCosto(), 0.001);
    }

    @Test
    @DisplayName("Reparación con importados recarga 10% a los repuestos")
    void reparacionImportada() {
        importado.registrarReparacion(vehiculo, 80, 100);
        assertEquals(190, vehiculo.getIntervenciones().get(0).getCosto(), 0.001);
    }

    @Test
    @DisplayName("calcularGastoTotal suma las intervenciones del vehículo")
    void gastoTotal() {
        revision.registrarIntervencion(vehiculo, 25);
        importado.registrarReparacion(vehiculo, 80, 100);
        assertEquals(215, vehiculo.calcularGastoTotal(), 0.001);
    }

    // 4. Validaciones

    @Test
    @DisplayName("registrarIntervencion con vehículo null o costo negativo lanza excepción sin modificar estado")
    void registrarIntervencionInvalida() {
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> revision.registrarIntervencion(null, 30));
        assertEquals("El vehículo no existe", e1.getMessage());
        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> revision.registrarIntervencion(vehiculo, -10));
        assertEquals("El costo debe ser mayor o igual a 0", e2.getMessage());
        assertTrue(revision.getIntervenciones().isEmpty());
        assertTrue(vehiculo.getIntervenciones().isEmpty());
    }

    @Test
    @DisplayName("registrarReparacion valida vehículo y ambos costos")
    void registrarReparacionInvalida() {
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> importado.registrarReparacion(null, 60, 50));
        assertEquals("El vehículo no existe", e1.getMessage());
        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> importado.registrarReparacion(vehiculo, 60, -1));
        assertEquals("El costo debe ser mayor o igual a 0", e2.getMessage());
        assertTrue(importado.getIntervenciones().isEmpty());
        assertTrue(vehiculo.getIntervenciones().isEmpty());
    }

    // 5. Relaciones bidireccionales

    @Test
    @DisplayName("La misma Intervencion aparece en el servicio y en el vehículo")
    void relacionBidireccional() {
        revision.registrarIntervencion(vehiculo, 25);
        Intervencion intervencion = revision.getIntervenciones().get(0);
        assertTrue(vehiculo.getIntervenciones().contains(intervencion));
        assertEquals(vehiculo, intervencion.getVehiculo());
        assertEquals(revision, intervencion.getServicio());
    }
}
