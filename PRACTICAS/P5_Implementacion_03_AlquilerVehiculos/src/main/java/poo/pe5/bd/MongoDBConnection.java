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
        var clientes = db.getCollection("clientes");
        if (clientes.countDocuments() == 0) {
            clientes.insertMany(Arrays.asList(
                    new Document("dui", "01234567-8").append("nombre", "Laura Mejía"),
                    new Document("dui", "02345678-9").append("nombre", "Pedro Alas")));
        }

        var vehiculos = db.getCollection("vehiculos");
        if (vehiculos.countDocuments() == 0) {
            vehiculos.insertMany(Arrays.asList(
                    new Document("placa", "P123-456").append("modelo", "Toyota Yaris")
                            .append("tarifaDiaria", 35.0).append("disponible", true),
                    new Document("placa", "P234-567").append("modelo", "Kia Sportage")
                            .append("tarifaDiaria", 60.0).append("disponible", true),
                    new Document("placa", "P345-678").append("modelo", "Honda Civic")
                            .append("tarifaDiaria", 45.0).append("disponible", false)));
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
