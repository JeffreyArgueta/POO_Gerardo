package estudiantes;

public class Estudiante {

    private String dui;
    private String nombre;
    private String apellido;
    private boolean activo;

    public Estudiante(String dui, String nombre, String apellido, boolean activo) {
        if (dui == null || dui.isBlank() || nombre == null || nombre.isBlank() || apellido == null || apellido.isBlank()) {
            throw new IllegalArgumentException("El DUI, el nombre y el apellido del estudiante son obligatorios");
        }
        this.dui = dui;
        this.nombre = nombre;
        this.apellido = apellido;
        this.activo = activo;
    }

    public String getDui() {
        return dui;
    }

    public void setDui(String dui) {
        this.dui = dui;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
