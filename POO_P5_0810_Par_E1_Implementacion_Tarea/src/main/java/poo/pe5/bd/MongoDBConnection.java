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
        var collection = db.getCollection("tecnicos");
        if (collection.countDocuments() == 0) {
            List<Document> tecnicos = Arrays.asList(
                    new Document("dui", "01234567-8").append("nombre", "Carlos Martínez").append("activo", true),
                    new Document("dui", "02345678-9").append("nombre", "Ana López").append("activo", true),
                    new Document("dui", "03456789-0").append("nombre", "Luis Ramírez").append("activo", false));
            collection.insertMany(tecnicos);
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
