package poo.biblioteca;

public class MainBiblioteca {

    public static void main(String[] args) {
        // Crea los cuatro materiales
        Libro cien = new Libro("Cien años de soledad", 2);
        Libro principito = new Libro("El Principito", 1.5);
        Revista natGeo = new Revista("National Geographic", 1, 85);
        Revista time = new Revista("Time", 1.2, 150);

        System.out.println("=== calcularCostoFinal ===");
        // calcularCostoFinal de "National Geographic"
        System.out.println("National Geographic (revista, edición 85): " + natGeo.calcularCostoFinal());
        // calcularCostoFinal de "Cien años de soledad" (sin días extra)
        System.out.println("Cien años de soledad (libro, sin días extra): " + cien.calcularCostoFinal());

        System.out.println("\n=== renovar ===");
        // renovar "Cien años de soledad" para 2 días
        cien.renovar(2);
        System.out.println("Cien años de soledad tras renovar 2 días: " + cien.calcularCostoFinal());
        // renovar para 0 días
        try {
            cien.renovar(0);
            System.out.println("ERROR: Renovar 0 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Renovar 0. Excepción esperada: " + e.getMessage());
        }
        // renovar para 3 días
        try {
            cien.renovar(3);
            System.out.println("ERROR: Renovar 3 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Renovar 3. Excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== usuario y polimorfismo ===");
        // Crea el Usuario y agrega los cuatro materiales
        Usuario usuario = new Usuario("Ana Pérez");
        usuario.agregarMaterial(cien);
        usuario.agregarMaterial(principito);
        usuario.agregarMaterial(natGeo);
        usuario.agregarMaterial(time);
        // agregarMaterial con null
        try {
            usuario.agregarMaterial(null);
            System.out.println("ERROR: Agregar null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Agregar null. Excepción esperada: " + e.getMessage());
        }
        // Imprime la información del usuario
        System.out.println("Usuario: " + usuario);
        // Recorre los materiales
        System.out.println("--- Materiales del usuario ---");
        for (Material material : usuario.getMateriales()) {
            System.out.println(material + " | Costo final: " + material.calcularCostoFinal());
        }
        // calcularTotal
        System.out.println("Total del usuario: " + usuario.calcularTotal());
    }
}
