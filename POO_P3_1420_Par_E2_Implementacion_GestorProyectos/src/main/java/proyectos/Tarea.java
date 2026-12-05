package proyectos;

public class Tarea {

    public enum EstadoTarea {
        PENDIENTE, EN_PROCESO, COMPLETADA, CANCELADA
    }

    private String codigo;
    private String descripcion;
    private EstadoTarea estado;

    public Tarea(String codigo, String descripcion, EstadoTarea estado) {
        if (codigo == null || codigo.isBlank() || descripcion == null || descripcion.isBlank() || estado == null) {
            throw new IllegalArgumentException("El código, la descripción y el estado de la tarea son obligatorios");
        }
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public void setEstado(EstadoTarea estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado de la tarea es obligatorio");
        }
        this.estado = estado;
    }
}
