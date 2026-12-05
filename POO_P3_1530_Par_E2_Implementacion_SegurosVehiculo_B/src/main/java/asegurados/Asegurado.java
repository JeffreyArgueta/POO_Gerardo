package asegurados;

import java.util.ArrayList;
import java.util.List;
import polizas.Poliza;

public class Asegurado {

    private String docIdentidad;
    private String nombre;
    private List<Poliza> polizas = new ArrayList<>();

    public Asegurado(String docIdentidad, String nombre) {
        if (docIdentidad == null || docIdentidad.isBlank() || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El documento de identidad y el nombre del asegurado son obligatorios");
        }
        this.docIdentidad = docIdentidad;
        this.nombre = nombre;
    }

    public String getDocIdentidad() {
        return docIdentidad;
    }

    public void setDocIdentidad(String docIdentidad) {
        this.docIdentidad = docIdentidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Poliza> getPolizas() {
        return polizas;
    }
}
