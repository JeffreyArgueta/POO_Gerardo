import logistica.Sucursal;
import logistica.Vehiculo;
import operaciones.Encomienda;
import personas.Cliente;

public class RapidoExpress {

    public static void main(String[] args) {
        Cliente remitente = new Cliente("01234567-8", "Ana Pérez", "7777-1111", "Col. Escalón");
        Cliente destinatario = new Cliente("07654321-0", "Luis Gómez", "7777-2222", "Santa Ana");
        Sucursal origen = new Sucursal("S-1", "Central", "San Salvador", "2222-0000", "San Salvador");
        Sucursal destino = new Sucursal("S-2", "Occidente", "Santa Ana", "2444-0000", "Santa Ana");
        new Vehiculo("P-111", 50, true, origen);
        new Vehiculo("P-222", 500, true, origen);

        System.out.println("=== Encomienda válida ===");
        Encomienda encomienda = new Encomienda("Documentos y ropa", 120, remitente, destinatario, origen, destino, "PQ-1", 12.5);
        encomienda.agregarPaquete("PQ-2", 40);
        System.out.println("Guía: " + encomienda.getNumeroGuia() + " | Estado: " + encomienda.getEstado()
                + " | Paquetes: " + encomienda.getPaquetes().size() + " | Peso total: " + encomienda.calcularPesoTotal() + " kg");

        System.out.println("\n=== Asignar vehículo ===");
        Vehiculo asignado = origen.asignarVehiculo(encomienda);
        System.out.println("Vehículo asignado: " + asignado.getNumeroPlaca() + " (disponible: " + asignado.isDisponible() + ")");
        try {
            origen.asignarVehiculo(encomienda);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== Multiplicidades ===");
        try {
            new Encomienda("Caja", 10, null, destinatario, origen, destino, "PQ-3", 5);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        try {
            new Encomienda("Caja", 10, remitente, destinatario, origen, null, "PQ-3", 5);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        try {
            new Encomienda("Caja", 10, remitente, destinatario, origen, destino, null, 5);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        System.out.println("Encomiendas enviadas por " + remitente.getNombre() + ": " + remitente.getEncomiendasEnviadas().size());
    }
}
