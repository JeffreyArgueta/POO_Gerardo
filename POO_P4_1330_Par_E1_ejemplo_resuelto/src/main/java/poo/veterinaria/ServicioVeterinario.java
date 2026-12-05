/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.veterinaria;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Rudy
 */
public abstract class ServicioVeterinario {

    private String nombre;
    protected double costoBase;
    protected List<Atencion> atenciones = new ArrayList<>();

    public ServicioVeterinario(String nombre, double costoBase) {
        this.nombre = nombre;
        this.costoBase = costoBase;
    }

    /**
     * Registra una atencion de la mascota con el costo recibido. Crea un objeto
     * Atencion y lo agrega tanto a la lista de atenciones del servicio como a
     * la lista de atenciones de la mascota.
     */
    public void registrarAtencion(Mascota mascota, double costoAtencion) {
        if (mascota == null) {
            throw new IllegalArgumentException("La mascota no existe");
        }
        if (costoAtencion < 0) {
            throw new IllegalArgumentException("El costo debe ser mayor o igual a 0");
        }

        Atencion atencion = new Atencion(costoAtencion, mascota, this);

        this.atenciones.add(atencion);
        mascota.getAtenciones().add(atencion);
    }

    @Override
    public String toString() {
        return "Nombre: " + this.getNombre() + ", Costo base: " + this.costoBase;
    }

    public String getNombre() {
        return nombre;
    }
}
