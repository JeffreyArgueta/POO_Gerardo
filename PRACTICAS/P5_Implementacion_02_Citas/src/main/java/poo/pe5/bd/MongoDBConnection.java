package poo.pe5.bd;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.util.Arrays;
import java.util.List;
import org.bson.Document;

public class MongoDBConnection {

    private static final String URI = "mongodb://localhost:27017";
    private static final String DB_NAME = "RI25001";

    private static MongoClient client;
    private static MongoDatabase database;
    private static boolean initialized = false;

    public static synchronized MongoDatabase getDatabase() {
        if (client == null) {
            client = MongoClients.create(URI);
            database = client.getDatabase(DB_NAME);
        }

        if (!initialized) {
            initializeCollections(database);
            initialized = true;
        }

        return database;
    }

    private static void initializeCollections(MongoDatabase db) {
        var collection = db.getCollection("medicos");
        if (collection.countDocuments() == 0) {
            List<Document> medicos = Arrays.asList(
                    new Document("nombre", "Dra. Elena Rivas").append("especialidad", "Pediatría").append("disponible", true),
                    new Document("nombre", "Dr. Mario Guevara").append("especialidad", "Cardiología").append("disponible", true),
                    new Document("nombre", "Dra. Sofía Campos").append("especialidad", "Dermatología").append("disponible", false));
            collection.insertMany(medicos);
        }
    }

    public static MongoCollection<Document> obtenerColeccion(String coleccion) {
        return getDatabase().getCollection(coleccion);
    }

    public static synchronized void close() {
        if (client != null) {
            client.close();
            client = null;
            database = null;
            initialized = false;
        }
    }
}
