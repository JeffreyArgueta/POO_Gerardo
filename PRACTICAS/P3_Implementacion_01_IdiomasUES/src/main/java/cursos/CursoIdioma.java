package cursos;

import estudiantes.Estudiante;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import matriculas.Matricula;

public class CursoIdioma {

    public enum Nivel {
        BASICO, INTERMEDIO, AVANZADO
    }

    private final static double PRECIO_BASICO = 15;
    private final static double PRECIO_INTERMEDIO = 25;
    private final static double PRECIO_AVANZADO = 35;
    private final static double PRECIO_POR_SEMANA = 4;

    private String codigo;
    private String nombre;
    private int cupoMaximo;
    private Nivel nivel;
    private int matriculados;
    private int semanas;
    private Profesor profesor;
    private List<Matricula> matriculas = new ArrayList<>();

    public CursoIdioma(String codigo, String nombre, int cupoMaximo, Nivel nivel, int semanas, Profesor profesor) {
        if (codigo == null || codigo.isBlank() || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El código y el nombre del curso son obligatorios");
        }
        if (cupoMaximo <= 0 || semanas <= 0) {
            throw new IllegalArgumentException("El cupo máximo y las semanas deben ser mayores que 0");
        }
        if (nivel == null) {
            throw new IllegalArgumentException("El nivel del curso es obligatorio");
        }
        if (profesor == null) {
            throw new IllegalArgumentException("El curso debe tener un profesor");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.cupoMaximo = cupoMaximo;
        this.nivel = nivel;
        this.semanas = semanas;
        this.profesor = profesor;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    public Nivel getNivel() {
        return nivel;
    }

    public int getMatriculados() {
        return matriculados;
    }

    public int getSemanas() {
        return semanas;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public List<Matricula> getMatriculas() {
        return matriculas;
    }

    public int getCupoDisponible() {
        return cupoMaximo - matriculados;
    }

    /**
     * Crea la matrícula del estudiante. El constructor de Matricula valida estudiante activo y cupo;
     * si falla, el objeto no se crea y se propaga la excepción.
     */
    public Matricula matricularEstudiante(Estudiante estudiante, Date fechaMatricula) {
        Matricula matricula = new Matricula(fechaMatricula, this, estudiante);
        System.out.println("Matrícula realizada con éxito");
        return matricula;
    }

    /**
     * Uso interno de Matricula: agrega la matrícula al curso e incrementa en 1 los matriculados.
     */
    public void registrarMatricula(Matricula matricula) {
        if (getCupoDisponible() <= 0) {
            throw new IllegalStateException("No hay cupo disponible en el curso " + nombre);
        }
        matriculas.add(matricula);
        matriculados++;
    }

    /**
     * Pago = precio base según el nivel (Básico $15, Intermedio $25, Avanzado $35) + semanas * $4.
     */
    public double calcularCostoMatricula() {
        double precioBase = switch (nivel) {
            case BASICO -> PRECIO_BASICO;
            case INTERMEDIO -> PRECIO_INTERMEDIO;
            case AVANZADO -> PRECIO_AVANZADO;
        };
        return precioBase + semanas * PRECIO_POR_SEMANA;
    }
}
