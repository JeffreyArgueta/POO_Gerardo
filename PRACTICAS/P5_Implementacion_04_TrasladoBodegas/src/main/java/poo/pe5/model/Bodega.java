package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Bodega {

    private static final String NOMBRE_COLECCION = "bodegas";

    private ObjectId id;
    private String codigo;
    private String nombre;
    private int existencias;

    public Bodega() {}

    public Bodega(ObjectId id, String codigo, String nombre, int existencias) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.existencias = existencias;
    }

    public static Bodega obtenerPorCodigo(String codigo) {
        Document d = MongoDBConnection.obtenerColeccion(NOMBRE_COLECCION).find(eq("codigo", codigo)).first();
        return d == null ? null : new Bodega(d.getObjectId("_id"), d.getString("codigo"), d.getString("nombre"), d.getInteger("existencias"));
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public String getCodigo() { return codigo; }

    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getExistencias() { return existencias; }

    public void setExistencias(int existencias) { this.existencias = existencias; }
}
