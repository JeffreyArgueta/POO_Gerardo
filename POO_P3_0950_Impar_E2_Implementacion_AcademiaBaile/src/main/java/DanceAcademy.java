import alumnos.Alumno;
import clases.ClaseBaile;
import clases.ClaseBaile.NivelBaile;
import clases.Instructor;
import java.util.Date;

public class DanceAcademy {

    public static void main(String[] args) {
        try {
            Instructor instructor = new Instructor(1, "Carla Mena", "Salsa");
            ClaseBaile salsa = new ClaseBaile("CB-1", "Salsa básica", 2, NivelBaile.PRINCIPIANTE, 4, instructor);
            ClaseBaile bachata = new ClaseBaile("CB-2", "Bachata pro", 1, NivelBaile.AVANZADO, 8, instructor);
            Alumno ana = new Alumno("01234567-8", "Ana", "Pérez");
            Alumno luis = new Alumno("07654321-0", "Luis", "Gómez");
            Alumno rosa = new Alumno("01111111-1", "Rosa", "Díaz");

            System.out.println("=== Inscripciones válidas ===");
            salsa.inscribirAlumno(ana, new Date());
            salsa.inscribirAlumno(luis, new Date());
            bachata.inscribirAlumno(rosa, new Date());
            System.out.println("Inscritos en " + salsa.getNombre() + ": " + salsa.getInscritos() + "/" + salsa.getCupos());

            System.out.println("\n=== Clase llena ===");
            try {
                salsa.inscribirAlumno(rosa, new Date());
                System.out.println("ERROR: no lanzó excepción");
            } catch (RuntimeException e) {
                System.out.println("OK excepción esperada: " + e.getMessage());
            }

            System.out.println("\n=== Alumno nulo ===");
            try {
                bachata.inscribirAlumno(null, new Date());
                System.out.println("ERROR: no lanzó excepción");
            } catch (RuntimeException e) {
                System.out.println("OK excepción esperada: " + e.getMessage());
            }

            System.out.println("\n=== Clase sin instructor ===");
            try {
                new ClaseBaile("CB-3", "Tango", 5, NivelBaile.INTERMEDIO, 6, null);
                System.out.println("ERROR: no lanzó excepción");
            } catch (RuntimeException e) {
                System.out.println("OK excepción esperada: " + e.getMessage());
            }
        } catch (RuntimeException e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
}
