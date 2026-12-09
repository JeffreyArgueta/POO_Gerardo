package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Categoria {

    private static final String NOMBRE_COLECCION = "categorias";

    private ObjectId id;
    private String nombre;
    private boolean activo;

    public Categoria() {}

    public Categoria(ObjectId id, String nombre, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.activo = activo;
    }

    public static List<Categoria> obtenerActivas() {
        List<Categoria> categorias = new ArrayList<>();
        for (Document d : MongoDBConnection.obtenerColeccion(NOMBRE_COLECCION).find(eq("activo", true))) {
            categorias.add(new Categoria(d.getObjectId("_id"), d.getString("nombre"), d.getBoolean("activo")));
        }
        return categorias;
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public boolean isActivo() { return activo; }

    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return nombre;
    }
}
