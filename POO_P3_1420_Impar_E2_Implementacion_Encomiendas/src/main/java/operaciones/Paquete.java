package operaciones;

public class Paquete {

    private String codigo;
    private double pesoKg;
    private Encomienda encomienda;

    public Paquete(String codigo, double pesoKg, Encomienda encomienda) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código del paquete es obligatorio");
        }
        if (pesoKg <= 0) {
            throw new IllegalArgumentException("El peso del paquete debe ser mayor que 0");
        }
        if (encomienda == null) {
            throw new IllegalArgumentException("El paquete debe pertenecer a una encomienda");
        }
        this.codigo = codigo;
        this.pesoKg = pesoKg;
        this.encomienda = encomienda;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public Encomienda getEncomienda() {
        return encomienda;
    }
}
