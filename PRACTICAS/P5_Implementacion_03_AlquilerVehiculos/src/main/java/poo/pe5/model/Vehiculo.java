package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Vehiculo {

    private static final String NOMBRE_COLECCION = "vehiculos";

    private ObjectId id;
    private String placa;
    private String modelo;
    private double tarifaDiaria;
    private boolean disponible;

    public Vehiculo() {}

    public Vehiculo(ObjectId id, String placa, String modelo, double tarifaDiaria, boolean disponible) {
        this.id = id;
        this.placa = placa;
        this.modelo = modelo;
        this.tarifaDiaria = tarifaDiaria;
        this.disponible = disponible;
    }

    public static Vehiculo obtenerPorPlaca(String placa) {
        Document d = MongoDBConnection.obtenerColeccion(NOMBRE_COLECCION).find(eq("placa", placa)).first();
        return d == null ? null : new Vehiculo(d.getObjectId("_id"), d.getString("placa"), d.getString("modelo"),
                d.getDouble("tarifaDiaria"), d.getBoolean("disponible"));
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public String getPlaca() { return placa; }

    public void setPlaca(String placa) { this.placa = placa; }

    public String getModelo() { return modelo; }

    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getTarifaDiaria() { return tarifaDiaria; }

    public void setTarifaDiaria(double tarifaDiaria) { this.tarifaDiaria = tarifaDiaria; }

    public boolean isDisponible() { return disponible; }

    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}
