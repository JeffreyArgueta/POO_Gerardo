package poo.viajes;

import java.util.ArrayList;
import java.util.List;

public class Itinerario {

    private String pasajero;
    private List<Boleto> boletos = new ArrayList<>();

    public Itinerario(String pasajero) {
        this.pasajero = pasajero;
    }

    public String getPasajero() {
        return pasajero;
    }

    public void setPasajero(String pasajero) {
        this.pasajero = pasajero;
    }

    public List<Boleto> getBoletos() {
        return boletos;
    }

    public void agregarBoleto(Boleto boleto) {
        if (boleto == null) {
            throw new IllegalArgumentException("El boleto no existe");
        }
        boletos.add(boleto);
    }

    /**
     * Suma el precio final de cada boleto, en el orden en que fueron agregados.
     */
    public double calcularTotal() {
        double total = 0;
        for (Boleto boleto : boletos) {
            total += boleto.calcularPrecioFinal();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Pasajero: " + pasajero + ", Cantidad de boletos: " + boletos.size();
    }
}
