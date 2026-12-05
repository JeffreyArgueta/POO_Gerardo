package poo.evaluaciones;

public class MainEvaluaciones {

    public static void main(String[] args) {
        // Crea un objeto Alumno
        Alumno alumno = new Alumno("Ana");
        // Crea PARC1 y PARC2 (20% de ponderación, 20 preguntas)
        ExamenParcial parc1 = new ExamenParcial(20, "PARC1", 0.2);
        ExamenParcial parc2 = new ExamenParcial(20, "PARC2", 0.2);
        // Crea PROY1 (sin defensa) y PROY2 (con defensa), 30% de ponderación
        Proyecto proy1 = new Proyecto(false, "PROY1", 0.3);
        Proyecto proy2 = new Proyecto(true, "PROY2", 0.3);

        // Califica PARC1 para el alumno con nota 7.5
        parc1.calificar(alumno, 7.5);
        System.out.println("PARC1 calificado con 7.5");

        // Califica PARC2 enviando null como alumno con nota 8.0
        try {
            parc2.calificar(null, 8.0);
            System.out.println("ERROR: PARC2 alumno null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK PARC2 alumno null -> excepción esperada: " + e.getMessage());
        }

        // Califica PARC2 para el alumno con nota -2
        try {
            parc2.calificar(alumno, -2);
            System.out.println("ERROR: PARC2 nota -2 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK PARC2 nota -2 -> excepción esperada: " + e.getMessage());
        }

        // Califica PARC2 para el alumno con nota 8.0
        parc2.calificar(alumno, 8.0);
        System.out.println("PARC2 calificado con 8.0");

        // Califica PROY1 con 3.5 en la defensa y 8.0 en el documento
        proy1.calificarProyecto(alumno, 8.0, 3.5);
        System.out.println("PROY1 calificado con documento 8.0 y defensa 3.5 (sin defensa -> nota = 8.0)");

        // Califica PROY2 enviando null como alumno (defensa 7.5, documento 9.0)
        try {
            proy2.calificarProyecto(null, 9.0, 7.5);
            System.out.println("ERROR: PROY2 alumno null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK PROY2 alumno null -> excepción esperada: " + e.getMessage());
        }

        // Califica PROY2 con -2 en la defensa y 10 en el documento
        try {
            proy2.calificarProyecto(alumno, 10, -2);
            System.out.println("ERROR: PROY2 defensa -2 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK PROY2 defensa -2 -> excepción esperada: " + e.getMessage());
        }

        // Califica PROY2 con 7.5 en la defensa y 7.5 en el documento
        proy2.calificarProyecto(alumno, 7.5, 7.5);
        System.out.println("PROY2 calificado con documento 7.5 y defensa 7.5 (nota = 7.5*0.6 + 7.5*0.4 = 7.5)");

        // Recorre las notas del alumno
        System.out.println("\n=== RECORRIDO DE NOTAS DEL ALUMNO ===");
        System.out.println("Alumno: " + alumno.getNombre() + " | Cantidad de notas: " + alumno.getNotas().size());
        for (Nota nota : alumno.getNotas()) {
            System.out.println("Evaluación: " + nota.getEvaluacion() + " | Nota obtenida: " + nota.getNota());
        }
    }
}
