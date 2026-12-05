import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import beneficios.Beneficio;
import beneficios.Entrega;
import fincas.Finca;
import fincas.Lote;
import fincas.Variedad;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import productores.Productor;

class CosechaUESTest {

    private Productor productor;
    private Finca finca;
    private Beneficio beneficio;

    @BeforeEach
    void setUp() {
        productor = new Productor("0123", "Don Chepe", "7777");
        finca = new Finca("El Mirador", "Santa Ana", productor);
        beneficio = new Beneficio("Cuscatlán", 160, 30);
    }

    @Test
    @DisplayName("Finca se registra en el productor y empieza sin lotes")
    void instanciacion() {
        assertTrue(productor.getFincas().contains(finca));
        assertTrue(finca.getLotes().isEmpty());
        assertThrows(IllegalArgumentException.class, () -> new Finca("F", "M", null));
    }

    @Test
    @DisplayName("agregarLote valida código y máximo de 5 lotes")
    void agregarLote() {
        assertTrue(finca.agregarLote("L-01", Variedad.BOURBON, 900));
        assertThrows(IllegalArgumentException.class, () -> finca.agregarLote("L-001", Variedad.BOURBON, 900));
        assertThrows(IllegalArgumentException.class, () -> finca.agregarLote("A-01", Variedad.BOURBON, 900));
        for (int i = 2; i <= 5; i++) {
            finca.agregarLote("L-0" + i, Variedad.PACAS, 900);
        }
        assertThrows(IllegalStateException.class, () -> finca.agregarLote("L-06", Variedad.PACAS, 900));
        assertEquals(5, finca.getLotes().size());
    }

    @Test
    @DisplayName("Monto del ejemplo del enunciado: PACAMARA a 1500 m, 10 qq a $160 = $2100")
    void montoEjemplo() {
        finca.agregarLote("L-01", Variedad.PACAMARA, 1500);
        Lote lote = finca.getLotes().get(0);
        beneficio.recibir(lote, LocalDate.of(2026, 11, 1), 10);
        assertEquals(2100, beneficio.getEntregas().get(0).getMonto(), 0.001);
    }

    @Test
    @DisplayName("Monto sin altura ni pacamara es quintales * precio")
    void montoBase() {
        finca.agregarLote("L-01", Variedad.BOURBON, 800);
        Entrega e = new Entrega(beneficio, finca.getLotes().get(0), LocalDate.of(2026, 11, 1), 5);
        assertEquals(800, e.calcularMonto(), 0.001);
    }

    @Test
    @DisplayName("recibir registra la entrega en beneficio y lote")
    void recibir() {
        finca.agregarLote("L-01", Variedad.BOURBON, 800);
        Lote lote = finca.getLotes().get(0);
        assertTrue(beneficio.recibir(lote, LocalDate.of(2027, 3, 31), 10));
        assertEquals(1, lote.getEntregas().size());
        assertEquals(20, beneficio.calcularCapacidadDisponible(), 0.001);
    }

    @Test
    @DisplayName("Fuera de temporada o sin capacidad: no se crea la entrega")
    void invalidas() {
        finca.agregarLote("L-01", Variedad.BOURBON, 800);
        Lote lote = finca.getLotes().get(0);
        assertThrows(IllegalArgumentException.class, () -> beneficio.recibir(lote, LocalDate.of(2026, 7, 1), 5));
        assertThrows(IllegalArgumentException.class, () -> beneficio.recibir(lote, LocalDate.of(2026, 4, 1), 5));
        assertThrows(IllegalStateException.class, () -> beneficio.recibir(lote, LocalDate.of(2026, 10, 1), 31));
        assertTrue(beneficio.getEntregas().isEmpty());
        assertTrue(lote.getEntregas().isEmpty());
    }
}
