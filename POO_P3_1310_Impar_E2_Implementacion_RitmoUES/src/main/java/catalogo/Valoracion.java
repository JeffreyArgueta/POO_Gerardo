package catalogo;

import java.time.LocalDate;
import oyentes.Oyente;
import oyentes.Suscripcion;

public class Valoracion {

    private final static int ESTRELLAS_MINIMAS = 1;
    private final static int ESTRELLAS_MAXIMAS = 5;

    private int estrellas;
    private LocalDate fecha;
    private Cancion cancion;
    private Oyente oyente;

    public Valoracion(Cancion cancion, Oyente oyente, int estrellas, LocalDate fecha) {
        if (cancion == null) {
            throw new IllegalArgumentException("La valoración debe tener una canción");
        }
        if (oyente == null) {
            throw new IllegalArgumentException("La valoración debe tener un oyente");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de la valoración es obligatoria");
        }
        if (oyente.getSuscripcion() == Suscripcion.GRATUITA) {
            throw new IllegalArgumentException("Un oyente con suscripción GRATUITA no puede valorar canciones");
        }
        if (estrellas < ESTRELLAS_MINIMAS || estrellas > ESTRELLAS_MAXIMAS) {
            throw new IllegalArgumentException("Las estrellas deben estar entre 1 y 5");
        }
        if (fecha.isBefore(cancion.getAlbum().getFechaLanzamiento())) {
            throw new IllegalArgumentException("La valoración no puede ser anterior al lanzamiento del álbum");
        }
        this.cancion = cancion;
        this.oyente = oyente;
        this.estrellas = estrellas;
        this.fecha = fecha;
    }

    public int getEstrellas() {
        return estrellas;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Cancion getCancion() {
        return cancion;
    }

    public Oyente getOyente() {
        return oyente;
    }
}
