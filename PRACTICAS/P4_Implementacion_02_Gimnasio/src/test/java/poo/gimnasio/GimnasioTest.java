package poo.gimnasio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GimnasioTest {

    private Atleta atleta;
    private RutinaCardio cardio;
    private RutinaFuerza sinPesas;
    private RutinaFuerza conPesas;

    @BeforeEach
    void setUp() {
        atleta = new Atleta("Marco");
        cardio = new RutinaCardio(5.0, "CARD1", 300);
        sinPesas = new RutinaFuerza(false, "FUER1", 400);
        conPesas = new RutinaFuerza(true, "FUER2", 400);
    }

    // 1. Instanciación

    @Test
    @DisplayName("Atleta se crea con lista de sesiones vacía")
    void atletaInstanciado() {
        assertEquals("Marco", atleta.getNombre());
        assertTrue(atleta.getSesiones().isEmpty());
        assertEquals(0, atleta.calcularCaloriasTotales(), 0.001);
    }

    @Test
    @DisplayName("Las rutinas se crean con sus valores y listas vacías")
    void rutinasInstanciadas() {
        assertEquals(5.0, cardio.getDistanciaKm(), 0.001);
        assertEquals(300, cardio.getCaloriasEstimadas(), 0.001);
        assertTrue(cardio.getSesiones().isEmpty());
        assertTrue(conPesas.isUsaPesas());
    }

    // 2. Herencia y polimorfismo

    @Test
    @DisplayName("Las rutinas heredan de Rutina y toString incluye datos propios")
    void herenciaYToString() {
        assertInstanceOf(Rutina.class, cardio);
        assertInstanceOf(Rutina.class, conPesas);
        assertEquals("Nombre: CARD1, Calorias estimadas: 300.0, Distancia: 5.0 km", cardio.toString());
        assertEquals("Nombre: FUER2, Calorias estimadas: 400.0, Usa pesas: true", conPesas.toString());
    }

    // 3. Operaciones principales

    @Test
    @DisplayName("registrarSesion guarda la sesión con las calorías recibidas")
    void registrarSesionValida() {
        cardio.registrarSesion(atleta, 320);
        assertEquals(320, atleta.getSesiones().get(0).getCalorias(), 0.001);
    }

    @Test
    @DisplayName("Fuerza sin pesas usa solo las calorías base")
    void fuerzaSinPesas() {
        sinPesas.registrarSesionFuerza(atleta, 350, 500);
        assertEquals(350, atleta.getSesiones().get(0).getCalorias(), 0.001);
    }

    @Test
    @DisplayName("Fuerza con pesas pondera 75% base y 25% carga")
    void fuerzaConPesas() {
        conPesas.registrarSesionFuerza(atleta, 400, 200);
        assertEquals(350, atleta.getSesiones().get(0).getCalorias(), 0.001);
    }

    @Test
    @DisplayName("calcularCaloriasTotales suma las sesiones del atleta")
    void caloriasTotales() {
        cardio.registrarSesion(atleta, 320);
        conPesas.registrarSesionFuerza(atleta, 400, 200);
        assertEquals(670, atleta.calcularCaloriasTotales(), 0.001);
    }

    // 4. Validaciones

    @Test
    @DisplayName("registrarSesion con atleta null o calorías negativas lanza excepción sin modificar estado")
    void registrarSesionInvalida() {
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> cardio.registrarSesion(null, 400));
        assertEquals("El atleta no existe", e1.getMessage());
        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> cardio.registrarSesion(atleta, -10));
        assertEquals("Las calorías deben ser mayores o igual a 0", e2.getMessage());
        assertTrue(cardio.getSesiones().isEmpty());
        assertTrue(atleta.getSesiones().isEmpty());
    }

    @Test
    @DisplayName("registrarSesionFuerza valida atleta y ambas calorías")
    void registrarSesionFuerzaInvalida() {
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> conPesas.registrarSesionFuerza(null, 300, 200));
        assertEquals("El atleta no existe", e1.getMessage());
        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> conPesas.registrarSesionFuerza(atleta, 300, -1));
        assertEquals("Las calorías deben ser mayores o igual a 0", e2.getMessage());
        assertTrue(conPesas.getSesiones().isEmpty());
        assertTrue(atleta.getSesiones().isEmpty());
    }

    // 5. Relaciones bidireccionales

    @Test
    @DisplayName("La misma Sesion aparece en la rutina y en el atleta")
    void relacionBidireccional() {
        cardio.registrarSesion(atleta, 320);
        Sesion sesion = cardio.getSesiones().get(0);
        assertTrue(atleta.getSesiones().contains(sesion));
        assertEquals(atleta, sesion.getAtleta());
        assertEquals(cardio, sesion.getRutina());
    }
}
