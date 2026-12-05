# POO115 · 4ª Práctica Evaluada · Ejercicio 1: Implementación de clases

**Jueves, 12 de noviembre de 2026, 15:40 p.m.** · Turno (según archivo): 1540 · Clave Impar

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 60 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.

## Enunciado

Implemente el modelo que se le presenta según las especificaciones dadas. Tome en cuenta que debe reutilizar código cuando sea posible. Debe lanzar excepciones de tipo IllegalArgumentException cuando no se cumplan las precondiciones especificadas en el API.

```mermaid
classDiagram
direction LR
class Priorizable {
    <<interface>>
    +asignarPrioridad(nivel : int)* void
}
class Tarea {
    <<abstract>>
    -descripcion : String
    -costoBase : double
    +Tarea(descripcion : String, costoBase : double)
    +calcularCostoFinal()* double
    +toString() String
}
class Proyecto {
    -nombre : String
    +Proyecto(nombre : String)
    +agregarTarea(tarea : Tarea) void
    +calcularCostoTotal() double
    +toString() String
}
class TareaDisenio {
    -prioridad : int
    +TareaDisenio(descripcion : String, costoBase : double)
}
class TareaDesarrollo {
    +TareaDesarrollo(descripcion : String, costoBase : double)
}
class MainProyectos {
    +main(args : String[])$ void
}
Priorizable <|.. TareaDisenio
Tarea <|-- TareaDisenio
Tarea <|-- TareaDesarrollo
Tarea "*" -- Proyecto
```

## API del modelo

| Campo | Detalle |
|---|---|
| **Clase** | Tarea |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual de la tarea con su descripción y su costo base. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con la descripción y el costo base. |

| Campo | Detalle |
|---|---|
| **Clase** | TareaDesarrollo |
| **Operación** | calcularCostoFinal |
| **Breve descripción** | Calcula el costo final de la tarea de desarrollo. El costo final es el costo base multiplicado por 1.15 (15% de<br>overhead técnico). |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve el costo final calculado. |

| Campo | Detalle |
|---|---|
| **Clase** | TareaDisenio |
| **Operación** | calcularCostoFinal |
| **Breve descripción** | Calcula el costo final de la tarea de diseño. El costo final es el costo base multiplicado por (1 + 0.05 * prioridad).<br>Si la prioridad es 0, el costo final es el costo base. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve el costo final calculado. |

| Campo | Detalle |
|---|---|
| **Interfaz** | Priorizable |
| **Operación** | asignarPrioridad |
| **Breve descripción** | Asigna un nivel de prioridad a la tarea de diseño. Solo se permite una asignación a la vez: si la tarea ya tiene<br>prioridad (mayor que 0), la asignación no se realiza. El nivel debe estar entre 1 y 5 inclusive. |
| **Precondición** | Ninguna |
| **Poscondición** | Si la asignación se realiza, el nivel de prioridad queda registrado en la tarea. Si no se realiza, la prioridad no se<br>modifica. |

| Campo | Detalle |
|---|---|
| **Clase** | Proyecto |
| **Operación** | agregarTarea |
| **Breve descripción** | Agrega una tarea a la lista de tareas del proyecto. |
| **Precondición** | La tarea debe existir |
| **Poscondición** | La tarea queda agregada a la lista de tareas del proyecto. |

| Campo | Detalle |
|---|---|
| **Clase** | Proyecto |
| **Operación** | calcularCostoTotal |
| **Breve descripción** | Calcula el costo total del proyecto sumando el costo final de cada tarea de la lista |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve la suma de los costos finales de todas las tareas del proyecto. |

| Campo | Detalle |
|---|---|
| **Clase** | Proyecto |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del proyecto con su nombre y la cantidad de tareas. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre del proyecto y la cantidad de tareas. |

| Campo | Detalle |
|---|---|
| **Clase** | MainProyectos |
| **Operación** | Main |
| **Breve descripción** | Crea un objeto TareaDesarrollo con descripción "Backend API" y costo base 1000.<br>Crea un objeto TareaDesarrollo con descripción "Frontend Web" y costo base 1500.<br>Crea un objeto TareaDisenio con descripción "UI/UX Mobile" y costo base 800.<br>Crea un objeto TareaDisenio con descripción "Branding" y costo base 500.<br>Ejecuta calcularCostoFinal de "Backend API" e imprime el resultado.<br>Ejecuta calcularCostoFinal de "UI/UX Mobile" (sin prioridad) e imprime el resultado.<br>Ejecuta asignarPrioridad de "UI/UX Mobile" para nivel 3 e imprime el nuevo calcularCostoFinal.<br>Ejecuta asignarPrioridad de "UI/UX Mobile" para nivel 0.<br>Ejecuta asignarPrioridad de "UI/UX Mobile" para nivel 2.<br>Crea un objeto Proyecto con nombre "Redisenio App".<br>Agrega las cuatro tareas al proyecto.<br>Ejecuta agregarTarea con null.<br>Imprime la información del proyecto.<br>Recorre la lista de tareas del proyecto e imprime, para cada una, toString de Tarea y calcularCostoFinal.<br>Ejecuta calcularCostoTotal del proyecto e imprime el resultado. |
| **Precondición** | Ninguna |
| **Poscondición** | Debe imprimirse en consola el resultado de cada caso válido y un mensaje confirmando la excepción capturada<br>en el caso inválido |

## Salida esperada

```text
=== calcularCostoFinal ===
Backend API (desarrollo): 1150.0
UI/UX Mobile (disenio, sin prioridad): 800.0

=== asignarPrioridad ===
UI/UX Mobile tras prioridad 3: 919.9999999999999
Asignar 0. Excepción esperada: No se puede asignar la prioridad
Asignar 2. Excepción esperada: No se puede asignar la prioridad

=== proyecto y polimorfismo ===
Agregar null. Excepción esperada: La tarea no existe
Proyecto: Proyecto: Redisenio App, Cantidad de tareas: 4
--- Tareas del proyecto ---
Descripcion: Backend API, Costo base: 1000.0 | Costo final: 1150.0
Descripcion: Frontend Web, Costo base: 1500.0 | Costo final: 1724.9999999999998
Descripcion: UI/UX Mobile, Costo base: 800.0, Prioridad: 3 | Costo final: 919.9999999999999
Descripcion: Branding, Costo base: 500.0, Prioridad: 0 | Costo final: 500.0
Costo total del proyecto: 4295.0
```
