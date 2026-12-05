package operaciones;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import logistica.Sucursal;
import logistica.Vehiculo;
import personas.Cliente;

public class Encomienda {

    public enum EstadoEncomienda {
        REGISTRADA, EN_TRANSITO, ENTREGADA, EXTRAVIADA
    }

    private static int contadorGuias = 0;

    private String numeroGuia;
    private LocalDate fechaRegistro;
    private String descripcion;
    private double valorDeclarado;
    private EstadoEncomienda estado = EstadoEncomienda.REGISTRADA;
    private Cliente remitente;
    private Cliente destinatario;
    private Sucursal sucursalOrigen;
    private Sucursal sucursalDestino;
    private Vehiculo vehiculo;
    private List<Paquete> paquetes = new ArrayList<>();

    /**
     * Crea la encomienda con su primer paquete (al menos uno es obligatorio), genera el número de guía
     * y la deja en estado REGISTRADA. Se enlaza con remitente, destinatario y ambas sucursales.
     */
    public Encomienda(String descripcion, double valorDeclarado, Cliente remitente, Cliente destinatario,
            Sucursal sucursalOrigen, Sucursal sucursalDestino, String codigoPaquete, double pesoPaquete) {
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción de la encomienda es obligatoria");
        }
        if (valorDeclarado < 0) {
            throw new IllegalArgumentException("El valor declarado no puede ser negativo");
        }
        if (remitente == null) {
            throw new IllegalArgumentException("El cliente remitente debe existir");
        }
        if (destinatario == null) {
            throw new IllegalArgumentException("El cliente destinatario debe existir");
        }
        if (sucursalOrigen == null) {
            throw new IllegalArgumentException("Debe existir una sucursal origen");
        }
        if (sucursalDestino == null) {
            throw new IllegalArgumentException("Debe existir una sucursal destino");
        }
        if (codigoPaquete == null || codigoPaquete.isBlank()) {
            throw new IllegalArgumentException("Debe registrarse al menos un paquete");
        }
        this.descripcion = descripcion;
        this.valorDeclarado = valorDeclarado;
        this.remitente = remitente;
        this.destinatario = destinatario;
        this.sucursalOrigen = sucursalOrigen;
        this.sucursalDestino = sucursalDestino;
        this.fechaRegistro = LocalDate.now();
        this.numeroGuia = String.format("GUIA-%04d", ++contadorGuias);
        agregarPaquete(codigoPaquete, pesoPaquete);
        remitente.getEncomiendasEnviadas().add(this);
        destinatario.getEncomiendasRecibidas().add(this);
        sucursalOrigen.getEncomiendasOrigen().add(this);
        sucursalDestino.getEncomiendasDestino().add(this);
    }

    public String getNumeroGuia() {
        return numeroGuia;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getValorDeclarado() {
        return valorDeclarado;
    }

    public EstadoEncomienda getEstado() {
        return estado;
    }

    public void setEstado(EstadoEncomienda estado) {
        this.estado = estado;
    }

    public Cliente getRemitente() {
        return remitente;
    }

    public Cliente getDestinatario() {
        return destinatario;
    }

    public Sucursal getSucursalOrigen() {
        return sucursalOrigen;
    }

    public Sucursal getSucursalDestino() {
        return sucursalDestino;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public List<Paquete> getPaquetes() {
        return paquetes;
    }

    public void agregarPaquete(String codigo, double pesoKg) {
        paquetes.add(new Paquete(codigo, pesoKg, this));
    }

    /**
     * Suma el peso de todos los paquetes de la encomienda. Requiere al menos un paquete.
     */
    public double calcularPesoTotal() {
        if (paquetes.isEmpty()) {
            throw new IllegalStateException("La encomienda debe tener al menos un paquete");
        }
        double total = 0;
        for (Paquete paquete : paquetes) {
            total += paquete.getPesoKg();
        }
        return total;
    }
}
