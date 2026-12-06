package poo.taller;

public class MainTaller {

    public static void main(String[] args) {
        // Crea un objeto Vehiculo
        Vehiculo vehiculo = new Vehiculo("P123-456");
        // Crea REV1 y REV2 (revisión)
        ServicioRevision rev1 = new ServicioRevision(50000, "REV1", 20);
        ServicioRevision rev2 = new ServicioRevision(120000, "REV2", 35);
        // Crea REP1 (sin importados) y REP2 (con importados), 150 de costo estimado
        ServicioReparacion rep1 = new ServicioReparacion(false, "REP1", 150);
        ServicioReparacion rep2 = new ServicioReparacion(true, "REP2", 150);

        // registrarIntervencion de REV1 con costo 25
        rev1.registrarIntervencion(vehiculo, 25);
        System.out.println("REV1 registrada con costo 25");

        // registrarIntervencion de REV2 con null como vehículo
        try {
            rev2.registrarIntervencion(null, 30);
            System.out.println("ERROR: REV2 vehículo null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK REV2 vehículo null -> excepción esperada: " + e.getMessage());
        }

        // registrarIntervencion de REV2 con costo -10
        try {
            rev2.registrarIntervencion(vehiculo, -10);
            System.out.println("ERROR: REV2 costo -10 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK REV2 costo -10 -> excepción esperada: " + e.getMessage());
        }

        // registrarIntervencion de REV2 con costo 40
        rev2.registrarIntervencion(vehiculo, 40);
        System.out.println("REV2 registrada con costo 40");

        // registrarReparacion de REP1 con manoObra = 80 y repuestos = 100
        rep1.registrarReparacion(vehiculo, 80, 100);
        System.out.println("REP1 registrada con mano de obra 80 y repuestos 100 (sin importados -> costo = 80+100)");

        // registrarReparacion de REP2 con null como vehículo
        try {
            rep2.registrarReparacion(null, 60, 50);
            System.out.println("ERROR: REP2 vehículo null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK REP2 vehículo null -> excepción esperada: " + e.getMessage());
        }

        // registrarReparacion de REP2 con repuestos = -1
        try {
            rep2.registrarReparacion(vehiculo, 60, -1);
            System.out.println("ERROR: REP2 repuestos -1 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK REP2 repuestos -1 -> excepción esperada: " + e.getMessage());
        }

        // registrarReparacion de REP2 con manoObra = 80 y repuestos = 100
        rep2.registrarReparacion(vehiculo, 80, 100);
        System.out.println("REP2 registrada con mano de obra 80 y repuestos 100 (costo = 80+100*1.10)");

        // Recorre las intervenciones del vehículo
        System.out.println("\n=== RECORRIDO DE INTERVENCIONES DEL VEHÍCULO ===");
        System.out.println("Vehículo: " + vehiculo.getPlaca() + " | Cantidad de intervenciones: " + vehiculo.getIntervenciones().size());
        for (Intervencion intervencion : vehiculo.getIntervenciones()) {
            System.out.println("Servicio: " + intervencion.getServicio() + " | Costo: " + intervencion.getCosto());
        }
        System.out.println("Gasto total del vehículo: " + vehiculo.calcularGastoTotal());
    }
}
