package poo.tienda;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TiendaTest {

    private ProductoPerecedero leche;
    private ProductoElectronico electronico;
    private Carrito carrito;

    @BeforeEach
    void setUp() {
        leche = new ProductoPerecedero("Leche", 3, 2);
        electronico = new ProductoElectronico("Audífonos", 100);
        carrito = new Carrito("Carlos Ruiz");
    }

    // 1. Instanciación

    @Test
    @DisplayName("Los productos se crean con sus valores y sin descuento")
    void productosInstanciados() {
        assertEquals("Leche", leche.getNombre());
        assertEquals(2, leche.getDiasParaVencer());
        assertEquals(0, electronico.getDescuento());
    }

    @Test
    @DisplayName("Carrito se crea con lista de productos vacía")
    void carritoInstanciado() {
        assertEquals("Carlos Ruiz", carrito.getCliente());
        assertTrue(carrito.getProductos().isEmpty());
    }

    // 2. Herencia y polimorfismo

    @Test
    @DisplayName("Los productos heredan de Producto, ProductoElectronico es Descontable y toString incluye datos propios")
    void herenciaYToString() {
        assertInstanceOf(Producto.class, leche);
        assertInstanceOf(Producto.class, electronico);
        assertInstanceOf(Descontable.class, electronico);
        assertEquals("Nombre: Leche, Precio base: 3.0, Dias para vencer: 2", leche.toString());
        assertEquals("Nombre: Audífonos, Precio base: 100.0, Descuento: 0%", electronico.toString());
    }

    // 3. Operaciones principales

    @Test
    @DisplayName("Perecedero con 3 días o menos tiene 30% de rebaja; con más días cuesta el precio base")
    void precioPerecedero() {
        assertEquals(2.1, leche.calcularPrecioFinal(), 0.001);
        leche.setDiasParaVencer(3);
        assertEquals(2.1, leche.calcularPrecioFinal(), 0.001);
        leche.setDiasParaVencer(4);
        assertEquals(3, leche.calcularPrecioFinal(), 0.001);
    }

    @Test
    @DisplayName("Electrónico suma 13% de IVA y luego aplica el descuento")
    void precioElectronico() {
        assertEquals(113, electronico.calcularPrecioFinal(), 0.001);
        electronico.aplicarDescuento(20);
        assertEquals(90.4, electronico.calcularPrecioFinal(), 0.001);
    }

    @Test
    @DisplayName("calcularTotal suma el precio final de los productos")
    void total() {
        carrito.agregarProducto(leche);
        carrito.agregarProducto(electronico);
        assertEquals(115.1, carrito.calcularTotal(), 0.001);
        assertEquals("Cliente: Carlos Ruiz, Cantidad de productos: 2", carrito.toString());
    }

    // 4. Validaciones

    @Test
    @DisplayName("agregarProducto con null lanza excepción y no modifica la lista")
    void agregarProductoNull() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> carrito.agregarProducto(null));
        assertEquals("El producto no existe", e.getMessage());
        assertTrue(carrito.getProductos().isEmpty());
    }

    @Test
    @DisplayName("aplicarDescuento rechaza porcentajes fuera de 5..50 y un segundo descuento")
    void aplicarDescuentoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> electronico.aplicarDescuento(4));
        assertThrows(IllegalArgumentException.class, () -> electronico.aplicarDescuento(51));
        assertEquals(0, electronico.getDescuento());
        electronico.aplicarDescuento(5);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> electronico.aplicarDescuento(10));
        assertEquals("No se puede aplicar el descuento", e.getMessage());
        assertEquals(5, electronico.getDescuento());
    }

    // 5. Relaciones

    @Test
    @DisplayName("El producto agregado aparece en la lista del carrito")
    void relacionCarritoProducto() {
        carrito.agregarProducto(leche);
        assertTrue(carrito.getProductos().contains(leche));
    }
}
