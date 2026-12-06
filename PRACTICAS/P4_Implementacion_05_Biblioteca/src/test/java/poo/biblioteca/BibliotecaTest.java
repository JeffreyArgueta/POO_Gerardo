package poo.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BibliotecaTest {

    private Libro libro;
    private Revista revista;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        libro = new Libro("El Principito", 2);
        revista = new Revista("Time", 10, 150);
        usuario = new Usuario("Ana Pérez");
    }

    // 1. Instanciación

    @Test
    @DisplayName("Los materiales se crean con sus valores y sin días extra")
    void materialesInstanciados() {
        assertEquals("El Principito", libro.getTitulo());
        assertEquals(2, libro.getCostoBase(), 0.001);
        assertEquals(0, libro.getDiasExtra());
        assertEquals(150, revista.getNumeroEdicion());
    }

    @Test
    @DisplayName("Usuario se crea con lista de materiales vacía")
    void usuarioInstanciado() {
        assertEquals("Ana Pérez", usuario.getNombre());
        assertTrue(usuario.getMateriales().isEmpty());
        assertEquals(0, usuario.calcularTotal(), 0.001);
    }

    // 2. Herencia y polimorfismo

    @Test
    @DisplayName("Los materiales heredan de Material, Libro es Renovable y toString incluye datos propios")
    void herenciaYToString() {
        assertInstanceOf(Material.class, libro);
        assertInstanceOf(Material.class, revista);
        assertInstanceOf(Renovable.class, libro);
        assertEquals("Titulo: El Principito, Costo base: 2.0, Dias extra: 0", libro.toString());
        assertEquals("Titulo: Time, Costo base: 10.0, Edicion: 150", revista.toString());
    }

    // 3. Operaciones principales

    @Test
    @DisplayName("Revista antigua (< 100) tiene 20% de descuento; desde 100 no")
    void costoRevista() {
        assertEquals(10, revista.calcularCostoFinal(), 0.001);
        revista.setNumeroEdicion(99);
        assertEquals(8, revista.calcularCostoFinal(), 0.001);
        revista.setNumeroEdicion(100);
        assertEquals(10, revista.calcularCostoFinal(), 0.001);
    }

    @Test
    @DisplayName("Libro suma el cargo por día extra tras renovar")
    void costoLibro() {
        assertEquals(2, libro.calcularCostoFinal(), 0.001);
        libro.renovar(4);
        assertEquals(4, libro.calcularCostoFinal(), 0.001);
    }

    @Test
    @DisplayName("calcularTotal suma el costo final de los materiales")
    void total() {
        libro.renovar(2);
        usuario.agregarMaterial(libro);
        usuario.agregarMaterial(revista);
        assertEquals(13, usuario.calcularTotal(), 0.001);
        assertEquals("Nombre: Ana Pérez, Cantidad de materiales: 2", usuario.toString());
    }

    // 4. Validaciones

    @Test
    @DisplayName("agregarMaterial con null lanza excepción y no modifica la lista")
    void agregarMaterialNull() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> usuario.agregarMaterial(null));
        assertEquals("El material no existe", e.getMessage());
        assertTrue(usuario.getMateriales().isEmpty());
    }

    @Test
    @DisplayName("renovar rechaza días fuera de 1..7 y una segunda renovación")
    void renovarInvalido() {
        assertThrows(IllegalArgumentException.class, () -> libro.renovar(0));
        assertThrows(IllegalArgumentException.class, () -> libro.renovar(8));
        assertEquals(0, libro.getDiasExtra());
        libro.renovar(1);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> libro.renovar(3));
        assertEquals("No se puede renovar el libro", e.getMessage());
        assertEquals(1, libro.getDiasExtra());
    }

    // 5. Relaciones

    @Test
    @DisplayName("El material agregado aparece en la lista del usuario")
    void relacionUsuarioMaterial() {
        usuario.agregarMaterial(revista);
        assertTrue(usuario.getMateriales().contains(revista));
    }
}
