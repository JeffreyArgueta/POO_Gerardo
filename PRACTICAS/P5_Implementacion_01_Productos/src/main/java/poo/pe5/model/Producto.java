package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Producto {

    private static final String NOMBRE_COLECCION = "productos";
    private static final double IVA = 1.13;

    private ObjectId id;
    private String nombre;
    private double precio;
    private String descripcion;
    private ObjectId categoriaId;

    public Producto() {}

    public Producto(ObjectId id, String nombre, double precio, String descripcion, ObjectId categoriaId) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.categoriaId = categoriaId;
    }

    /** precioIva = precio * 1.13 */
    public static double calcularPrecioIva(double precio) {
        return precio * IVA;
    }

    public void guardar() {
        if (categoriaId == null) {
            throw new IllegalStateException("El producto debe tener una categoría asignada.");
        }
        if (precio <= 0) {
            throw new IllegalStateException("El precio debe ser mayor que 0.");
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
        return new Document("nombre", nombre)
                .append("precio", precio)
                .append("descripcion", descripcion)
                .append("categoriaId", categoriaId);
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }

    public void setPrecio(double precio) { this.precio = precio; }

    public String getDescripcion() { return descripcion; }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public ObjectId getCategoriaId() { return categoriaId; }

    public void setCategoriaId(ObjectId categoriaId) { this.categoriaId = categoriaId; }
}
