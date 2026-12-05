/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.veterinaria;

/**
 *
 * @author Rudy
 */

public class Cirugia extends ServicioVeterinario {

    private final static double PORCENTAJE_ANESTESIA = 0.4;
    private boolean requiereAnestesia;

    public Cirugia(boolean requiereAnestesia, String nombre, double costoBase) {
        super(nombre, costoBase);
        this.requiereAnestesia = requiereAnestesia;
    }

    /**
     * Registra una cirugia para la mascota a partir del costo del procedimiento
     * y del costo de la anestesia. Si la cirugia requiere anestesia, el costo
     * total se calcula como costoProcedimiento * (1 - PORCENTAJE_ANESTESIA) +
     * costoAnestesia * PORCENTAJE_ANESTESIA. Si no requiere anestesia, el costo
     * total es costoProcedimiento (el costo de anestesia se ignora).
     */
    public void registrarCirugia(Mascota mascota, double costoProcedimiento, double costoAnestesia) {
        double costoTotal;

        if (mascota == null) {
            throw new IllegalArgumentException("La mascota no existe");
        }

        if (costoProcedimiento < 0 || costoAnestesia < 0) {
            throw new IllegalArgumentException("Los costos deben ser mayores o igual a 0");
        }

        if (this.requiereAnestesia) {
            costoTotal = (costoProcedimiento * (1 - PORCENTAJE_ANESTESIA))
                    + (costoAnestesia * PORCENTAJE_ANESTESIA);
        } else {
            costoTotal = costoProcedimiento;
        }

        registrarAtencion(mascota, costoTotal);
    }

    public boolean isRequiereAnestesia() {
        return requiereAnestesia;
    }

    @Override
    public String toString() {
        return super.toString() + ", Requiere anestesia: " + this.requiereAnestesia;
    }
}
