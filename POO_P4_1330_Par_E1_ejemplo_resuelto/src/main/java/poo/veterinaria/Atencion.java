/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.veterinaria;

/**
 *
 * @author Rudy
 */

public class Atencion {

    private double costo;
    private Mascota mascota;
    private ServicioVeterinario servicio;

    public Atencion(double costo, Mascota mascota, ServicioVeterinario servicio) {
        this.costo = costo;
        this.mascota = mascota;
        this.servicio = servicio;
    }

    public double getCosto() {
        return costo;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public ServicioVeterinario getServicio() {
        return servicio;
    }
}
