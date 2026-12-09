package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Alquiler {

    private static final String NOMBRE_COLECCION = "alquileres";
    private static final int DIAS_PARA_DESCUENTO = 7;
    private static final double PORCENTAJE_DESCUENTO = 0.10;

    private ObjectId id;
    private ObjectId clienteId;
    private ObjectId vehiculoId;
    private int dias;
    private double total;

    public Alquiler() {}

    public Alquiler(ObjectId id, ObjectId clienteId, ObjectId vehiculoId, int dias, double total) {
        this.id = id;
        this.clienteId = clienteId;
        this.vehiculoId = vehiculoId;
        this.dias = dias;
        this.total = total;
    }

    /** total = dias * tarifa; con más de 7 días se descuenta 10 %. */
    public static double calcularTotal(int dias, double tarifaDiaria) {
        double total = dias * tarifaDiaria;
        return dias > DIAS_PARA_DESCUENTO ? total * (1 - PORCENTAJE_DESCUENTO) : total;
    }

    public void guardar() {
        if (clienteId == null || vehiculoId == null) {
            throw new IllegalStateException("El alquiler debe tener cliente y vehículo.");
        }
        if (dias <= 0) {
            throw new IllegalStateException("Los días deben ser mayores que 0.");
        }
        MongoCollection<Document> col = MongoDBConnection.obtenerColeccion(NOMBRE_COLECCION);
        Document doc = toDocument();
        if (id == null) {
            col.insertOne(doc);
            id = doc.getObjectId("_id");
        } else {
            col.replaceOne(eq("_id", id), doc);
        }
    }

    private Document toDocument() {
        return new Document("clienteId", clienteId)
                .append("vehiculoId", vehiculoId)
                .append("dias", dias)
                .append("total", total);
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public ObjectId getClienteId() { return clienteId; }

    public void setClienteId(ObjectId clienteId) { this.clienteId = clienteId; }

    public ObjectId getVehiculoId() { return vehiculoId; }

    public void setVehiculoId(ObjectId vehiculoId) { this.vehiculoId = vehiculoId; }

    public int getDias() { return dias; }

    public void setDias(int dias) { this.dias = dias; }

    public double getTotal() { return total; }

    public void setTotal(double total) { this.total = total; }
}
