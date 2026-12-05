package catalogo;

import artistas.Artista;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Album {

    private final static int MAXIMO_CANCIONES = 6;
    private final static int LONGITUD_ISRC = 12;
    private final static String PREFIJO_ISRC = "SV";

    private String titulo;
    private String genero;
    private LocalDate fechaLanzamiento;
    private Artista artista;
    private List<Cancion> canciones = new ArrayList<>();

    public Album(String titulo, String genero, LocalDate fechaLanzamiento, Artista artista) {
        if (titulo == null || titulo.isBlank() || genero == null || genero.isBlank() || fechaLanzamiento == null) {
            throw new IllegalArgumentException("El título, el género y la fecha de lanzamiento del álbum son obligatorios");
        }
        if (artista == null) {
            throw new IllegalArgumentException("El álbum debe tener un artista");
        }
        this.titulo = titulo;
        this.genero = genero;
        this.fechaLanzamiento = fechaLanzamiento;
        this.artista = artista;
        artista.getAlbumes().add(this);
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public Artista getArtista() {
        return artista;
    }

    public List<Cancion> getCanciones() {
        return canciones;
    }

    /**
     * Valida menos de 6 canciones y un ISRC de 12 caracteres que empiece con "SV"; luego crea y agrega la canción.
     */
    public boolean agregarCancion(String isrc, String titulo, int duracion) {
        if (canciones.size() >= MAXIMO_CANCIONES) {
            throw new IllegalStateException("El álbum ya tiene el máximo de " + MAXIMO_CANCIONES + " canciones");
        }
        if (isrc == null || isrc.length() != LONGITUD_ISRC || !isrc.startsWith(PREFIJO_ISRC)) {
            throw new IllegalArgumentException("El ISRC debe tener 12 caracteres y comenzar con SV");
        }
        canciones.add(new Cancion(isrc, titulo, duracion, this));
        return true;
    }

    public int calcularDuracionTotal() {
        int total = 0;
        for (Cancion cancion : canciones) {
            total += cancion.getDuracion();
        }
        return total;
    }

    private static String formatearDuracion(int segundos) {
        return String.format("%d:%02d", segundos / 60, segundos % 60);
    }

    public void imprimirResumen() {
        System.out.println("Álbum: " + titulo + " | Artista: " + artista.getNombreArtistico());
        for (Cancion cancion : canciones) {
            System.out.println("  " + cancion.getTitulo() + " | " + formatearDuracion(cancion.getDuracion())
                    + " | Valoraciones: " + cancion.getValoraciones().size()
                    + " | Promedio: " + String.format("%.2f", cancion.calcularPromedio()));
        }
        System.out.println("Duración total: " + formatearDuracion(calcularDuracionTotal()));
    }
}
