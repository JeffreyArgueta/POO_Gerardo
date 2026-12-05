# PRÁCTICA · Tipo P4 · Ejercicio de Implementación: Tienda en línea (carrito de compras)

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
class Descontable {
    <<interface>>
    +aplicarDescuento(porcentaje : int)* void
}
class Producto {
    <<abstract>>
    -nombre : String
    -precioBase : double
    +Producto(nombre : String, precioBase : double)
    +calcularPrecioFinal()* double
    +toString() String
}
class Carrito {
    -cliente : String
    +Carrito(cliente : String)
    +agregarProducto(producto : Producto) void
    +calcularTotal() double
    +toString() String
}
class ProductoElectronico {
    -descuento : int
    +ProductoElectronico(nombre : String, precioBase : double)
}
class ProductoPerecedero {
    -diasParaVencer : int
    +ProductoPerecedero(nombre : String, precioBase : double, diasParaVencer : int)
}
class MainTienda {
    +main(args : String[])$ void
}
Descontable <|.. ProductoElectronico
Producto <|-- ProductoElectronico
Producto <|-- ProductoPerecedero
Carrito --> "*" Producto
```

## API del modelo

| Campo | Detalle |
|---|---|
| **Clase** | Producto |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del producto con su nombre y su precio base. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre y el precio base. |

| Campo | Detalle |
|---|---|
| **Clase** | ProductoPerecedero |
| **Operación** | calcularPrecioFinal |
| **Breve descripción** | Calcula el precio final del producto perecedero. Si faltan 3 días o menos para su vencimiento, el precio final es el precio base multiplicado por 0.7 (30% de rebaja por proximidad de vencimiento). En caso contrario, el precio final es el precio base. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve el precio final calculado. |

| Campo | Detalle |
|---|---|
| **Clase** | ProductoPerecedero |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del producto perecedero con su nombre, precio base y días para vencer. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre, el precio base y los días para vencer. |

| Campo | Detalle |
|---|---|
| **Clase** | ProductoElectronico |
| **Operación** | calcularPrecioFinal |
| **Breve descripción** | Calcula el precio final del producto electrónico. El precio final es precioBase * 1.13 * (1 - descuento / 100.0), donde 1.13 corresponde al IVA. Si no tiene descuento, el descuento es 0. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve el precio final calculado. |

| Campo | Detalle |
|---|---|
| **Clase** | ProductoElectronico |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del producto electrónico con su nombre, precio base y descuento aplicado. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre, el precio base y el descuento. |

| Campo | Detalle |
|---|---|
| **Interfaz** | Descontable |
| **Operación** | aplicarDescuento |
| **Breve descripción** | Aplica un porcentaje de descuento al producto electrónico. Solo se permite un descuento a la vez: si el producto ya tiene descuento (mayor que 0), el descuento no se aplica. El porcentaje debe estar entre 5 y 50 inclusive. Si no se puede aplicar, lanza una excepción con el mensaje "No se puede aplicar el descuento". |
| **Precondición** | Ninguna |
| **Poscondición** | Si el descuento se aplica, el porcentaje queda registrado en el producto. Si no se aplica, el descuento no se modifica. |

| Campo | Detalle |
|---|---|
| **Clase** | Carrito |
| **Operación** | agregarProducto |
| **Breve descripción** | Agrega un producto a la lista de productos del carrito. |
| **Precondición** | El producto debe existir |
| **Poscondición** | El producto queda agregado a la lista de productos del carrito. |

| Campo | Detalle |
|---|---|
| **Clase** | Carrito |
| **Operación** | calcularTotal |
| **Breve descripción** | Calcula el total del carrito sumando el precio final de cada producto de la lista, en el orden en que fueron agregados. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve la suma de los precios finales de todos los productos del carrito. |

| Campo | Detalle |
|---|---|
| **Clase** | Carrito |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del carrito con el nombre del cliente y la cantidad de productos. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el cliente y la cantidad de productos. |

| Campo | Detalle |
|---|---|
| **Clase** | MainTienda |
| **Operación** | Main |
| **Breve descripción** | Crea un objeto ProductoPerecedero con nombre "Leche", precio base 3 y 2 días para vencer.<br>Crea un objeto ProductoPerecedero con nombre "Yogurt", precio base 2 y 6 días para vencer.<br>Crea un objeto ProductoElectronico con nombre "Audífonos" y precio base 80.<br>Crea un objeto ProductoElectronico con nombre "Teclado" y precio base 50.<br>Ejecuta calcularPrecioFinal de "Leche" e imprime el resultado.<br>Ejecuta calcularPrecioFinal de "Audífonos" (sin descuento) e imprime el resultado.<br>Ejecuta aplicarDescuento de "Audífonos" para 20 e imprime el nuevo calcularPrecioFinal.<br>Ejecuta aplicarDescuento de "Audífonos" para 3.<br>Ejecuta aplicarDescuento de "Audífonos" para 10.<br>Crea un objeto Carrito con cliente "Carlos Ruiz".<br>Agrega los cuatro productos al carrito usando agregarProducto.<br>Ejecuta agregarProducto con null.<br>Imprime la información del carrito usando toString.<br>Recorre la lista de productos del carrito e imprime, para cada uno, toString de Producto y calcularPrecioFinal.<br>Ejecuta calcularTotal del carrito e imprime el resultado. |
| **Precondición** | Ninguna |
| **Poscondición** | Debe imprimirse en consola el resultado de cada caso válido y un mensaje confirmando la excepción capturada en el caso inválido |



## Salida esperada

```text
=== calcularPrecioFinal ===
Leche (perecedero, 2 días): 2.0999999999999996
Audífonos (electrónico, sin descuento): 90.39999999999999

=== aplicarDescuento ===
Audífonos tras descuento 20: 72.32
Descuento 3. Excepción esperada: No se puede aplicar el descuento
Descuento 10. Excepción esperada: No se puede aplicar el descuento

=== carrito y polimorfismo ===
Agregar null. Excepción esperada: El producto no existe
Carrito: Cliente: Carlos Ruiz, Cantidad de productos: 4
--- Productos del carrito ---
Nombre: Leche, Precio base: 3.0, Dias para vencer: 2 | Precio final: 2.0999999999999996
Nombre: Yogurt, Precio base: 2.0, Dias para vencer: 6 | Precio final: 2.0
Nombre: Audífonos, Precio base: 80.0, Descuento: 20% | Precio final: 72.32
Nombre: Teclado, Precio base: 50.0, Descuento: 0% | Precio final: 56.49999999999999
Total del carrito: 132.92
```

> **Nota:** la salida esperada depende del orden exacto de las operaciones con `double` (por eso aparecen valores como `2.0999999999999996`). Escriba las fórmulas tal como están en el API.
