# PRÁCTICA · Tipo P4 · Ejercicio de Implementación: Biblioteca (materiales de un usuario)

**Tipo de ejercicio:** `P4 – IMPLEMENTACIÓN` · Interfaz + clase abstracta con método abstracto + clase contenedora que usa polimorfismo; las precondiciones de la interfaz también lanzan excepción (se parece a *POO_P4_..._E1_Implementacion_...*, por ejemplo Proyectos y Restaurante).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta
- Duración sugerida: 60 minutos
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.

## Enunciado

Implemente el modelo que se le presenta según las especificaciones dadas. Tome en cuenta que debe reutilizar código cuando sea posible. Debe lanzar excepciones de tipo IllegalArgumentException cuando no se cumplan las precondiciones especificadas en el API.

```mermaid
classDiagram
direction LR
class Renovable {
    <<interface>>
    +renovar(diasExtra : int)* void
}
class Material {
    <<abstract>>
    -titulo : String
    -costoBase : double
    +Material(titulo : String, costoBase : double)
    +calcularCostoFinal()* double
    +toString() String
}
class Usuario {
    -nombre : String
    +Usuario(nombre : String)
    +agregarMaterial(material : Material) void
    +calcularTotal() double
    +toString() String
}
class Libro {
    -CARGO_DIA : double = 0.5$
    -diasExtra : int
    +Libro(titulo : String, costoBase : double)
}
class Revista {
    -numeroEdicion : int
    +Revista(titulo : String, costoBase : double, numeroEdicion : int)
}
class MainBiblioteca {
    +main(args : String[])$ void
}
Renovable <|.. Libro
Material <|-- Libro
Material <|-- Revista
Usuario --> "*" Material
```

## API del modelo

| Campo | Detalle |
|---|---|
| **Clase** | Material |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del material con su título y su costo base. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el título y el costo base. |

| Campo | Detalle |
|---|---|
| **Clase** | Revista |
| **Operación** | calcularCostoFinal |
| **Breve descripción** | Calcula el costo final de la revista. Si el número de edición es menor que 100 (edición antigua), el costo final es el costo base multiplicado por 0.8 (20% de descuento). En caso contrario, el costo final es el costo base. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve el costo final calculado. |

| Campo | Detalle |
|---|---|
| **Clase** | Revista |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual de la revista con su título, costo base y número de edición. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el título, el costo base y el número de edición. |

| Campo | Detalle |
|---|---|
| **Clase** | Libro |
| **Operación** | calcularCostoFinal |
| **Breve descripción** | Calcula el costo final del libro. El costo final es el costo base más los días extra multiplicados por CARGO_DIA. Si no tiene días extra, los días extra son 0. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve el costo final calculado. |

| Campo | Detalle |
|---|---|
| **Clase** | Libro |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del libro con su título, costo base y días extra. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el título, el costo base y los días extra. |

| Campo | Detalle |
|---|---|
| **Interfaz** | Renovable |
| **Operación** | renovar |
| **Breve descripción** | Renueva el préstamo del libro por una cantidad de días extra. Solo se permite una renovación: si el libro ya tiene días extra (mayor que 0), no se renueva. Los días extra deben estar entre 1 y 7 inclusive. Si no se puede renovar, lanza una excepción con el mensaje "No se puede renovar el libro". |
| **Precondición** | Ninguna |
| **Poscondición** | Si se renueva, los días extra quedan registrados en el libro. Si no se renueva, los días extra no se modifican. |

| Campo | Detalle |
|---|---|
| **Clase** | Usuario |
| **Operación** | agregarMaterial |
| **Breve descripción** | Agrega un material a la lista de materiales del usuario. |
| **Precondición** | El material debe existir |
| **Poscondición** | El material queda agregado a la lista de materiales del usuario. |

| Campo | Detalle |
|---|---|
| **Clase** | Usuario |
| **Operación** | calcularTotal |
| **Breve descripción** | Calcula el total del usuario sumando el costo final de cada material de la lista, en el orden en que fueron agregados. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve la suma de los costos finales de todos los materiales del usuario. |

| Campo | Detalle |
|---|---|
| **Clase** | Usuario |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del usuario con su nombre y la cantidad de materiales. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre y la cantidad de materiales. |

| Campo | Detalle |
|---|---|
| **Clase** | MainBiblioteca |
| **Operación** | Main |
| **Breve descripción** | Crea un objeto Libro con título "Cien años de soledad" y costo base 2.<br>Crea un objeto Libro con título "El Principito" y costo base 1.5.<br>Crea un objeto Revista con título "National Geographic", costo base 1 y número de edición 85.<br>Crea un objeto Revista con título "Time", costo base 1.2 y número de edición 150.<br>Ejecuta calcularCostoFinal de "National Geographic" e imprime el resultado.<br>Ejecuta calcularCostoFinal de "Cien años de soledad" (sin días extra) e imprime el resultado.<br>Ejecuta renovar de "Cien años de soledad" para 2 días e imprime el nuevo calcularCostoFinal.<br>Ejecuta renovar de "Cien años de soledad" para 0 días.<br>Ejecuta renovar de "Cien años de soledad" para 3 días.<br>Crea un objeto Usuario con nombre "Ana Pérez".<br>Agrega los cuatro materiales al usuario usando agregarMaterial.<br>Ejecuta agregarMaterial con null.<br>Imprime la información del usuario usando toString.<br>Recorre la lista de materiales del usuario e imprime, para cada uno, toString de Material y calcularCostoFinal.<br>Ejecuta calcularTotal del usuario e imprime el resultado. |
| **Precondición** | Ninguna |
| **Poscondición** | Debe imprimirse en consola el resultado de cada caso válido y un mensaje confirmando la excepción capturada en el caso inválido |

## Salida esperada

```text
=== calcularCostoFinal ===
National Geographic (revista, edición 85): 0.8
Cien años de soledad (libro, sin días extra): 2.0

=== renovar ===
Cien años de soledad tras renovar 2 días: 3.0
Renovar 0. Excepción esperada: No se puede renovar el libro
Renovar 3. Excepción esperada: No se puede renovar el libro

=== usuario y polimorfismo ===
Agregar null. Excepción esperada: El material no existe
Usuario: Nombre: Ana Pérez, Cantidad de materiales: 4
--- Materiales del usuario ---
Titulo: Cien años de soledad, Costo base: 2.0, Dias extra: 2 | Costo final: 3.0
Titulo: El Principito, Costo base: 1.5, Dias extra: 0 | Costo final: 1.5
Titulo: National Geographic, Costo base: 1.0, Edicion: 85 | Costo final: 0.8
Titulo: Time, Costo base: 1.2, Edicion: 150 | Costo final: 1.2
Total del usuario: 6.5
```

> **Nota:** la salida esperada depende del orden exacto de las operaciones con `double`. Escriba las fórmulas tal como están en el API.
