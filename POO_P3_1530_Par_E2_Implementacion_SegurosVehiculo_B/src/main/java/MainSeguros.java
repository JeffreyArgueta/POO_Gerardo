import asegurados.Asegurado;
import java.time.LocalDate;
import polizas.CoberturaPoliza;
import polizas.Poliza;
import polizas.TipoCobertura;

public class MainSeguros {

    public static void main(String[] args) {
        Asegurado asegurado = new Asegurado("01234567-8", "Ana Pérez");
        int anioActual = LocalDate.now().getYear();

        System.out.println("=== Pólizas válidas (año actual " + anioActual + ") ===");
        Poliza nueva = new Poliza(1, LocalDate.now(), asegurado,
                new CoberturaPoliza(TipoCobertura.TODO_RIESGO, 500, 12), "P-111", "Toyota", anioActual - 2);
        Poliza media = new Poliza(2, LocalDate.now(), asegurado,
                new CoberturaPoliza(TipoCobertura.TERCEROS_COMPLETO, 500, 12), "P-222", "Honda", anioActual - 7);
        Poliza vieja = new Poliza(3, LocalDate.now(), asegurado,
                new CoberturaPoliza(TipoCobertura.RESPONSABILIDAD_CIVIL, 500, 6), "P-333", "Nissan", anioActual - 15);
        System.out.println("Póliza 1 (2 años): $" + nueva.getPrima());
        System.out.println("Póliza 2 (7 años): $" + media.getPrima());
        System.out.println("Póliza 3 (15 años): $" + vieja.getPrima());
        System.out.println("Vehículo de la póliza 3: " + vieja.getVehiculo().getMarca() + " " + vieja.getVehiculo().getPlaca()
                + ", edad " + vieja.getVehiculo().getEdad());
        System.out.println("Pólizas del asegurado: " + asegurado.getPolizas().size());

        System.out.println("\n=== Multiplicidades ===");
        try {
            new Poliza(4, LocalDate.now(), null, new CoberturaPoliza(TipoCobertura.TODO_RIESGO, 500, 12), "P-1", "Kia", 2020);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        try {
            new Poliza(5, LocalDate.now(), asegurado, null, "P-1", "Kia", 2020);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        try {
            new Poliza(6, LocalDate.now(), asegurado, new CoberturaPoliza(TipoCobertura.TODO_RIESGO, 500, 12), "", "Kia", 2020);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        System.out.println("Pólizas del asegurado (sin cambios): " + asegurado.getPolizas().size());
    }
}
