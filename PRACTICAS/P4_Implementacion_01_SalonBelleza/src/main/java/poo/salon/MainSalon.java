package poo.salon;

public class MainSalon {

    public static void main(String[] args) {
        // Crea un objeto Cliente
        Cliente cliente = new Cliente("Lucía");
        // Crea CORTE1 y CORTE2 (45 minutos, precio base 10)
        Corte corte1 = new Corte(45, "CORTE1", 10);
        Corte corte2 = new Corte(45, "CORTE2", 10);
        // Crea TINT1 (sin producto) y TINT2 (con producto), precio base 40
        Tintura tint1 = new Tintura(false, "TINT1", 40);
        Tintura tint2 = new Tintura(true, "TINT2", 40);

        // registrarCita de CORTE1 con precio 12
        corte1.registrarCita(cliente, 12);
        System.out.println("CORTE1 registrado con precio 12");

        // registrarCita de CORTE2 con null como cliente y precio 15
        try {
            corte2.registrarCita(null, 15);
            System.out.println("ERROR: CORTE2 cliente null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK CORTE2 cliente null -> excepción esperada: " + e.getMessage());
        }

        // registrarCita de CORTE2 con precio -5
        try {
            corte2.registrarCita(cliente, -5);
            System.out.println("ERROR: CORTE2 precio -5 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK CORTE2 precio -5 -> excepción esperada: " + e.getMessage());
        }

        // registrarCita de CORTE2 con precio 15
        corte2.registrarCita(cliente, 15);
        System.out.println("CORTE2 registrado con precio 15");

        // registrarTintura de TINT1 con precioServicio = 35 y precioProducto = 20
        tint1.registrarTintura(cliente, 35, 20);
        System.out.println("TINT1 registrado con servicio 35 y producto 20 (sin producto -> precio = 35)");

        // registrarTintura de TINT2 con null como cliente
        try {
            tint2.registrarTintura(null, 30, 20);
            System.out.println("ERROR: TINT2 cliente null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK TINT2 cliente null -> excepción esperada: " + e.getMessage());
        }

        // registrarTintura de TINT2 con precioProducto = -1
        try {
            tint2.registrarTintura(cliente, 30, -1);
            System.out.println("ERROR: TINT2 producto -1 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("OK TINT2 producto -1 -> excepción esperada: " + e.getMessage());
        }

        // registrarTintura de TINT2 con precioServicio = 50 y precioProducto = 30
        tint2.registrarTintura(cliente, 50, 30);
        System.out.println("TINT2 registrado con servicio 50 y producto 30 (precio = 50*0.65 + 30*0.35)");

        // Recorre las citas del cliente
        System.out.println("\n=== RECORRIDO DE CITAS DEL CLIENTE ===");
        System.out.println("Cliente: " + cliente.getNombre() + " | Cantidad de citas: " + cliente.getCitas().size());
        for (Cita cita : cliente.getCitas()) {
            System.out.println("Servicio: " + cita.getServicio() + " | Precio obtenido: " + cita.getPrecio());
        }
    }
}
