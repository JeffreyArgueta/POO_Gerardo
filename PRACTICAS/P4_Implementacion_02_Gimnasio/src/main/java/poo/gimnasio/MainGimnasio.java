package poo.gimnasio;

public class MainGimnasio {

    public static void main(String[] args) {
        // Crea un objeto Atleta
        Atleta atleta = new Atleta("Marco");
        // Crea CARD1 y CARD2 (cardio)
        RutinaCardio card1 = new RutinaCardio(5.0, "CARD1", 300);
        RutinaCardio card2 = new RutinaCardio(8.0, "CARD2", 450);
        // Crea FUER1 (sin pesas) y FUER2 (con pesas), 400 calorías estimadas
        RutinaFuerza fuer1 = new RutinaFuerza(false, "FUER1", 400);
        RutinaFuerza fuer2 = new RutinaFuerza(true, "FUER2", 400);

        // registrarSesion de CARD1 con 320 calorías
        card1.registrarSesion(atleta, 320);
        System.out.println("CARD1 registrada con 320 calorías");

        // registrarSesion de CARD2 con null como atleta
        try {
            card2.registrarSesion(null, 400);
            System.out.println("ERROR: CARD2 atleta null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK CARD2 atleta null -> excepción esperada: " + e.getMessage());
        }

        // registrarSesion de CARD2 con -10 calorías
        try {
            card2.registrarSesion(atleta, -10);
            System.out.println("ERROR: CARD2 calorías -10 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK CARD2 calorías -10 -> excepción esperada: " + e.getMessage());
        }

        // registrarSesion de CARD2 con 480 calorías
        card2.registrarSesion(atleta, 480);
        System.out.println("CARD2 registrada con 480 calorías");

        // registrarSesionFuerza de FUER1 con caloriasBase = 350 y caloriasCarga = 500
        fuer1.registrarSesionFuerza(atleta, 350, 500);
        System.out.println("FUER1 registrada con base 350 y carga 500 (sin pesas -> calorías = 350)");

        // registrarSesionFuerza de FUER2 con null como atleta
        try {
            fuer2.registrarSesionFuerza(null, 300, 200);
            System.out.println("ERROR: FUER2 atleta null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK FUER2 atleta null -> excepción esperada: " + e.getMessage());
        }

        // registrarSesionFuerza de FUER2 con caloriasCarga = -1
        try {
            fuer2.registrarSesionFuerza(atleta, 300, -1);
            System.out.println("ERROR: FUER2 carga -1 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK FUER2 carga -1 -> excepción esperada: " + e.getMessage());
        }

        // registrarSesionFuerza de FUER2 con caloriasBase = 400 y caloriasCarga = 200
        fuer2.registrarSesionFuerza(atleta, 400, 200);
        System.out.println("FUER2 registrada con base 400 y carga 200 (calorías = 400*0.75 + 200*0.25)");

        // Recorre las sesiones del atleta
        System.out.println("\n=== RECORRIDO DE SESIONES DEL ATLETA ===");
        System.out.println("Atleta: " + atleta.getNombre() + " | Cantidad de sesiones: " + atleta.getSesiones().size());
        for (Sesion sesion : atleta.getSesiones()) {
            System.out.println("Rutina: " + sesion.getRutina() + " | Calorías quemadas: " + sesion.getCalorias());
        }
        System.out.println("Total de calorías del atleta: " + atleta.calcularCaloriasTotales());
    }
}
