package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Medico {

    private static final String NOMBRE_COLECCION = "medicos";

    private ObjectId id;
    private String nombre;
    private String especialidad;
    private boolean disponible;

    public Medico() {}

    public Medico(ObjectId id, String nombre, String especialidad, boolean disponible) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.disponible = disponible;
    }

    public static List<Medico> obtenerDisponibles() {
        List<Medico> medicos = new ArrayList<>();
        for (Document d : MongoDBConnection.obtenerColeccion(NOMBRE_COLECCION).find(eq("disponible", true))) {
            medicos.add(new Medico(d.getObjectId("_id"), d.getString("nombre"), d.getString("especialidad"), d.getBoolean("disponible")));
        }
        return medicos;
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecialidad() { return especialidad; }

    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public boolean isDisponible() { return disponible; }

    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return nombre + " - " + especialidad;
    }
}
