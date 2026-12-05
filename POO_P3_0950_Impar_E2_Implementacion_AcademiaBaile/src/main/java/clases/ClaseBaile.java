package clases;

import alumnos.Alumno;
import inscripciones.Inscripcion;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ClaseBaile {

    public enum NivelBaile {
        PRINCIPIANTE, INTERMEDIO, AVANZADO
    }

    private final static double PRECIO_PRINCIPIANTE = 10;
    private final static double PRECIO_INTERMEDIO = 20;
    private final static double PRECIO_AVANZADO = 30;
    private final static double PRECIO_POR_SEMANA = 5;

    private String codigo;
    private String nombre;
    private int cupos;
    private NivelBaile nivel;
    private int inscritos;
    private int duracion;
    private Instructor instructor;
    private List<Inscripcion> inscripciones = new ArrayList<>();

    public ClaseBaile(String codigo, String nombre, int cupos, NivelBaile nivel, int duracion, Instructor instructor) {
        if (codigo == null || codigo.isBlank() || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El código y el nombre de la clase son obligatorios");
        }
        if (cupos <= 0 || duracion <= 0) {
            throw new IllegalArgumentException("Los cupos y la duración deben ser mayores que 0");
        }
        if (nivel == null) {
            throw new IllegalArgumentException("El nivel de la clase es obligatorio");
        }
        if (instructor == null) {
            throw new IllegalArgumentException("La clase debe tener un instructor");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.cupos = cupos;
        this.nivel = nivel;
        this.duracion = duracion;
        this.instructor = instructor;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCupos() {
        return cupos;
    }

    public NivelBaile getNivel() {
        return nivel;
    }

    public int getInscritos() {
        return inscritos;
    }

    public int getDuracion() {
        return duracion;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public List<Inscripcion> getInscripciones() {
        return inscripciones;
    }

    public int getCuposDisponibles() {
        return cupos - inscritos;
    }

    /**
     * Crea la inscripción del alumno. El constructor de Inscripcion valida el cupo y,
     * si lo hay, registra la inscripción en esta clase (incrementa inscritos).
     */
    public Inscripcion inscribirAlumno(Alumno alumno, Date fechaInscripcion) {
        Inscripcion inscripcion = new Inscripcion(fechaInscripcion, this, alumno);
        System.out.println("Inscripción realizada con éxito");
        return inscripcion;
    }

    /**
     * Uso interno de Inscripcion: agrega la inscripción a la clase e incrementa en 1 los inscritos.
     */
    public void registrarInscripcion(Inscripcion inscripcion) {
        if (getCuposDisponibles() <= 0) {
            throw new IllegalStateException("No hay capacidad para la inscripción en la clase " + nombre);
        }
        inscripciones.add(inscripcion);
        inscritos++;
    }

    /**
     * Pago = precio base según el nivel (Principiante $10, Intermedio $20, Avanzado $30)
     * + duración en semanas * $5.
     */
    public double calcularCostoInscripcion() {
        double precioBase = switch (nivel) {
            case PRINCIPIANTE -> PRECIO_PRINCIPIANTE;
            case INTERMEDIO -> PRECIO_INTERMEDIO;
            case AVANZADO -> PRECIO_AVANZADO;
        };
        return precioBase + duracion * PRECIO_POR_SEMANA;
    }
}
