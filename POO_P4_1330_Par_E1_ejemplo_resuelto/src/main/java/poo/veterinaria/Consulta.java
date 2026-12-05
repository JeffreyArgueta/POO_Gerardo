/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.veterinaria;

/**
 *
 * @author Rudy
 */

public class Consulta extends ServicioVeterinario {

    private int duracionMinutos;

    public Consulta(int duracionMinutos, String nombre, double costoBase) {
        super(nombre, costoBase);
        this.duracionMinutos = duracionMinutos;
    }

    @Override
    public String toString() {
        return super.toString() + ", Duracion: " + this.getDuracionMinutos() + " min";
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }
}
