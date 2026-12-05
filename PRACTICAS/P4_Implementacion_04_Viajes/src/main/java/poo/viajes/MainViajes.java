package poo.viajes;

public class MainViajes {

    public static void main(String[] args) {
        // Crea los cuatro boletos
        BoletoBus santaAna = new BoletoBus("Santa Ana", 5);
        BoletoBus sanMiguel = new BoletoBus("San Miguel", 8);
        BoletoAvion miami = new BoletoAvion("Miami", 300);
        BoletoAvion guatemala = new BoletoAvion("Guatemala", 120);

        System.out.println("=== calcularPrecioFinal ===");
        // calcularPrecioFinal del bus a "Santa Ana"
        System.out.println("Bus a Santa Ana: " + santaAna.calcularPrecioFinal());
        // calcularPrecioFinal del avión a "Miami" (sin seguro)
        System.out.println("Avión a Miami (sin seguro): " + miami.calcularPrecioFinal());

        System.out.println("\n=== contratarSeguro ===");
        // contratarSeguro del avión a "Miami" para costo 25
        miami.contratarSeguro(25);
        System.out.println("Avión a Miami tras seguro 25: " + miami.calcularPrecioFinal());
        // contratarSeguro para costo -5
        try {
            miami.contratarSeguro(-5);
            System.out.println("ERROR: Contratar -5 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Contratar -5. Excepción esperada: " + e.getMessage());
        }
        // contratarSeguro para costo 10
        try {
            miami.contratarSeguro(10);
            System.out.println("ERROR: Contratar 10 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Contratar 10. Excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== itinerario y polimorfismo ===");
        // Crea el Itinerario y agrega los cuatro boletos
        Itinerario itinerario = new Itinerario("Sofía Reyes");
        itinerario.agregarBoleto(santaAna);
        itinerario.agregarBoleto(sanMiguel);
        itinerario.agregarBoleto(miami);
        itinerario.agregarBoleto(guatemala);
        // agregarBoleto con null
        try {
            itinerario.agregarBoleto(null);
            System.out.println("ERROR: Agregar null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Agregar null. Excepción esperada: " + e.getMessage());
        }
        // Imprime la información del itinerario
        System.out.println("Itinerario: " + itinerario);
        // Recorre los boletos
        System.out.println("--- Boletos del itinerario ---");
        for (Boleto boleto : itinerario.getBoletos()) {
            System.out.println(boleto + " | Precio final: " + boleto.calcularPrecioFinal());
        }
        // calcularTotal
        System.out.println("Total del itinerario: " + itinerario.calcularTotal());
    }
}
