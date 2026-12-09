package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Cliente {

    private static final String NOMBRE_COLECCION = "clientes";

    private ObjectId id;
    private String dui;
    private String nombre;

    public Cliente() {}

    public Cliente(ObjectId id, String dui, String nombre) {
        this.id = id;
        this.dui = dui;
        this.nombre = nombre;
    }

    public static Cliente obtenerPorDui(String dui) {
        Document d = MongoDBConnection.obtenerColeccion(NOMBRE_COLECCION).find(eq("dui", dui)).first();
        return d == null ? null : new Cliente(d.getObjectId("_id"), d.getString("dui"), d.getString("nombre"));
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public String getDui() { return dui; }

    public void setDui(String dui) { this.dui = dui; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }
}
