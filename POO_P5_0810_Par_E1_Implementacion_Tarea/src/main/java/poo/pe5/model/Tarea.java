package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Tarea {

    private static final String NOMBRE_COLECCION = "tareas";

    private ObjectId id;
    private String nombre;
    private String descripcion;
    private ObjectId tecnicoId;

    public Tarea() {}

    public Tarea(ObjectId id, String nombre, String descripcion, ObjectId tecnicoId) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tecnicoId = tecnicoId;
    }

    public void guardar() {
        if (tecnicoId == null) {
            throw new IllegalStateException("La tarea debe tener un técnico asignado.");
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
                .append("descripcion", descripcion)
                .append("tecnicoId", tecnicoId);
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public ObjectId getTecnicoId() { return tecnicoId; }

    public void setTecnicoId(ObjectId tecnicoId) { this.tecnicoId = tecnicoId; }
}
