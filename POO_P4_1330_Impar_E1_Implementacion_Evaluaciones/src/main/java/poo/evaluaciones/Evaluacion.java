package poo.evaluaciones;

import java.util.ArrayList;
import java.util.List;

public abstract class Evaluacion {

    private String nombre;
    protected double ponderacion;
    protected List<Nota> notas = new ArrayList<>();

    public Evaluacion(String nombre, double ponderacion) {
        this.nombre = nombre;
        this.ponderacion = ponderacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPonderacion() {
        return ponderacion;
    }

    public void setPonderacion(double ponderacion) {
        this.ponderacion = ponderacion;
    }

    public List<Nota> getNotas() {
        return notas;
    }

    /**
     * Crea una Nota y la agrega a la lista de la evaluación y a la lista del alumno.
     */
    public void calificar(Alumno alumno, double notaEvaluacion) {
        if (alumno == null) {
            throw new IllegalArgumentException("El alumno no existe");
        }
        if (notaEvaluacion < 0) {
            throw new IllegalArgumentException("Las notas deben ser mayores o igual a 0");
        }
        Nota nota = new Nota(notaEvaluacion, alumno, this);
        notas.add(nota);
        alumno.getNotas().add(nota);
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Ponderacion: " + ponderacion;
    }
}
