package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Animal {

    private static final String NOMBRE_COLECCION = "animales";

    private ObjectId id;
    private String nombre;
    private String raza;
    private String caracteristicas;
    private ObjectId especieId;

    public Animal() {}

    public Animal(ObjectId id, String nombre, String raza, String caracteristicas, ObjectId especieId) {
        this.id = id;
        this.nombre = nombre;
        this.raza = raza;
        this.caracteristicas = caracteristicas;
        this.especieId = especieId;
    }

    public void guardar() {
        if (especieId == null) {
            throw new IllegalStateException("El animal debe tener una especie asignada.");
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
        return new Document("nombre", nombre)
                .append("raza", raza)
                .append("caracteristicas", caracteristicas)
                .append("especieId", especieId);
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRaza() { return raza; }

    public void setRaza(String raza) { this.raza = raza; }

    public String getCaracteristicas() { return caracteristicas; }

    public void setCaracteristicas(String caracteristicas) { this.caracteristicas = caracteristicas; }

    public ObjectId getEspecieId() { return especieId; }

    public void setEspecieId(ObjectId especieId) { this.especieId = especieId; }
}
