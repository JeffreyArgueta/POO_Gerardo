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
        var bodegas = db.getCollection("bodegas");
        if (bodegas.countDocuments() == 0) {
            List<Document> docs = Arrays.asList(
                    new Document("codigo", "BOD-001").append("nombre", "Bodega Central").append("existencias", 500),
                    new Document("codigo", "BOD-002").append("nombre", "Bodega Norte").append("existencias", 120),
                    new Document("codigo", "BOD-003").append("nombre", "Bodega Sur").append("existencias", 0));
            bodegas.insertMany(docs);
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
