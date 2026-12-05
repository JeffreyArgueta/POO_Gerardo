package poo.restaurante;

public class MainRestaurante {

    public static void main(String[] args) {
        // Crea los cuatro platos
        PlatoFrio ensalada = new PlatoFrio("Ensalada César", 120);
        PlatoFrio ceviche = new PlatoFrio("Ceviche", 180);
        PlatoCaliente milanesa = new PlatoCaliente("Milanesa", 250);
        PlatoCaliente pasta = new PlatoCaliente("Pasta Alfredo", 220);

        System.out.println("=== calcularPrecioFinal ===");
        // calcularPrecioFinal de "Ensalada César"
        System.out.println("Ensalada César (frio): " + ensalada.calcularPrecioFinal());
        // calcularPrecioFinal de "Milanesa" (sin extras)
        System.out.println("Milanesa (caliente, sin extras): " + milanesa.calcularPrecioFinal());

        System.out.println("\n=== agregarExtra ===");
        // agregarExtra de "Milanesa" para costo extra 30
        milanesa.agregarExtra(30);
        System.out.println("Milanesa tras extra 30: " + milanesa.calcularPrecioFinal());
        // agregarExtra para costo extra -5
        try {
            milanesa.agregarExtra(-5);
            System.out.println("ERROR: Agregar -5 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Agregar -5. Excepción esperada: " + e.getMessage());
        }
        // agregarExtra para costo extra 10
        try {
            milanesa.agregarExtra(10);
            System.out.println("ERROR: Agregar 10 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Agregar 10. Excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== pedido y polimorfismo ===");
        // Crea el Pedido y agrega los cuatro platos
        Pedido pedido = new Pedido("María López");
        pedido.agregarPlato(ensalada);
        pedido.agregarPlato(ceviche);
        pedido.agregarPlato(milanesa);
        pedido.agregarPlato(pasta);
        // agregarPlato con null
        try {
            pedido.agregarPlato(null);
            System.out.println("ERROR: Agregar null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Agregar null. Excepción esperada: " + e.getMessage());
        }
        // Imprime la información del pedido
        System.out.println("Pedido: " + pedido);
        // Recorre los platos
        System.out.println("--- Platos del pedido ---");
        for (Plato plato : pedido.getPlatos()) {
            System.out.println(plato + " | Precio final: " + plato.calcularPrecioFinal());
        }
        // calcularTotal
        System.out.println("Total del pedido: " + pedido.calcularTotal());
    }
}
