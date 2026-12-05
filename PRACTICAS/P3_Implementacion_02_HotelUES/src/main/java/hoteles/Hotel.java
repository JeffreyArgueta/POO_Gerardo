package hoteles;

import estadias.Estadia;
import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private final static int MAXIMO_HABITACIONES = 8;
    private final static int LONGITUD_CODIGO = 5;
    private final static String PREFIJO_CODIGO = "H-";

    private String nombre;
    private String ciudad;
    private List<Habitacion> habitaciones = new ArrayList<>();

    public Hotel(String nombre, String ciudad) {
        if (nombre == null || nombre.isBlank() || ciudad == null || ciudad.isBlank()) {
            throw new IllegalArgumentException("El nombre y la ciudad del hotel son obligatorios");
        }
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public List<Habitacion> getHabitaciones() {
        return habitaciones;
    }

    /**
     * Valida menos de 8 habitaciones y un código de 5 caracteres que empiece con "H-"; luego crea y agrega la habitación.
     */
    public boolean agregarHabitacion(String codigo, TipoHabitacion tipo, double tarifaNoche) {
        if (habitaciones.size() >= MAXIMO_HABITACIONES) {
            throw new IllegalStateException("El hotel ya tiene el máximo de " + MAXIMO_HABITACIONES + " habitaciones");
        }
        if (codigo == null || codigo.length() != LONGITUD_CODIGO || !codigo.startsWith(PREFIJO_CODIGO)) {
            throw new IllegalArgumentException("El código de la habitación debe tener 5 caracteres y comenzar con H-");
        }
        habitaciones.add(new Habitacion(codigo, tipo, tarifaNoche, this));
        return true;
    }

    public double calcularTotalFacturado() {
        double total = 0;
        for (Habitacion habitacion : habitaciones) {
            for (Estadia estadia : habitacion.getEstadias()) {
                total += estadia.getMonto();
            }
        }
        return total;
    }

    public void imprimirOcupacion() {
        System.out.println("Hotel: " + nombre + " (" + ciudad + ")");
        int sinEstadias = 0;
        for (Habitacion habitacion : habitaciones) {
            System.out.println("  Habitación " + habitacion.getCodigo() + " | " + habitacion.getTipo());
            if (habitacion.getEstadias().isEmpty()) {
                sinEstadias++;
            }
            for (Estadia estadia : habitacion.getEstadias()) {
                System.out.println("    " + estadia.getHuesped().getNombre() + " | " + estadia.getEntrada()
                        + " a " + estadia.getSalida() + " | $" + estadia.getMonto());
            }
        }
        System.out.println("Total facturado: $" + calcularTotalFacturado());
        System.out.println("Habitaciones sin estadías: " + sinEstadias);
    }
}
