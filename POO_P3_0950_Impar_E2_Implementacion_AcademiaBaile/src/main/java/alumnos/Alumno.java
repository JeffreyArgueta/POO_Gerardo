package alumnos;

public class Alumno {

    private String dui;
    private String nombre;
    private String apellido;

    public Alumno(String dui, String nombre, String apellido) {
        if (dui == null || dui.isBlank() || nombre == null || nombre.isBlank() || apellido == null || apellido.isBlank()) {
            throw new IllegalArgumentException("El DUI, el nombre y el apellido del alumno son obligatorios");
        }
        this.dui = dui;
        this.nombre = nombre;
        this.apellido = apellido;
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
}
