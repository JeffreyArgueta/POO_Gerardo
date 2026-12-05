package poo.evaluaciones;

public class Nota {

    private double nota;
    private Alumno alumno;
    private Evaluacion evaluacion;

    public Nota(double nota, Alumno alumno, Evaluacion evaluacion) {
        this.nota = nota;
        this.alumno = alumno;
        this.evaluacion = evaluacion;
    }

    public double getNota() {
        return nota;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public Evaluacion getEvaluacion() {
        return evaluacion;
    }
}
