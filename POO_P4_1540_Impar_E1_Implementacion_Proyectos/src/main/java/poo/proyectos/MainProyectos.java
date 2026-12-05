package poo.proyectos;

public class MainProyectos {

    public static void main(String[] args) {
        // Crea las cuatro tareas
        TareaDesarrollo backend = new TareaDesarrollo("Backend API", 1000);
        TareaDesarrollo frontend = new TareaDesarrollo("Frontend Web", 1500);
        TareaDisenio uiux = new TareaDisenio("UI/UX Mobile", 800);
        TareaDisenio branding = new TareaDisenio("Branding", 500);

        System.out.println("=== calcularCostoFinal ===");
        // calcularCostoFinal de "Backend API"
        System.out.println("Backend API (desarrollo): " + backend.calcularCostoFinal());
        // calcularCostoFinal de "UI/UX Mobile" (sin prioridad)
        System.out.println("UI/UX Mobile (disenio, sin prioridad): " + uiux.calcularCostoFinal());

        System.out.println("\n=== asignarPrioridad ===");
        // asignarPrioridad de "UI/UX Mobile" para nivel 3
        uiux.asignarPrioridad(3);
        System.out.println("UI/UX Mobile tras prioridad 3: " + uiux.calcularCostoFinal());
        // asignarPrioridad para nivel 0
        try {
            uiux.asignarPrioridad(0);
            System.out.println("ERROR: Asignar 0 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Asignar 0. Excepción esperada: " + e.getMessage());
        }
        // asignarPrioridad para nivel 2
        try {
            uiux.asignarPrioridad(2);
            System.out.println("ERROR: Asignar 2 no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Asignar 2. Excepción esperada: " + e.getMessage());
        }

        System.out.println("\n=== proyecto y polimorfismo ===");
        // Crea el Proyecto y agrega las cuatro tareas
        Proyecto proyecto = new Proyecto("Redisenio App");
        proyecto.agregarTarea(backend);
        proyecto.agregarTarea(frontend);
        proyecto.agregarTarea(uiux);
        proyecto.agregarTarea(branding);
        // agregarTarea con null
        try {
            proyecto.agregarTarea(null);
            System.out.println("ERROR: Agregar null no lanzó excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("Agregar null. Excepción esperada: " + e.getMessage());
        }
        // Imprime la información del proyecto
        System.out.println("Proyecto: " + proyecto);
        // Recorre las tareas
        System.out.println("--- Tareas del proyecto ---");
        for (Tarea tarea : proyecto.getTareas()) {
            System.out.println(tarea + " | Costo final: " + tarea.calcularCostoFinal());
        }
        // calcularCostoTotal
        System.out.println("Costo total del proyecto: " + proyecto.calcularCostoTotal());
    }
}
