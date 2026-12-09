package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Tecnico {

    private static final String NOMBRE_COLECCION = "tecnicos";

    private ObjectId id;
    private String dui;
    private String nombre;
    private boolean activo;

    public Tecnico() {}

    public Tecnico(ObjectId id, String dui, String nombre, boolean activo) {
        this.id = id;
        this.dui = dui;
        this.nombre = nombre;
        this.activo = activo;
    }

    public static List<Tecnico> obtenerActivos() {
        List<Tecnico> tecnicos = new ArrayList<>();
        for (Document d : MongoDBConnection.obtenerColeccion(NOMBRE_COLECCION).find(eq("activo", true))) {
            tecnicos.add(new Tecnico(d.getObjectId("_id"), d.getString("dui"), d.getString("nombre"), d.getBoolean("activo")));
        }
        return tecnicos;
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public String getDui() { return dui; }

    public void setDui(String dui) { this.dui = dui; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public boolean isActivo() { return activo; }

    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return nombre;
    }
}
