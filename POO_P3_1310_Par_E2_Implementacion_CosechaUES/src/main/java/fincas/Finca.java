package fincas;

import java.util.ArrayList;
import java.util.List;
import productores.Productor;

public class Finca {

    private final static int MAXIMO_LOTES = 5;
    private final static int LONGITUD_CODIGO = 4;
    private final static String PREFIJO_CODIGO = "L-";

    private String nombre;
    private String municipio;
    private Productor productor;
    private List<Lote> lotes = new ArrayList<>();

    public Finca(String nombre, String municipio, Productor productor) {
        if (nombre == null || nombre.isBlank() || municipio == null || municipio.isBlank()) {
            throw new IllegalArgumentException("El nombre y el municipio de la finca son obligatorios");
        }
        if (productor == null) {
            throw new IllegalArgumentException("La finca debe tener un productor");
        }
        this.nombre = nombre;
        this.municipio = municipio;
        this.productor = productor;
        productor.getFincas().add(this);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public Productor getProductor() {
        return productor;
    }

    public List<Lote> getLotes() {
        return lotes;
    }

    /**
     * Valida menos de 5 lotes y un código de 4 caracteres que empiece con "L-"; luego crea y agrega el lote.
     */
    public boolean agregarLote(String codigo, Variedad variedad, int altitud) {
        if (lotes.size() >= MAXIMO_LOTES) {
            throw new IllegalStateException("La finca ya tiene el máximo de " + MAXIMO_LOTES + " lotes");
        }
        if (codigo == null || codigo.length() != LONGITUD_CODIGO || !codigo.startsWith(PREFIJO_CODIGO)) {
            throw new IllegalArgumentException("El código del lote debe tener 4 caracteres y comenzar con L-");
        }
        lotes.add(new Lote(codigo, variedad, altitud, this));
        return true;
    }
}
