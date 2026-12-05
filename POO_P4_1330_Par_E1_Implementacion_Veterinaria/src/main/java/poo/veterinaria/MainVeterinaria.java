package poo.veterinaria;

public class MainVeterinaria {

    public static void main(String[] args) {
        // Crea un objeto Mascota
        Mascota mascota = new Mascota("Firulais");
        // Crea CONS1 y CONS2 (30 minutos, costo base 50)
        Consulta cons1 = new Consulta(30, "CONS1", 50);
        Consulta cons2 = new Consulta(30, "CONS2", 50);
        // Crea CIR1 (sin anestesia) y CIR2 (con anestesia), costo base 200
        Cirugia cir1 = new Cirugia(false, "CIR1", 200);
        Cirugia cir2 = new Cirugia(true, "CIR2", 200);

        // registrarAtencion de CONS1 con costo 75
        cons1.registrarAtencion(mascota, 75);
        System.out.println("CONS1 registrado con costo 75");

        // registrarAtencion de CONS2 con null como mascota y costo 80
        try {
            cons2.registrarAtencion(null, 80);
            System.out.println("ERROR: CONS2 mascota null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK CONS2 mascota null -> excepción esperada: " + e.getMessage());
        }

        // registrarAtencion de CONS2 con costo -20
        try {
            cons2.registrarAtencion(mascota, -20);
            System.out.println("ERROR: CONS2 costo -20 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK CONS2 costo -20 -> excepción esperada: " + e.getMessage());
        }

        // registrarAtencion de CONS2 con costo 80
        cons2.registrarAtencion(mascota, 80);
        System.out.println("CONS2 registrado con costo 80");

        // registrarCirugia de CIR1 con costoProcedimiento = 80 y costoAnestesia = 35
        cir1.registrarCirugia(mascota, 80, 35);
        System.out.println("CIR1 registrado con procedimiento 80 y anestesia 35 (sin anestesia -> costo = 80)");

        // registrarCirugia de CIR2 con null como mascota
        try {
            cir2.registrarCirugia(null, 90, 75);
            System.out.println("ERROR: CIR2 mascota null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK CIR2 mascota null -> excepción esperada: " + e.getMessage());
        }

        // registrarCirugia de CIR2 con costoAnestesia = -2
        try {
            cir2.registrarCirugia(mascota, 100, -2);
            System.out.println("ERROR: CIR2 anestesia -2 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK CIR2 anestesia -2 -> excepción esperada: " + e.getMessage());
        }

        // registrarCirugia de CIR2 con costoProcedimiento = 75 y costoAnestesia = 75
        cir2.registrarCirugia(mascota, 75, 75);
        System.out.println("CIR2 registrado con procedimiento 75 y anestesia 75 (costo = 75*0.6 + 75*0.4 = 75)");

        // Recorre las atenciones de la mascota
        System.out.println("\n=== RECORRIDO DE ATENCIONES DE LA MASCOTA ===");
        System.out.println("Mascota: " + mascota.getNombre() + " | Cantidad de atenciones: " + mascota.getAtenciones().size());
        for (Atencion atencion : mascota.getAtenciones()) {
            System.out.println("Servicio: " + atencion.getServicio() + " | Costo obtenido: " + atencion.getCosto());
        }
    }
}
