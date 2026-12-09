package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Paquete {

    private static final String NOMBRE_COLECCION = "paquetes";
    private static final double COSTO_POR_LIBRA = 5.75;

    private ObjectId id;
    private double pesoLibras;
    private double costo;
    private ObjectId clienteEnviaId;
    private ObjectId clienteRecibeId;

    public Paquete() {}

    public Paquete(ObjectId id, double pesoLibras, double costo, ObjectId clienteEnviaId, ObjectId clienteRecibeId) {
        this.id = id;
        this.pesoLibras = pesoLibras;
        this.costo = costo;
        this.clienteEnviaId = clienteEnviaId;
        this.clienteRecibeId = clienteRecibeId;
    }

    /** costo = peso * 5.75 */
    public static double calcularCosto(double pesoLibras) {
        return pesoLibras * COSTO_POR_LIBRA;
    }

    public void guardar() {
        if (clienteEnviaId == null || clienteRecibeId == null) {
            throw new IllegalStateException("El paquete debe tener cliente que envía y cliente que recibe.");
        }
        if (clienteEnviaId.equals(clienteRecibeId)) {
            throw new IllegalStateException("No se puede seleccionar el mismo cliente.");
        }
        if (pesoLibras <= 0) {
            throw new IllegalStateException("El peso debe ser mayor que 0.");
        }
        costo = calcularCosto(pesoLibras);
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
        return new Document("pesoLibras", pesoLibras)
                .append("costo", costo)
                .append("clienteEnviaId", clienteEnviaId)
                .append("clienteRecibeId", clienteRecibeId);
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public double getPesoLibras() { return pesoLibras; }

    public void setPesoLibras(double pesoLibras) { this.pesoLibras = pesoLibras; }

    public double getCosto() { return costo; }

    public void setCosto(double costo) { this.costo = costo; }

    public ObjectId getClienteEnviaId() { return clienteEnviaId; }

    public void setClienteEnviaId(ObjectId clienteEnviaId) { this.clienteEnviaId = clienteEnviaId; }

    public ObjectId getClienteRecibeId() { return clienteRecibeId; }

    public void setClienteRecibeId(ObjectId clienteRecibeId) { this.clienteRecibeId = clienteRecibeId; }
}
