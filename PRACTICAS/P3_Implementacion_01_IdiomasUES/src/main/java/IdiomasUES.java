import cursos.CursoIdioma;
import cursos.CursoIdioma.Nivel;
import cursos.Profesor;
import estudiantes.Estudiante;
import java.util.Date;

public class IdiomasUES {

    public static void main(String[] args) {
        try {
            Profesor profesor = new Profesor(1, "Laura Hernández", "Inglés");
            CursoIdioma ingles = new CursoIdioma("CI-1", "Inglés conversacional", 2, Nivel.BASICO, 10, profesor);
            CursoIdioma frances = new CursoIdioma("CI-2", "Francés avanzado", 1, Nivel.AVANZADO, 12, profesor);
            Estudiante ana = new Estudiante("01234567-8", "Ana", "Pérez", true);
            Estudiante luis = new Estudiante("07654321-0", "Luis", "Gómez", true);
            Estudiante rosa = new Estudiante("01111111-1", "Rosa", "Díaz", false);

            System.out.println("=== Matrículas válidas ===");
            ingles.matricularEstudiante(ana, new Date());
            ingles.matricularEstudiante(luis, new Date());
            frances.matricularEstudiante(ana, new Date());
            System.out.println("Matriculados en " + ingles.getNombre() + ": " + ingles.getMatriculados() + "/" + ingles.getCupoMaximo());

            System.out.println("\n=== Curso lleno ===");
            try {
                ingles.matricularEstudiante(new Estudiante("09999999-9", "Marta", "Cruz", true), new Date());
                System.out.println("ERROR: no lanzó excepción");
            } catch (RuntimeException e) {
                System.out.println("OK excepción esperada: " + e.getMessage());
            }

            System.out.println("\n=== Estudiante inactivo ===");
            try {
                ingles.matricularEstudiante(rosa, new Date());
                System.out.println("ERROR: no lanzó excepción");
            } catch (RuntimeException e) {
                System.out.println("OK excepción esperada: " + e.getMessage());
            }

            System.out.println("\n=== Estudiante nulo ===");
            try {
                frances.matricularEstudiante(null, new Date());
                System.out.println("ERROR: no lanzó excepción");
            } catch (RuntimeException e) {
                System.out.println("OK excepción esperada: " + e.getMessage());
            }

            System.out.println("\n=== Curso sin profesor ===");
            try {
                new CursoIdioma("CI-3", "Alemán", 5, Nivel.INTERMEDIO, 8, null);
                System.out.println("ERROR: no lanzó excepción");
            } catch (RuntimeException e) {
                System.out.println("OK excepción esperada: " + e.getMessage());
            }
        } catch (RuntimeException e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
}
