package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Traslado {

    private static final String NOMBRE_COLECCION = "traslados";
    private static final double COSTO_FLETE_POR_UNIDAD = 0.15;

    private ObjectId id;
    private ObjectId bodegaOrigenId;
    private ObjectId bodegaDestinoId;
    private int cantidad;
    private double costoFlete;

    public Traslado() {}

    public Traslado(ObjectId id, ObjectId bodegaOrigenId, ObjectId bodegaDestinoId, int cantidad, double costoFlete) {
        this.id = id;
        this.bodegaOrigenId = bodegaOrigenId;
        this.bodegaDestinoId = bodegaDestinoId;
        this.cantidad = cantidad;
        this.costoFlete = costoFlete;
    }

    /** costoFlete = cantidad * 0.15 */
    public static double calcularCostoFlete(int cantidad) {
        return cantidad * COSTO_FLETE_POR_UNIDAD;
    }

    public void guardar(Bodega origen) {
        if (origen == null || bodegaDestinoId == null) {
            throw new IllegalStateException("El traslado debe tener bodega origen y bodega destino.");
        }
        if (origen.getId().equals(bodegaDestinoId)) {
            throw new IllegalStateException("No se puede seleccionar la misma bodega.");
        }
        if (cantidad <= 0) {
            throw new IllegalStateException("La cantidad debe ser mayor que 0.");
        }
        if (cantidad > origen.getExistencias()) {
            throw new IllegalStateException("La cantidad supera las existencias de la bodega de origen.");
        }
        bodegaOrigenId = origen.getId();
        costoFlete = calcularCostoFlete(cantidad);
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
        return new Document("bodegaOrigenId", bodegaOrigenId)
                .append("bodegaDestinoId", bodegaDestinoId)
                .append("cantidad", cantidad)
                .append("costoFlete", costoFlete);
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public ObjectId getBodegaOrigenId() { return bodegaOrigenId; }

    public void setBodegaOrigenId(ObjectId bodegaOrigenId) { this.bodegaOrigenId = bodegaOrigenId; }

    public ObjectId getBodegaDestinoId() { return bodegaDestinoId; }

    public void setBodegaDestinoId(ObjectId bodegaDestinoId) { this.bodegaDestinoId = bodegaDestinoId; }

    public int getCantidad() { return cantidad; }

    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getCostoFlete() { return costoFlete; }

    public void setCostoFlete(double costoFlete) { this.costoFlete = costoFlete; }
}
