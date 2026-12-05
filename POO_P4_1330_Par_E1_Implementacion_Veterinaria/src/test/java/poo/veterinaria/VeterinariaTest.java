package poo.veterinaria;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class VeterinariaTest {

    private Mascota mascota;
    private Consulta consulta;
    private Cirugia sinAnestesia;
    private Cirugia conAnestesia;

    @BeforeEach
    void setUp() {
        mascota = new Mascota("Firulais");
        consulta = new Consulta(30, "CONS1", 50);
        sinAnestesia = new Cirugia(false, "CIR1", 200);
        conAnestesia = new Cirugia(true, "CIR2", 200);
    }

    // 1. Instanciación

    @Test
    @DisplayName("Mascota se crea con lista de atenciones vacía")
    void mascotaInstanciada() {
        assertEquals("Firulais", mascota.getNombre());
        assertTrue(mascota.getAtenciones().isEmpty());
    }

    @Test
    @DisplayName("Consulta y Cirugia se crean con sus valores y listas vacías")
    void serviciosInstanciados() {
        assertEquals(30, consulta.getDuracionMinutos());
        assertEquals(50, consulta.getCostoBase(), 0.001);
        assertTrue(consulta.getAtenciones().isEmpty());
        assertTrue(conAnestesia.isRequiereAnestesia());
        assertTrue(sinAnestesia.getAtenciones().isEmpty());
    }

    // 2. Herencia y polimorfismo

    @Test
    @DisplayName("Los servicios heredan de ServicioVeterinario y toString incluye datos propios")
    void herenciaYToString() {
        assertInstanceOf(ServicioVeterinario.class, consulta);
        assertInstanceOf(ServicioVeterinario.class, conAnestesia);
        assertEquals("Nombre: CONS1, Costo base: 50.0, Duracion: 30 min", consulta.toString());
        assertEquals("Nombre: CIR2, Costo base: 200.0, Requiere anestesia: true", conAnestesia.toString());
    }

    // 3. Operaciones principales

    @Test
    @DisplayName("registrarAtencion guarda la atención con el costo recibido")
    void registrarAtencionValida() {
        consulta.registrarAtencion(mascota, 75);
        assertEquals(75, mascota.getAtenciones().get(0).getCosto(), 0.001);
    }

    @Test
    @DisplayName("Cirugía sin anestesia cuesta solo el procedimiento")
    void cirugiaSinAnestesia() {
        sinAnestesia.registrarCirugia(mascota, 80, 35);
        assertEquals(80, mascota.getAtenciones().get(0).getCosto(), 0.001);
    }

    @Test
    @DisplayName("Cirugía con anestesia pondera 60% procedimiento y 40% anestesia")
    void cirugiaConAnestesia() {
        conAnestesia.registrarCirugia(mascota, 100, 50);
        assertEquals(80, mascota.getAtenciones().get(0).getCosto(), 0.001);
    }

    // 4. Validaciones

    @Test
    @DisplayName("registrarAtencion con mascota null o costo negativo lanza excepción sin modificar estado")
    void registrarAtencionInvalida() {
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class,
                () -> consulta.registrarAtencion(null, 80));
        assertEquals("La mascota no existe", e1.getMessage());
        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> consulta.registrarAtencion(mascota, -20));
        assertEquals("El costo debe ser mayor o igual a 0", e2.getMessage());
        assertTrue(consulta.getAtenciones().isEmpty());
        assertTrue(mascota.getAtenciones().isEmpty());
    }

    @Test
    @DisplayName("registrarCirugia valida mascota y ambos costos")
    void registrarCirugiaInvalida() {
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class,
                () -> conAnestesia.registrarCirugia(null, 90, 75));
        assertEquals("La mascota no existe", e1.getMessage());
        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> conAnestesia.registrarCirugia(mascota, 100, -2));
        assertEquals("Los costos deben ser mayores o igual a 0", e2.getMessage());
        assertTrue(conAnestesia.getAtenciones().isEmpty());
        assertTrue(mascota.getAtenciones().isEmpty());
    }

    // 5. Relaciones bidireccionales

    @Test
    @DisplayName("La misma Atencion aparece en el servicio y en la mascota")
    void relacionBidireccional() {
        consulta.registrarAtencion(mascota, 75);
        Atencion atencion = consulta.getAtenciones().get(0);
        assertTrue(mascota.getAtenciones().contains(atencion));
        assertEquals(mascota, atencion.getMascota());
        assertEquals(consulta, atencion.getServicio());
    }
}
