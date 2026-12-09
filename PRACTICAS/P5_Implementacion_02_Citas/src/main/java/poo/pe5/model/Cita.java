package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import java.time.LocalDate;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Cita {

    private static final String NOMBRE_COLECCION = "citas";

    private ObjectId id;
    private String paciente;
    private String motivo;
    private String fecha;
    private ObjectId medicoId;

    public Cita() {}

    public Cita(ObjectId id, String paciente, String motivo, String fecha, ObjectId medicoId) {
        this.id = id;
        this.paciente = paciente;
        this.motivo = motivo;
        this.fecha = fecha;
        this.medicoId = medicoId;
    }

    public void guardar() {
        if (medicoId == null) {
            throw new IllegalStateException("La cita debe tener un médico asignado.");
        }
        if (LocalDate.parse(fecha).isBefore(LocalDate.now())) {
            throw new IllegalStateException("La fecha de la cita no puede ser anterior a hoy.");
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
        return new Document("paciente", paciente)
                .append("motivo", motivo)
                .append("fecha", fecha)
                .append("medicoId", medicoId);
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public String getPaciente() { return paciente; }

    public void setPaciente(String paciente) { this.paciente = paciente; }

    public String getMotivo() { return motivo; }

    public void setMotivo(String motivo) { this.motivo = motivo; }

    public String getFecha() { return fecha; }

    public void setFecha(String fecha) { this.fecha = fecha; }

    public ObjectId getMedicoId() { return medicoId; }

    public void setMedicoId(ObjectId medicoId) { this.medicoId = medicoId; }
}
