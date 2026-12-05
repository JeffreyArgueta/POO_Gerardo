# POO115 · 4ª Práctica Evaluada · Ejercicio 1: Implementación de clases

**Jueves, 12 de noviembre de 2026, 15:40 p.m.** · Turno (según archivo): 1540 · Clave Par

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 60 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.

## Enunciado

Implemente el modelo que se le presenta según las especificaciones dadas. Tome en cuenta que debe reutilizar código cuando sea posible. Debe lanzar excepciones de tipo IllegalArgumentException cuando no se cumplan las precondiciones especificadas en el API.

```mermaid
classDiagram
direction LR
class Personalizable {
    <<interface>>
    +agregarExtra(costoExtra : double)* void
}
class Plato {
    <<abstract>>
    -nombre : String
    -precioBase : double
    +Plato(nombre : String, precioBase : double)
    +calcularPrecioFinal()* double
    +toString() String
}
class Pedido {
    -cliente : String
    +Pedido(cliente : String)
    +agregarPlato(plato : Plato) void
    +calcularTotal() double
    +toString() String
}
class PlatoCaliente {
    -costoExtras : double
    +PlatoCaliente(nombre : String, precioBase : double)
}
class PlatoFrio {
    +PlatoFrio(nombre : String, precioBase : double)
}
class MainRestaurante {
    +main(args : String[])$ void
}
Personalizable <|.. PlatoCaliente
Plato <|-- PlatoCaliente
Plato <|-- PlatoFrio
Pedido --> "*" Plato
```

## API del modelo

| Campo | Detalle |
|---|---|
| **Clase** | Plato |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del plato con su nombre y su precio base. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre y el precio base. |

| Campo | Detalle |
|---|---|
| **Interfaz** | PlatoFrio |
| **Operación** | calcularPrecioFinal |
| **Breve descripción** | Calcula el precio final del plato frío. El precio final es el precio base multiplicado por 1.08 (8% de servicio de<br>refrigeración). |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve el precio final calculado. |

| Campo | Detalle |
|---|---|
| **Interfaz** | PlatoCaliente |
| **Operación** | calcularPrecioFinal |
| **Breve descripción** | Calcula el precio final del plato caliente. El precio final es el precio base más el costo de extras. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve el precio final calculado. |

| Campo | Detalle |
|---|---|
| **Interfaz** | Personalizable |
| **Operación** | agregarExtra |
| **Breve descripción** | Agrega un ingrediente extra al plato caliente. Solo se permite un extra a la vez: si el plato ya tiene un extra<br>(mayor que 0), el extra no se agrega. El costo extra debe ser mayor que 0. |
| **Precondición** | Ninguna |
| **Poscondición** | Si el extra se agrega, el costo de extras queda registrado en el plato. Si no se agrega, el costo de extras no se<br>modifica. |

| Campo | Detalle |
|---|---|
| **Clase** | Pedido |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del pedido con el nombre del cliente y la cantidad de platos. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el cliente y la cantidad de platos. |

| Campo | Detalle |
|---|---|
| **Clase** | Pedido |
| **Operación** | agregarPlato |
| **Breve descripción** | Agrega un plato a la lista de platos del pedido. |
| **Precondición** | El plato debe existir. |
| **Poscondición** | El plato queda agregado a la lista de platos del pedido. |

| Campo | Detalle |
|---|---|
| **Clase** | Pedido |
| **Operación** | calcularTotal |
| **Breve descripción** | Calcula el total del pedido sumando el precio final de cada plato de la lista |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve la suma de los precios finales de todos los platos del pedido. |

| Campo | Detalle |
|---|---|
| **Interfaz** | MainRestaurante |
| **Operación** | Main |
| **Breve descripción** | Crea un objeto PlatoFrio con nombre "Ensalada César" y precio base 120.<br>Crea un objeto PlatoFrio con nombre "Ceviche" y precio base 180.<br>Crea un objeto PlatoCaliente con nombre "Milanesa" y precio base 250.<br>Crea un objeto PlatoCaliente con nombre "Pasta Alfredo" y precio base 220.<br>Ejecuta calcularPrecioFinal de "Ensalada César" e imprime el resultado.<br>Ejecuta calcularPrecioFinal de "Milanesa" (sin extras) e imprime el resultado.<br>Ejecuta agregarExtra de "Milanesa" para costo extra 30 e imprime el nuevo calcularPrecioFinal.<br>Ejecuta agregarExtra de "Milanesa" para costo extra -5.<br>Ejecuta agregarExtra de "Milanesa" para costo extra 10.<br>Crea un objeto Pedido con cliente "María López".<br>Agrega los cuatro platos al pedido usando agregarPlato.<br>Ejecuta agregarPlato con null.<br>Imprime la información del pedido usando toString.<br>Recorre la lista de platos del pedido e imprime, para cada uno, toString de Plato y calcularPrecioFinal.<br>Ejecuta calcularTotal del pedido e imprime el resultado. |
| **Precondición** | Ninguna |
| **Poscondición** | Debe imprimirse en consola el resultado de cada caso válido y un mensaje confirmando la excepción capturada<br>en el caso inválido |

## Salida esperada

```text
=== calcularPrecioFinal ===
Ensalada César (frio): 129.60000000000002
Milanesa (caliente, sin extras): 250.0

=== agregarExtra ===
Milanesa tras extra 30: 280.0
Agregar -5. Excepción esperada: No se puede agregar el extra
Agregar 10. Excepción esperada: No se puede agregar el extra

=== pedido y polimorfismo ===
Agregar null. Excepción esperada: El plato no existe
Pedido: Cliente: María López, Cantidad de platos: 4
--- Platos del pedido ---
Nombre: Ensalada César, Precio base: 120.0 | Precio final: 129.60000000000002
Nombre: Ceviche, Precio base: 180.0 | Precio final: 194.4
Nombre: Milanesa, Precio base: 250.0, Costo extras: 30.0 | Precio final: 280.0
Nombre: Pasta Alfredo, Precio base: 220.0, Costo extras: 0.0 | Precio final: 220.0
Total del pedido: 824.0
```
