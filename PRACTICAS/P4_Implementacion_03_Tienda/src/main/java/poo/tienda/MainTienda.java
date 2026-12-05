package poo.tienda;

public class MainTienda {

    public static void main(String[] args) {
        // Crea los cuatro productos
        ProductoPerecedero leche = new ProductoPerecedero("Leche", 3, 2);
        ProductoPerecedero yogurt = new ProductoPerecedero("Yogurt", 2, 6);
        ProductoElectronico audifonos = new ProductoElectronico("Audífonos", 80);
        ProductoElectronico teclado = new ProductoElectronico("Teclado", 50);

        System.out.println("=== calcularPrecioFinal ===");
        // calcularPrecioFinal de "Leche"
        System.out.println("Leche (perecedero, 2 días): " + leche.calcularPrecioFinal());
        // calcularPrecioFinal de "Audífonos" (sin descuento)
        System.out.println("Audífonos (electrónico, sin descuento): " + audifonos.calcularPrecioFinal());

        System.out.println("\n=== aplicarDescuento ===");
        // aplicarDescuento de "Audífonos" para 20
        audifonos.aplicarDescuento(20);
        System.out.println("Audífonos tras descuento 20: " + audifonos.calcularPrecioFinal());
        // aplicarDescuento para 3
        try {
            audifonos.aplicarDescuento(3);
            System.out.println("ERROR: Descuento 3 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Descuento 3. Excepción esperada: " + e.getMessage());
        }
        // aplicarDescuento para 10
        try {
            audifonos.aplicarDescuento(10);
            System.out.println("ERROR: Descuento 10 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Descuento 10. Excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== carrito y polimorfismo ===");
        // Crea el Carrito y agrega los cuatro productos
        Carrito carrito = new Carrito("Carlos Ruiz");
        carrito.agregarProducto(leche);
        carrito.agregarProducto(yogurt);
        carrito.agregarProducto(audifonos);
        carrito.agregarProducto(teclado);
        // agregarProducto con null
        try {
            carrito.agregarProducto(null);
            System.out.println("ERROR: Agregar null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Agregar null. Excepción esperada: " + e.getMessage());
        }
        // Imprime la información del carrito
        System.out.println("Carrito: " + carrito);
        // Recorre los productos
        System.out.println("--- Productos del carrito ---");
        for (Producto producto : carrito.getProductos()) {
            System.out.println(producto + " | Precio final: " + producto.calcularPrecioFinal());
        }
        // calcularTotal
        System.out.println("Total del carrito: " + carrito.calcularTotal());
    }
}
