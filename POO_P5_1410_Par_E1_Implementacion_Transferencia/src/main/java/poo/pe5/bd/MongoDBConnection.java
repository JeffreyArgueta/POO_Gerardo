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
        var cuentas = db.getCollection("cuentas");
        if (cuentas.countDocuments() == 0) {
            List<Document> docs = Arrays.asList(
                    new Document("codigo", "CTA-001").append("titular", "María González").append("saldo", 1500.0),
                    new Document("codigo", "CTA-002").append("titular", "Juan Pérez").append("saldo", 2300.0),
                    new Document("codigo", "CTA-003").append("titular", "Ana Ramírez").append("saldo", 800.0));
            cuentas.insertMany(docs);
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
