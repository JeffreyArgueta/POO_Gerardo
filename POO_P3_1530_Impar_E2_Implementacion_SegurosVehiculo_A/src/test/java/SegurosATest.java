import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import personas.Asegurado;
import seguros.CoberturaPoliza;
import seguros.Poliza;
import seguros.TipoCobertura;
import vehiculos.Vehiculo;

class SegurosATest {

    private final static int ANIO = 2026;

    private Asegurado asegurado;

    @BeforeEach
    void setUp() {
        asegurado = new Asegurado("1", "Ana");
    }

    private Poliza poliza(int anioVehiculo) {
        return new Poliza(1, LocalDate.of(ANIO, 1, 1), asegurado,
                new CoberturaPoliza(TipoCobertura.TODO_RIESGO, 1000, 12), "P-1", "Toyota", anioVehiculo);
    }

    @Test
    @DisplayName("getEdad = año actual - año del vehículo")
    void edad() {
        assertEquals(4, new Vehiculo("P", "M", 2022).getEdad(ANIO));
    }

    @Test
    @DisplayName("Recargo: 0 hasta 5 años, 8 % mayor a 5, 15 % mayor a 10")
    void recargo() {
        CoberturaPoliza c = new CoberturaPoliza(TipoCobertura.TODO_RIESGO, 1000, 12);
        assertEquals(0, c.calcularRecargoPorEdad(5), 0.001);
        assertEquals(80, c.calcularRecargoPorEdad(6), 0.001);
        assertEquals(80, c.calcularRecargoPorEdad(10), 0.001);
        assertEquals(150, c.calcularRecargoPorEdad(11), 0.001);
    }

    @Test
    @DisplayName("calcularPrima suma prima base más recargo")
    void prima() {
        assertEquals(1000, poliza(2024).calcularPrima(ANIO), 0.001);
        assertEquals(1080, poliza(2019).calcularPrima(ANIO), 0.001);
        assertEquals(1150, poliza(2010).calcularPrima(ANIO), 0.001);
    }

    @Test
    @DisplayName("La póliza crea el vehículo, se enlaza al asegurado y calcula su prima")
    void constructor() {
        Poliza p = poliza(2024);
        assertEquals(1, p.getCoberturas().size());
        assertEquals("P-1", p.getCoberturas().get(0).getVehiculo().getPlaca());
        assertTrue(asegurado.getPolizas().contains(p));
        assertTrue(p.getPrima() > 0);
    }

    @Test
    @DisplayName("Sin asegurado o sin cobertura la póliza no se crea")
    void multiplicidades() {
        CoberturaPoliza c = new CoberturaPoliza(TipoCobertura.TODO_RIESGO, 1, 1);
        assertThrows(IllegalArgumentException.class, () -> new Poliza(1, LocalDate.now(), null, c, "P", "M", 2020));
        assertThrows(IllegalArgumentException.class, () -> new Poliza(1, LocalDate.now(), asegurado, null, "P", "M", 2020));
        assertTrue(asegurado.getPolizas().isEmpty());
    }
}
