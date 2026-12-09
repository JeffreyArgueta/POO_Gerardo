package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Transferencia {

    private static final String NOMBRE_COLECCION = "transferencias";
    private static final double PORCENTAJE_COMISION = 0.02;

    private ObjectId id;
    private ObjectId cuentaOrigenId;
    private ObjectId cuentaDestinoId;
    private double monto;
    private double comision;

    public Transferencia() {}

    public Transferencia(ObjectId id, ObjectId cuentaOrigenId, ObjectId cuentaDestinoId, double monto, double comision) {
        this.id = id;
        this.cuentaOrigenId = cuentaOrigenId;
        this.cuentaDestinoId = cuentaDestinoId;
        this.monto = monto;
        this.comision = comision;
    }

    /** comision = monto * 0.02 */
    public static double calcularComision(double monto) {
        return monto * PORCENTAJE_COMISION;
    }

    public void guardar() {
        if (cuentaOrigenId == null || cuentaDestinoId == null) {
            throw new IllegalStateException("La transferencia debe tener cuenta origen y cuenta destino.");
        }
        if (cuentaOrigenId.equals(cuentaDestinoId)) {
            throw new IllegalStateException("No se puede seleccionar la misma cuenta.");
        }
        if (monto <= 0) {
            throw new IllegalStateException("El monto debe ser mayor que 0.");
        }
        comision = calcularComision(monto);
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
        return new Document("cuentaOrigenId", cuentaOrigenId)
                .append("cuentaDestinoId", cuentaDestinoId)
                .append("monto", monto)
                .append("comision", comision);
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public ObjectId getCuentaOrigenId() { return cuentaOrigenId; }

    public void setCuentaOrigenId(ObjectId cuentaOrigenId) { this.cuentaOrigenId = cuentaOrigenId; }

    public ObjectId getCuentaDestinoId() { return cuentaDestinoId; }

    public void setCuentaDestinoId(ObjectId cuentaDestinoId) { this.cuentaDestinoId = cuentaDestinoId; }

    public double getMonto() { return monto; }

    public void setMonto(double monto) { this.monto = monto; }

    public double getComision() { return comision; }

    public void setComision(double comision) { this.comision = comision; }
}
