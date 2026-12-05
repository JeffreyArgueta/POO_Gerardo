package vehiculos;

import java.time.LocalDate;

public class Vehiculo {

    private String marca;
    private String placa;
    private int anio;

    public Vehiculo(String placa, String marca, int anio) {
        if (placa == null || placa.isBlank() || marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("La placa y la marca del vehículo son obligatorias");
        }
        if (anio <= 0) {
            throw new IllegalArgumentException("El año del vehículo debe ser mayor que 0");
        }
        this.placa = placa;
        this.marca = marca;
        this.anio = anio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    /**
     * Edad = año actual recibido - año del vehículo.
     */
    public int getEdad(int anioActual) {
        return anioActual - anio;
    }

    /**
     * Edad = LocalDate.now().getYear() - año del vehículo.
     */
    public int getEdad() {
        return getEdad(LocalDate.now().getYear());
    }
}
