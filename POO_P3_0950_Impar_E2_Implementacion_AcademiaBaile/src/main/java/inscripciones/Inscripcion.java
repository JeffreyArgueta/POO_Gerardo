package inscripciones;

import alumnos.Alumno;
import clases.ClaseBaile;
import java.util.Date;

public class Inscripcion {

    private Date fechaInscripcion;
    private ClaseBaile clase;
    private Alumno alumno;

    public Inscripcion(Date fechaInscripcion, ClaseBaile clase, Alumno alumno) {
        if (fechaInscripcion == null) {
            throw new IllegalArgumentException("La fecha de inscripción es obligatoria");
        }
        if (clase == null) {
            throw new IllegalArgumentException("La inscripción debe tener una clase de baile");
        }
        if (alumno == null) {
            throw new IllegalArgumentException("La inscripción debe tener un alumno");
        }
        this.fechaInscripcion = fechaInscripcion;
        this.clase = clase;
        this.alumno = alumno;
        clase.registrarInscripcion(this);
        System.out.println("Pago a realizar por " + alumno.getNombre() + " en " + clase.getNombre()
                + " (" + clase.getNivel() + "): $" + clase.calcularCostoInscripcion());
    }

    public Date getFechaInscripcion() {
        return fechaInscripcion;
    }

    public ClaseBaile getClase() {
        return clase;
    }

    public Alumno getAlumno() {
        return alumno;
    }
}
