package fincas;

import beneficios.Entrega;
import java.util.ArrayList;
import java.util.List;

public class Lote {

    private String codigo;
    private Variedad variedad;
    private int altitud;
    private double area;
    private Finca finca;
    private List<Entrega> entregas = new ArrayList<>();

    public Lote(String codigo, Variedad variedad, int altitud, Finca finca) {
        if (codigo == null || codigo.isBlank() || variedad == null) {
            throw new IllegalArgumentException("El código y la variedad del lote son obligatorios");
        }
        if (altitud <= 0) {
            throw new IllegalArgumentException("La altitud debe ser mayor que 0");
        }
        if (finca == null) {
            throw new IllegalArgumentException("El lote debe pertenecer a una finca");
        }
        this.codigo = codigo;
        this.variedad = variedad;
        this.altitud = altitud;
        this.finca = finca;
    }

    public String getCodigo() {
        return codigo;
    }

    public Variedad getVariedad() {
        return variedad;
    }

    public int getAltitud() {
        return altitud;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        if (area <= 0) {
            throw new IllegalArgumentException("El área debe ser mayor que 0");
        }
        this.area = area;
    }

    public Finca getFinca() {
        return finca;
    }

    public List<Entrega> getEntregas() {
        return entregas;
    }
}
