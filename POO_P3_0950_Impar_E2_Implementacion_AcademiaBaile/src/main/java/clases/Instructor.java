package clases;

public class Instructor {

    private int codigo;
    private String nombre;
    private String especialidad;

    public Instructor(int codigo, String nombre, String especialidad) {
        if (nombre == null || nombre.isBlank() || especialidad == null || especialidad.isBlank()) {
            throw new IllegalArgumentException("El nombre y la especialidad del instructor son obligatorios");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.especialidad = especialidad;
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

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
