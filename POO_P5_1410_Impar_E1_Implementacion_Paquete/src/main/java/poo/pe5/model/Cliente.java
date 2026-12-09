package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Cliente {

    private static final String NOMBRE_COLECCION = "clientes";

    private ObjectId id;
    private String codigo;
    private String nombre;

    public Cliente() {}

    public Cliente(ObjectId id, String codigo, String nombre) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public static Cliente obtenerPorCodigo(String codigo) {
        Document d = MongoDBConnection.obtenerColeccion(NOMBRE_COLECCION).find(eq("codigo", codigo)).first();
        return d == null ? null : new Cliente(d.getObjectId("_id"), d.getString("codigo"), d.getString("nombre"));
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public String getCodigo() { return codigo; }

    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }
}
