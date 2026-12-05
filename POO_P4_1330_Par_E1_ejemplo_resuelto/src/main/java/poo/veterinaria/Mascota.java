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

public class Mascota {

    private String nombre;
    private List<Atencion> atenciones;

    public Mascota(String nombre) {
        this.nombre = nombre;
        this.atenciones = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Atencion> getAtenciones() {
        return atenciones;
    }

    public void setAtenciones(List<Atencion> atenciones) {
        this.atenciones = atenciones;
    }
}
