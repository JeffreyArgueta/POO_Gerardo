package oyentes;

import catalogo.Valoracion;
import java.util.ArrayList;
import java.util.List;

public class Oyente {

    private String usuario;
    private String nombre;
    private Suscripcion suscripcion;
    private List<Valoracion> valoraciones = new ArrayList<>();

    public Oyente(String usuario, String nombre, Suscripcion suscripcion) {
        if (usuario == null || usuario.isBlank() || nombre == null || nombre.isBlank() || suscripcion == null) {
            throw new IllegalArgumentException("El usuario, el nombre y la suscripción del oyente son obligatorios");
        }
        this.usuario = usuario;
        this.nombre = nombre;
        this.suscripcion = suscripcion;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Suscripcion getSuscripcion() {
        return suscripcion;
    }

    public void setSuscripcion(Suscripcion suscripcion) {
        this.suscripcion = suscripcion;
    }

    public List<Valoracion> getValoraciones() {
        return valoraciones;
    }
}
