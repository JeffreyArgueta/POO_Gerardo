package poo.evaluaciones;

public class ExamenParcial extends Evaluacion {

    private int preguntas;

    public ExamenParcial(int preguntas, String nombre, double ponderacion) {
        super(nombre, ponderacion);
        this.preguntas = preguntas;
    }

    public int getPreguntas() {
        return preguntas;
    }

    public void setPreguntas(int preguntas) {
        this.preguntas = preguntas;
    }

    @Override
    public String toString() {
        return super.toString() + ", Preguntas: " + preguntas;
    }
}
