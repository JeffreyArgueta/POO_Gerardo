import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import artistas.Artista;
import catalogo.Album;
import catalogo.Cancion;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import oyentes.Oyente;
import oyentes.Suscripcion;

class RitmoUESTest {

    private Artista artista;
    private Album album;
    private Oyente premium;

    @BeforeEach
    void setUp() {
        artista = new Artista("A-1", "Los Cuscatlecos", "SV");
        album = new Album("Tierra", "Folk", LocalDate.of(2026, 3, 1), artista);
        premium = new Oyente("ana", "Ana", Suscripcion.PREMIUM);
    }

    @Test
    @DisplayName("Álbum se registra en su artista y empieza sin canciones")
    void instanciacion() {
        assertTrue(artista.getAlbumes().contains(album));
        assertTrue(album.getCanciones().isEmpty());
        assertThrows(IllegalArgumentException.class, () -> new Album("T", "G", LocalDate.now(), null));
    }

    @Test
    @DisplayName("agregarCancion valida ISRC y límite de 6 canciones")
    void agregarCancion() {
        assertTrue(album.agregarCancion("SVABC0000001", "Uno", 100));
        assertThrows(IllegalArgumentException.class, () -> album.agregarCancion("SV12", "Corto", 100));
        assertThrows(IllegalArgumentException.class, () -> album.agregarCancion("XXABC0000001", "Prefijo", 100));
        for (int i = 2; i <= 6; i++) {
            album.agregarCancion("SVABC000000" + i, "T" + i, 100);
        }
        assertThrows(IllegalStateException.class, () -> album.agregarCancion("SVABC0000007", "Extra", 100));
        assertEquals(6, album.getCanciones().size());
    }

    @Test
    @DisplayName("valorar registra en la canción y en el oyente; promedio correcto")
    void valorar() {
        album.agregarCancion("SVABC0000001", "Uno", 215);
        Cancion c = album.getCanciones().get(0);
        assertEquals(0, c.calcularPromedio(), 0.001);
        c.valorar(premium, 5, LocalDate.of(2026, 4, 1));
        c.valorar(new Oyente("luis", "Luis", Suscripcion.ESTANDAR), 2, LocalDate.of(2026, 4, 1));
        assertEquals(3.5, c.calcularPromedio(), 0.001);
        assertEquals(1, premium.getValoraciones().size());
    }

    @Test
    @DisplayName("Valoraciones inválidas no se crean")
    void valoracionInvalida() {
        album.agregarCancion("SVABC0000001", "Uno", 215);
        Cancion c = album.getCanciones().get(0);
        Oyente gratis = new Oyente("pepe", "Pepe", Suscripcion.GRATUITA);
        assertThrows(IllegalArgumentException.class, () -> c.valorar(gratis, 3, LocalDate.of(2026, 4, 1)));
        assertThrows(IllegalArgumentException.class, () -> c.valorar(premium, 0, LocalDate.of(2026, 4, 1)));
        assertThrows(IllegalArgumentException.class, () -> c.valorar(premium, 3, LocalDate.of(2026, 1, 1)));
        assertTrue(c.getValoraciones().isEmpty());
        assertTrue(premium.getValoraciones().isEmpty());
    }
}
