/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package poo.veterinaria;

import java.util.List;

/**
 *
 * @author Rudy
 */
public class MainVeterinaria {

    public static void main(String[] args) {

        // Crea un objeto Mascota
        Mascota mascota = new Mascota("Firulais");

        // Crea un objeto Consulta con nombre CONS1, con costo base 50
        Consulta cons1 = new Consulta(30, "CONS1", 50.0);

        // Crea un objeto Consulta con nombre CONS2, con costo base 50
        Consulta cons2 = new Consulta(30, "CONS2", 50.0);

        // Crea un objeto Cirugia con nombre CIR1, con costo base 200, que no requiere anestesia
        Cirugia cir1 = new Cirugia(false, "CIR1", 200.0);

        // Crea un objeto Cirugia con nombre CIR2, con costo base 200
        Cirugia cir2 = new Cirugia(true, "CIR2", 200.0);

        // Registra CONS1 para la mascota con costo 75
        cons1.registrarAtencion(mascota, 75.0);
        System.out.println("CONS1 registrado con costo 75");

        // Registra CONS2 enviando null como mascota con costo 80 (se espera excepción)
        try {
            cons2.registrarAtencion(null,   80.0);
            System.out.println("ERROR: CONS2 con mascota null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK CONS2 mascota null -> excepción esperada: " + e.getMessage());
        }

        // Registra CONS2 para la mascota con costo -20 (se espera excepción)
        try {
            cons2.registrarAtencion(mascota, -20.0);
            System.out.println("ERROR: CONS2 con costo -20 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK CONS2 costo -20 -> excepción esperada: " + e.getMessage());
        }

        // Registra CONS2 para la mascota con costo 80
        cons2.registrarAtencion(mascota, 80.0);
        System.out.println("CONS2 registrado con costo 80");

        // Registra CIR1 para la mascota con costo 35 en anestesia y 80 en procedimiento
        cir1.registrarCirugia(mascota, 80.0, 35.0);
        System.out.println("CIR1 registrado con procedimiento 80 y anestesia 35 "
                + "(sin anestesia -> costo = 80)");

        // Registra CIR2 enviando null como mascota con costo 75 en anestesia y 90 en procedimiento (se espera excepción)
        try {
            cir2.registrarCirugia(null, 90.0, 75.0);
            System.out.println("ERROR: CIR2 con mascota null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK CIR2 mascota null -> excepción esperada: " + e.getMessage());
        }

        // Registra CIR2 para la mascota con costo -2 en anestesia y 100 en procedimiento (se espera excepción)
        try {
            cir2.registrarCirugia(mascota, 100.0, -2.0);
            System.out.println("ERROR: CIR2 con anestesia -2 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK CIR2 anestesia -2 -> excepción esperada: " + e.getMessage());
        }

        // Registra CIR2 para la mascota con costo 75 en anestesia y 75 en procedimiento
        cir2.registrarCirugia(mascota, 75.0, 75.0);
        System.out.println("CIR2 registrado con procedimiento 75 y anestesia 75 "
                + "(costo = 75*0.6 + 75*0.4 = 75)");

        // Recorre las atenciones de la mascota e imprime los datos completos
        // del servicio según su tipo, y el costo obtenido en cada uno
        System.out.println();
        System.out.println("=== RECORRIDO DE ATENCIONES DE LA MASCOTA ===");
        List<Atencion> atenciones = mascota.getAtenciones();
        System.out.println("Mascota: " + mascota.getNombre()
                + " | Cantidad de atenciones: " + atenciones.size());

        for (Atencion a : atenciones) {
            System.out.println("Servicio: " + a.getServicio().toString()
                    + " | Costo obtenido: " + a.getCosto());
        }
    }
}
