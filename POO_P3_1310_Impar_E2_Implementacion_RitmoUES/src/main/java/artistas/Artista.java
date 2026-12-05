package artistas;

import catalogo.Album;
import java.util.ArrayList;
import java.util.List;

public class Artista {

    private String codigo;
    private String nombreArtistico;
    private String pais;
    private List<Album> albumes = new ArrayList<>();

    public Artista(String codigo, String nombreArtistico, String pais) {
        if (codigo == null || codigo.isBlank() || nombreArtistico == null || nombreArtistico.isBlank() || pais == null || pais.isBlank()) {
            throw new IllegalArgumentException("El código, el nombre artístico y el país del artista son obligatorios");
        }
        this.codigo = codigo;
        this.nombreArtistico = nombreArtistico;
        this.pais = pais;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreArtistico() {
        return nombreArtistico;
    }

    public void setNombreArtistico(String nombreArtistico) {
        this.nombreArtistico = nombreArtistico;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public List<Album> getAlbumes() {
        return albumes;
    }
}
