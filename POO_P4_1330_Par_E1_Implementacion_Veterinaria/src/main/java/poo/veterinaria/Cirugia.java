package poo.veterinaria;

public class Cirugia extends ServicioVeterinario {

    private final static double PORCENTAJE_ANESTESIA = 0.4;

    private boolean requiereAnestesia;

    public Cirugia(boolean requiereAnestesia, String nombre, double costoBase) {
        super(nombre, costoBase);
        this.requiereAnestesia = requiereAnestesia;
    }

    public boolean isRequiereAnestesia() {
        return requiereAnestesia;
    }

    public void setRequiereAnestesia(boolean requiereAnestesia) {
        this.requiereAnestesia = requiereAnestesia;
    }

    /**
     * Con anestesia: costoProcedimiento * (1 - PORCENTAJE_ANESTESIA) + costoAnestesia * PORCENTAJE_ANESTESIA.
     * Sin anestesia: costoProcedimiento.
     */
    public void registrarCirugia(Mascota mascota, double costoProcedimiento, double costoAnestesia) {
        if (mascota == null) {
            throw new IllegalArgumentException("La mascota no existe");
        }
        if (costoProcedimiento < 0 || costoAnestesia < 0) {
            throw new IllegalArgumentException("Los costos deben ser mayores o igual a 0");
        }
        double costoTotal = requiereAnestesia
                ? costoProcedimiento * (1 - PORCENTAJE_ANESTESIA) + costoAnestesia * PORCENTAJE_ANESTESIA
                : costoProcedimiento;
        registrarAtencion(mascota, costoTotal);
    }

    @Override
    public String toString() {
        return super.toString() + ", Requiere anestesia: " + requiereAnestesia;
    }
}
