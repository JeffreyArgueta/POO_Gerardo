package poo.taller;

public class ServicioReparacion extends Servicio {

    private final static double RECARGO_IMPORTADO = 0.10;

    private boolean usaRepuestosImportados;

    public ServicioReparacion(boolean usaRepuestosImportados, String nombre, double costoEstimado) {
        super(nombre, costoEstimado);
        this.usaRepuestosImportados = usaRepuestosImportados;
    }

    public boolean isUsaRepuestosImportados() {
        return usaRepuestosImportados;
    }

    public void setUsaRepuestosImportados(boolean usaRepuestosImportados) {
        this.usaRepuestosImportados = usaRepuestosImportados;
    }

    /**
     * Con repuestos importados: manoObra + repuestos * (1 + RECARGO_IMPORTADO).
     * Sin importados: manoObra + repuestos.
     */
    public void registrarReparacion(Vehiculo vehiculo, double manoObra, double repuestos) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no existe");
        }
        if (manoObra < 0 || repuestos < 0) {
            throw new IllegalArgumentException("El costo debe ser mayor o igual a 0");
        }
        double costoTotal = usaRepuestosImportados
                ? manoObra + repuestos * (1 + RECARGO_IMPORTADO)
                : manoObra + repuestos;
        registrarIntervencion(vehiculo, costoTotal);
    }

    @Override
    public String toString() {
        return super.toString() + ", Usa repuestos importados: " + usaRepuestosImportados;
    }
}
