package catalogo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import oyentes.Oyente;

public class Cancion {

    private String isrc;
    private String titulo;
    private int duracion;
    private Album album;
    private List<Valoracion> valoraciones = new ArrayList<>();

    public Cancion(String isrc, String titulo, int duracion, Album album) {
        if (isrc == null || isrc.isBlank() || titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El ISRC y el título de la canción son obligatorios");
        }
        if (duracion <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor que 0 segundos");
        }
        if (album == null) {
            throw new IllegalArgumentException("La canción debe pertenecer a un álbum");
        }
        this.isrc = isrc;
        this.titulo = titulo;
        this.duracion = duracion;
        this.album = album;
    }

    public String getIsrc() {
        return isrc;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracion() {
        return duracion;
    }

    public Album getAlbum() {
        return album;
    }

    public List<Valoracion> getValoraciones() {
        return valoraciones;
    }

    /**
     * Crea la valoración (el constructor valida suscripción, estrellas y fecha) y la registra en la canción y en el oyente.
     */
    public boolean valorar(Oyente oyente, int estrellas, LocalDate fecha) {
        Valoracion valoracion = new Valoracion(this, oyente, estrellas, fecha);
        valoraciones.add(valoracion);
        oyente.getValoraciones().add(valoracion);
        return true;
    }

    /**
     * Promedio de estrellas de las valoraciones; 0 si no hay ninguna.
     */
    public double calcularPromedio() {
        if (valoraciones.isEmpty()) {
            return 0;
        }
        double suma = 0;
        for (Valoracion valoracion : valoraciones) {
            suma += valoracion.getEstrellas();
        }
        return suma / valoraciones.size();
    }
}
