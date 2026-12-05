/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.veterinaria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase de pruebas unitarias para el sistema veterinario.
 * Verifica instanciación, herencia, operaciones y validaciones.
 *
 * @author Rudy
 */
public class VeterinariaTest {

    private Mascota mascota;
    private Consulta consulta;
    private Cirugia cirugiaConAnestesia;
    private Cirugia cirugiaSinAnestesia;

    @BeforeEach
    public void setUp() {
        mascota = new Mascota("Firulais");
        consulta = new Consulta(30, "Consulta General", 50.0);
        cirugiaConAnestesia = new Cirugia(true, "Cirugía Mayor", 1000.0);
        cirugiaSinAnestesia = new Cirugia(false, "Cirugía Menor", 500.0);
    }

    // ============================================================
    // 1. INSTANCIACIÓN DE CLASES CONCRETAS
    // ============================================================

    @Test
    @DisplayName("Instanciación correcta de Mascota")
    public void testInstanciacionMascota() {
        assertNotNull(mascota);
        assertEquals("Firulais", mascota.getNombre());
        assertNotNull(mascota.getAtenciones(), "La lista de atenciones debe estar inicializada");
        assertTrue(mascota.getAtenciones().isEmpty(), "La lista de atenciones debe iniciar vacía");
    }

    @Test
    @DisplayName("Instanciación correcta de Consulta")
    public void testInstanciacionConsulta() {
        assertNotNull(consulta);
        assertEquals("Consulta General", consulta.getNombre());
        assertEquals(30, consulta.getDuracionMinutos());
        assertEquals(50.0, consulta.costoBase, 0.001);
        assertNotNull(consulta.atenciones);
        assertTrue(consulta.atenciones.isEmpty());
    }

    @Test
    @DisplayName("Instanciación correcta de Cirugia con anestesia")
    public void testInstanciacionCirugiaConAnestesia() {
        assertNotNull(cirugiaConAnestesia);
        assertEquals("Cirugía Mayor", cirugiaConAnestesia.getNombre());
        assertEquals(1000.0, cirugiaConAnestesia.costoBase, 0.001);
        assertTrue(cirugiaConAnestesia.isRequiereAnestesia());
    }

    @Test
    @DisplayName("Instanciación correcta de Cirugia sin anestesia")
    public void testInstanciacionCirugiaSinAnestesia() {
        assertNotNull(cirugiaSinAnestesia);
        assertEquals("Cirugía Menor", cirugiaSinAnestesia.getNombre());
        assertFalse(cirugiaSinAnestesia.isRequiereAnestesia());
    }

    @Test
    @DisplayName("Instanciación correcta de Atencion")
    public void testInstanciacionAtencion() {
        Atencion atencion = new Atencion(75.0, mascota, consulta);

        assertNotNull(atencion);
        assertEquals(75.0, atencion.getCosto(), 0.001);
        assertEquals(mascota, atencion.getMascota());
        assertEquals(consulta, atencion.getServicio());
    }

    // ============================================================
    // 2. IMPLEMENTACIÓN DE LA HERENCIA
    // ============================================================

    @Test
    @DisplayName("Consulta es instancia de ServicioVeterinario")
    public void testConsultaEsServicioVeterinario() {
        assertTrue(consulta instanceof ServicioVeterinario,
                "Consulta debe heredar de ServicioVeterinario");
    }

    @Test
    @DisplayName("Cirugia es instancia de ServicioVeterinario")
    public void testCirugiaEsServicioVeterinario() {
        assertTrue(cirugiaConAnestesia instanceof ServicioVeterinario,
                "Cirugia debe heredar de ServicioVeterinario");
    }

    @Test
    @DisplayName("Polimorfismo: lista de ServicioVeterinario acepta Consulta y Cirugia")
    public void testPolimorfismoServicios() {
        java.util.List<ServicioVeterinario> servicios = new java.util.ArrayList<>();
        servicios.add(consulta);
        servicios.add(cirugiaConAnestesia);
        servicios.add(cirugiaSinAnestesia);

        assertEquals(3, servicios.size());
        for (ServicioVeterinario s : servicios) {
            assertNotNull(s.getNombre());
            assertTrue(s.costoBase >= 0);
        }
    }

    @Test
    @DisplayName("Herencia: registrarAtencion definido en la clase madre funciona en subclases")
    public void testHerenciaRegistrarAtencion() {
        consulta.registrarAtencion(mascota, 60.0);
        cirugiaConAnestesia.registrarAtencion(mascota, 800.0);

        assertEquals(1, consulta.atenciones.size());
        assertEquals(1, cirugiaConAnestesia.atenciones.size());
        assertEquals(2, mascota.getAtenciones().size(),
                "Ambos servicios deben sumar atenciones a la mascota");
    }

    @Test
    @DisplayName("toString de Consulta usa super.toString() y agrega duración")
    public void testToStringConsulta() {
        String str = consulta.toString();
        assertTrue(str.contains("Consulta General"));
        assertTrue(str.contains("Costo base: 50.0"));
        assertTrue(str.contains("Duracion: 30 min"));
    }

    @Test
    @DisplayName("toString de Cirugia usa super.toString() y agrega anestesia")
    public void testToStringCirugia() {
        String str = cirugiaConAnestesia.toString();
        assertTrue(str.contains("Cirugía Mayor"));
        assertTrue(str.contains("Costo base: 1000.0"));
        assertTrue(str.contains("Requiere anestesia: true"));
    }

    @Test
    @DisplayName("Método abstracto: ServicioVeterinario no puede instanciarse directamente")
    public void testServicioVeterinarioEsAbstracto() {
        assertTrue(java.lang.reflect.Modifier.isAbstract(
                        ServicioVeterinario.class.getModifiers()),
                "ServicioVeterinario debe ser abstracto");
    }

    // ============================================================
    // 3. OPERACIONES Y SUS VALIDACIONES
    // ============================================================

    // ----- registrarAtencion (clase base) -----

    @Test
    @DisplayName("registrarAtencion crea y asocia la Atencion en ambas listas")
    public void testRegistrarAtencionExitosa() {
        consulta.registrarAtencion(mascota, 75.0);

        assertEquals(1, consulta.atenciones.size());
        assertEquals(1, mascota.getAtenciones().size());

        Atencion atencion = consulta.atenciones.get(0);
        assertEquals(75.0, atencion.getCosto(), 0.001);
        assertEquals(mascota, atencion.getMascota());
        assertEquals(consulta, atencion.getServicio());

        assertSame(atencion, mascota.getAtenciones().get(0),
                "Debe ser la misma instancia en ambas listas");
    }

    @Test
    @DisplayName("registrarAtencion con costo cero es válido")
    public void testRegistrarAtencionCostoCero() {
        consulta.registrarAtencion(mascota, 0.0);
        assertEquals(0.0, consulta.atenciones.get(0).getCosto(), 0.001);
    }

    @Test
    @DisplayName("registrarAtencion con mascota null lanza excepción")
    public void testRegistrarAtencionMascotaNull() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> consulta.registrarAtencion(null, 75.0)
        );
        assertEquals("La mascota no existe", ex.getMessage());
        assertTrue(consulta.atenciones.isEmpty());
    }

    @Test
    @DisplayName("registrarAtencion con costo negativo lanza excepción")
    public void testRegistrarAtencionCostoNegativo() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> consulta.registrarAtencion(mascota, -10.0)
        );
        assertEquals("El costo debe ser mayor o igual a 0", ex.getMessage());
        assertTrue(consulta.atenciones.isEmpty());
        assertTrue(mascota.getAtenciones().isEmpty());
    }

    // ----- registrarCirugia (operación específica) -----

    @Test
    @DisplayName("registrarCirugia con anestesia aplica fórmula 60/40")
    public void testRegistrarCirugiaConAnestesia() {
        double costoProcedimiento = 1000.0;
        double costoAnestesia = 500.0;
        // (1000 * 0.6) + (500 * 0.4) = 600 + 200 = 800
        double esperado = 800.0;

        cirugiaConAnestesia.registrarCirugia(mascota, costoProcedimiento, costoAnestesia);

        assertEquals(1, cirugiaConAnestesia.atenciones.size());
        assertEquals(1, mascota.getAtenciones().size());
        assertEquals(esperado, cirugiaConAnestesia.atenciones.get(0).getCosto(), 0.001);
    }

    @Test
    @DisplayName("registrarCirugia sin anestesia usa solo costoProcedimiento")
    public void testRegistrarCirugiaSinAnestesia() {
        double costoProcedimiento = 500.0;
        double costoAnestesia = 999.0; // debe ignorarse

        cirugiaSinAnestesia.registrarCirugia(mascota, costoProcedimiento, costoAnestesia);

        assertEquals(1, cirugiaSinAnestesia.atenciones.size());
        assertEquals(500.0, cirugiaSinAnestesia.atenciones.get(0).getCosto(), 0.001,
                "Sin anestesia, el costo total debe ser el del procedimiento");
    }

    @Test
    @DisplayName("registrarCirugia con anestesia y costos 0 resulta en 0")
    public void testRegistrarCirugiaCostosMinimos() {
        cirugiaConAnestesia.registrarCirugia(mascota, 0.0, 0.0);
        assertEquals(0.0, cirugiaConAnestesia.atenciones.get(0).getCosto(), 0.001);
    }

    @Test
    @DisplayName("registrarCirugia con anestesia y costos máximos resulta en 1000")
    public void testRegistrarCirugiaCostosMaximos() {
        cirugiaConAnestesia.registrarCirugia(mascota, 1000.0, 1000.0);
        assertEquals(1000.0, cirugiaConAnestesia.atenciones.get(0).getCosto(), 0.001);
    }

    @Test
    @DisplayName("registrarCirugia con mascota null lanza excepción")
    public void testRegistrarCirugiaMascotaNull() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> cirugiaConAnestesia.registrarCirugia(null, 1000.0, 500.0)
        );
        assertEquals("La mascota no existe", ex.getMessage());
        assertTrue(cirugiaConAnestesia.atenciones.isEmpty());
    }

    @Test
    @DisplayName("registrarCirugia con costoProcedimiento negativo lanza excepción")
    public void testRegistrarCirugiaProcedimientoNegativo() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> cirugiaConAnestesia.registrarCirugia(mascota, -100.0, 500.0)
        );
        assertEquals("Los costos deben ser mayores o igual a 0", ex.getMessage());
        assertTrue(cirugiaConAnestesia.atenciones.isEmpty());
    }

    @Test
    @DisplayName("registrarCirugia con costoAnestesia negativo lanza excepción")
    public void testRegistrarCirugiaAnestesiaNegativa() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> cirugiaConAnestesia.registrarCirugia(mascota, 1000.0, -50.0)
        );
        assertEquals("Los costos deben ser mayores o igual a 0", ex.getMessage());
        assertTrue(cirugiaConAnestesia.atenciones.isEmpty());
    }

    @Test
    @DisplayName("La Atencion de cirugía se asocia correctamente a mascota y servicio")
    public void testAsociacionAtencionCirugia() {
        cirugiaConAnestesia.registrarCirugia(mascota, 1000.0, 500.0);

        Atencion atencion = mascota.getAtenciones().get(0);
        assertEquals(mascota, atencion.getMascota());
        assertEquals(cirugiaConAnestesia, atencion.getServicio());
        assertSame(atencion, cirugiaConAnestesia.atenciones.get(0));
    }

    // ----- Setters de Mascota -----

    @Test
    @DisplayName("Setters de Mascota actualizan correctamente")
    public void testSettersMascota() {
        mascota.setNombre("Rex");
        assertEquals("Rex", mascota.getNombre());

        java.util.List<Atencion> nuevas = new java.util.ArrayList<>();
        mascota.setAtenciones(nuevas);
        assertSame(nuevas, mascota.getAtenciones());
    }

    // ----- Escenario integrador -----

    @Test
    @DisplayName("Escenario integrador: varios servicios sobre una mascota")
    public void testEscenarioIntegrador() {
        consulta.registrarAtencion(mascota, 60.0);
        cirugiaConAnestesia.registrarCirugia(mascota, 1000.0, 500.0); // 800
        cirugiaSinAnestesia.registrarCirugia(mascota, 300.0, 999.0);  // 300

        assertEquals(3, mascota.getAtenciones().size());

        double total = 0;
        for (Atencion a : mascota.getAtenciones()) {
            total += a.getCosto();
        }
        // 60 + 800 + 300 = 1160
        assertEquals(1160.0, total, 0.001,
                "El costo total acumulado de la mascota debe ser 1160");
    }
}