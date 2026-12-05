package cursos;

public class Profesor {

    private int codigo;
    private String nombre;
    private String idioma;

    public Profesor(int codigo, String nombre, String idioma) {
        if (nombre == null || nombre.isBlank() || idioma == null || idioma.isBlank()) {
            throw new IllegalArgumentException("El nombre y el idioma del profesor son obligatorios");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.idioma = idioma;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
}
