package beneficios;

import fincas.Lote;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Beneficio {

    private final static int MES_INICIO_TEMPORADA = 10;
    private final static int MES_FIN_TEMPORADA = 3;

    private String nombre;
    private double precioQuintal;
    private double capacidad;
    private List<Entrega> entregas = new ArrayList<>();

    public Beneficio(String nombre, double precioQuintal, double capacidad) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del beneficio es obligatorio");
        }
        if (precioQuintal <= 0 || capacidad <= 0) {
            throw new IllegalArgumentException("El precio por quintal y la capacidad deben ser mayores que 0");
        }
        this.nombre = nombre;
        this.precioQuintal = precioQuintal;
        this.capacidad = capacidad;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioQuintal() {
        return precioQuintal;
    }

    public double getCapacidad() {
        return capacidad;
    }

    public List<Entrega> getEntregas() {
        return entregas;
    }

    public double calcularQuintalesRecibidos() {
        double total = 0;
        for (Entrega entrega : entregas) {
            total += entrega.getQuintales();
        }
        return total;
    }

    public double calcularCapacidadDisponible() {
        return capacidad - calcularQuintalesRecibidos();
    }

    /**
     * Valida temporada (octubre a marzo) y capacidad (recibidos + nuevos <= capacidad);
     * si cumple, crea la entrega y la registra en el beneficio y en el lote.
     */
    public boolean recibir(Lote lote, LocalDate fecha, double quintales) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de la entrega es obligatoria");
        }
        int mes = fecha.getMonthValue();
        if (mes < MES_INICIO_TEMPORADA && mes > MES_FIN_TEMPORADA) {
            throw new IllegalArgumentException("La fecha está fuera de la temporada de cosecha (octubre a marzo)");
        }
        if (calcularQuintalesRecibidos() + quintales > capacidad) {
            throw new IllegalStateException("El beneficio no tiene capacidad para recibir " + quintales + " quintales");
        }
        Entrega entrega = new Entrega(this, lote, fecha, quintales);
        entregas.add(entrega);
        lote.getEntregas().add(entrega);
        return true;
    }

    public void imprimirEntregas() {
        System.out.println("Beneficio: " + nombre);
        double totalPagado = 0;
        for (Entrega entrega : entregas) {
            Lote lote = entrega.getLote();
            System.out.println("  Lote " + lote.getCodigo() + " | " + lote.getVariedad()
                    + " | Productor: " + lote.getFinca().getProductor().getNombre()
                    + " | " + entrega.getFecha() + " | " + entrega.getQuintales() + " qq | $" + entrega.getMonto());
            totalPagado += entrega.getMonto();
        }
        System.out.println("Total pagado: $" + totalPagado);
        System.out.println("Capacidad disponible: " + calcularCapacidadDisponible() + " qq");
    }
}
