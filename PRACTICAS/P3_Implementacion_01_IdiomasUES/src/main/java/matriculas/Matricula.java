package matriculas;

import cursos.CursoIdioma;
import estudiantes.Estudiante;
import java.util.Date;

public class Matricula {

    private Date fechaMatricula;
    private CursoIdioma curso;
    private Estudiante estudiante;

    public Matricula(Date fechaMatricula, CursoIdioma curso, Estudiante estudiante) {
        if (fechaMatricula == null) {
            throw new IllegalArgumentException("La fecha de matrícula es obligatoria");
        }
        if (curso == null) {
            throw new IllegalArgumentException("La matrícula debe tener un curso");
        }
        if (estudiante == null) {
            throw new IllegalArgumentException("La matrícula debe tener un estudiante");
        }
        if (!estudiante.isActivo()) {
            throw new IllegalStateException("El estudiante " + estudiante.getNombre() + " no está activo");
        }
        this.fechaMatricula = fechaMatricula;
        this.curso = curso;
        this.estudiante = estudiante;
        curso.registrarMatricula(this);
        System.out.println("Pago a realizar por " + estudiante.getNombre() + " en " + curso.getNombre()
                + " (" + curso.getNivel() + "): $" + curso.calcularCostoMatricula());
    }

    public Date getFechaMatricula() {
        return fechaMatricula;
    }

    public CursoIdioma getCurso() {
        return curso;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }
}
