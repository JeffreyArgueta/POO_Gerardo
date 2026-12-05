import artistas.Artista;
import catalogo.Album;
import catalogo.Cancion;
import java.time.LocalDate;
import oyentes.Oyente;
import oyentes.Suscripcion;

public class RitmoUES {

    public static void main(String[] args) {
        Artista artista = new Artista("A-1", "Los Cuscatlecos", "El Salvador");
        Album album = new Album("Tierra Nueva", "Folk", LocalDate.of(2026, 3, 1), artista);
        Oyente ana = new Oyente("ana", "Ana Pérez", Suscripcion.PREMIUM);
        Oyente luis = new Oyente("luis", "Luis Gómez", Suscripcion.ESTANDAR);
        Oyente gratis = new Oyente("pepe", "Pepe Díaz", Suscripcion.GRATUITA);

        System.out.println("=== Agregar canciones ===");
        album.agregarCancion("SVABC0000001", "Volcán", 215);
        album.agregarCancion("SVABC0000002", "Río Lempa", 190);
        System.out.println("Canciones: " + album.getCanciones().size());

        try {
            album.agregarCancion("XXABC0000003", "Prefijo malo", 100);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        try {
            album.agregarCancion("SV123", "Corto", 100);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        for (int i = 3; i <= 6; i++) {
            album.agregarCancion("SVABC000000" + i, "Tema " + i, 180);
        }
        try {
            album.agregarCancion("SVABC0000007", "Séptima", 100);
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== Valoraciones ===");
        Cancion volcan = album.getCanciones().get(0);
        volcan.valorar(ana, 5, LocalDate.of(2026, 4, 1));
        volcan.valorar(luis, 4, LocalDate.of(2026, 4, 2));
        System.out.println("Promedio de Volcán: " + volcan.calcularPromedio());
        try {
            volcan.valorar(gratis, 3, LocalDate.of(2026, 4, 3));
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        try {
            volcan.valorar(ana, 6, LocalDate.of(2026, 4, 3));
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }
        try {
            volcan.valorar(ana, 3, LocalDate.of(2026, 2, 1));
            System.out.println("ERROR: no lanzó excepción");
        } catch (RuntimeException e) {
            System.out.println("OK excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== Resumen del álbum ===");
        album.imprimirResumen();
    }
}
