package poo.pe5.model;

import static com.mongodb.client.model.Filters.eq;
import org.bson.Document;
import org.bson.types.ObjectId;
import poo.pe5.bd.MongoDBConnection;

public class Cuenta {

    private static final String NOMBRE_COLECCION = "cuentas";

    private ObjectId id;
    private String codigo;
    private String nombre;
    private double saldo;

    public Cuenta() {}

    public Cuenta(ObjectId id, String codigo, String nombre, double saldo) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.saldo = saldo;
    }

    /** En la colección el titular se guarda en el campo "titular"; en el modelo es "nombre". */
    public static Cuenta obtenerPorCodigo(String codigo) {
        Document d = MongoDBConnection.obtenerColeccion(NOMBRE_COLECCION).find(eq("codigo", codigo)).first();
        return d == null ? null
                : new Cuenta(d.getObjectId("_id"), d.getString("codigo"), d.getString("titular"), d.getDouble("saldo"));
    }

    public ObjectId getId() { return id; }

    public void setId(ObjectId id) { this.id = id; }

    public String getCodigo() { return codigo; }

    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getSaldo() { return saldo; }

    public void setSaldo(double saldo) { this.saldo = saldo; }
}
