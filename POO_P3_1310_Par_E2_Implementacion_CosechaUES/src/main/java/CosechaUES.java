import beneficios.Beneficio;
import fincas.Finca;
import fincas.Lote;
import fincas.Variedad;
import java.time.LocalDate;
import productores.Productor;

public class CosechaUES {

    public static void main(String[] args) {
        Productor productor = new Productor("01234567-8", "Don Chepe", "7777-0000");
        Finca finca = new Finca("El Mirador", "Santa Ana", productor);
        Beneficio beneficio = new Beneficio("Beneficio Cuscatlán", 160, 30);

        System.out.println("=== Lotes ===");
        finca.agregarLote("L-01", Variedad.PACAMARA, 1500);
        finca.agregarLote("L-02", Variedad.BOURBON, 900);
        System.out.println("Lotes de la finca: " + finca.getLotes().size());
        try {
            finca.agregarLote("LOTE-3", Variedad.PACAS, 1000);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        try {
            finca.agregarLote("X-03", Variedad.PACAS, 1000);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        finca.agregarLote("L-03", Variedad.PACAS, 1000);
        finca.agregarLote("L-04", Variedad.PACAS, 1000);
        finca.agregarLote("L-05", Variedad.PACAS, 1000);
        try {
            finca.agregarLote("L-06", Variedad.PACAS, 1000);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== Entregas ===");
        Lote pacamara = finca.getLotes().get(0);
        Lote bourbon = finca.getLotes().get(1);
        beneficio.recibir(pacamara, LocalDate.of(2026, 11, 10), 10);
        beneficio.recibir(bourbon, LocalDate.of(2027, 1, 15), 5);
        System.out.println("Entregas recibidas: " + beneficio.getEntregas().size());
        try {
            beneficio.recibir(bourbon, LocalDate.of(2026, 6, 1), 5);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        try {
            beneficio.recibir(bourbon, LocalDate.of(2026, 12, 1), 20);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== Entregas del beneficio ===");
        beneficio.imprimirEntregas();
    }
}
