# PRÁCTICA · Tipo P4 · Ejercicio de Implementación: Salón de belleza

**Tipo de ejercicio:** `P4 – IMPLEMENTACIÓN` · Herencia con clase abstracta + clase intermedia (`Cita`) con relación bidireccional y fórmula con constante (se parece a *POO_P4_..._E1_Implementacion_...*, por ejemplo Veterinaria y Evaluaciones).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta
- Duración sugerida: 60 minutos
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.

## Enunciado

Implemente el modelo que se le presenta según las especificaciones dadas. Tome en cuenta que debe reutilizar código cuando sea posible. Debe lanzar excepciones de tipo IllegalArgumentException cuando no se cumplan las precondiciones especificadas en el API.

```mermaid
classDiagram
direction LR
class ServicioBelleza {
    <<abstract>>
    -nombre : String
    #precioBase : double
    +ServicioBelleza(nombre : String, precioBase : double)
    +registrarCita(cliente : Cliente, precioCita : double) void
    +toString() String
}
class Cita {
    -precio : double
    +Cita(precio : double, cliente : Cliente, servicio : ServicioBelleza)
}
class Tintura {
    -PORCENTAJE_PRODUCTO : double = 0.35$
    -incluyeProducto : boolean
    +Tintura(incluyeProducto : boolean, nombre : String, precioBase : double)
    +registrarTintura(cliente : Cliente, precioServicio : double, precioProducto : double) void
    +toString() String
}
class Corte {
    -duracionMinutos : int
    +Corte(duracionMinutos : int, nombre : String, precioBase : double)
    +toString() String
}
class Cliente {
    -nombre : String
    +Cliente(nombre : String)
}
class MainSalon {
    +main(args : String[])$ void
}
ServicioBelleza <|-- Tintura
ServicioBelleza <|-- Corte
ServicioBelleza -- "0..*" Cita
Cita "0..*" -- Cliente
```

## API del modelo

| Campo | Detalle |
|---|---|
| **Clase** | ServicioBelleza |
| **Operación** | registrarCita |
| **Breve descripción** | Registra una cita del cliente en el servicio con el precio recibido. Crea un objeto Cita con el precio, el cliente y el servicio, y lo agrega tanto a la lista de citas del servicio como a la lista de citas del cliente. |
| **Precondición** | El cliente debe existir y el precio debe ser mayor o igual que 0. |
| **Poscondición** | La cita queda registrada en el servicio y en el cliente. |

| Campo | Detalle |
|---|---|
| **Clase** | ServicioBelleza |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del servicio con su nombre y su precio base. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre y el precio base. |

| Campo | Detalle |
|---|---|
| **Clase** | Corte |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del corte con su nombre, precio base y duración en minutos. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre, el precio base y la duración. |

| Campo | Detalle |
|---|---|
| **Clase** | Tintura |
| **Operación** | registrarTintura |
| **Breve descripción** | Registra una tintura para el cliente a partir del precio del servicio y del precio del producto. Si la tintura incluye producto, el precio total se calcula como precioServicio * (1 - PORCENTAJE_PRODUCTO) + precioProducto * PORCENTAJE_PRODUCTO. Si no incluye producto, el precio total es precioServicio. El precio resultante se envía a registrarCita para su registro. |
| **Precondición** | El cliente debe existir y los precios (precioServicio, precioProducto) deben ser mayores o iguales que 0. |
| **Poscondición** | La cita de la tintura queda registrada en el servicio y en el cliente a través de registrarCita. |

| Campo | Detalle |
|---|---|
| **Clase** | Tintura |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual de la tintura con su nombre, precio base y si incluye producto. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre, el precio base y el indicador de producto. |

| Campo | Detalle |
|---|---|
| **Clase** | MainSalon |
| **Operación** | Main |
| **Breve descripción** | Crea un objeto Cliente con nombre "Lucía"<br>Crea un objeto Corte con nombre "CORTE1", 45 minutos de duración y precio base 10.<br>Crea un objeto Corte con nombre "CORTE2", 45 minutos de duración y precio base 10.<br>Crea un objeto Tintura con nombre "TINT1", precio base 40, que no incluye producto.<br>Crea un objeto Tintura con nombre "TINT2", precio base 40, que sí incluye producto.<br>Ejecuta registrarCita de CORTE1 para el cliente con precio 12.<br>Ejecuta registrarCita de CORTE2 con null como cliente y precio 15<br>Ejecuta registrarCita de CORTE2 para el cliente con precio -5<br>Ejecuta registrarCita de CORTE2 para el cliente con precio 15.<br>Ejecuta registrarTintura de TINT1 para el cliente con precioServicio = 35 y precioProducto = 20<br>Ejecuta registrarTintura de TINT2 con null como cliente, precioServicio = 30 y precioProducto = 20<br>Ejecuta registrarTintura de TINT2 para el cliente con precioServicio = 30 y precioProducto = -1<br>Ejecuta registrarTintura de TINT2 para el cliente con precioServicio = 50 y precioProducto = 30.<br>Recorre la lista de citas del cliente e imprime, para cada cita, los datos completos del servicio y el precio obtenido. |
| **Precondición** | Ninguna |
| **Poscondición** | Debe imprimirse en consola el resultado de cada caso válido y un mensaje confirmando la excepción capturada en el caso inválido |



## Salida esperada

```text
CORTE1 registrado con precio 12
OK CORTE2 cliente null -> excepción esperada: El cliente no existe
OK CORTE2 precio -5 -> excepción esperada: El precio debe ser mayor o igual a 0
CORTE2 registrado con precio 15
TINT1 registrado con servicio 35 y producto 20 (sin producto -> precio = 35)
OK TINT2 cliente null -> excepción esperada: El cliente no existe
OK TINT2 producto -1 -> excepción esperada: Los precios deben ser mayores o igual a 0
TINT2 registrado con servicio 50 y producto 30 (precio = 50*0.65 + 30*0.35)

=== RECORRIDO DE CITAS DEL CLIENTE ===
Cliente: Lucía | Cantidad de citas: 4
Servicio: Nombre: CORTE1, Precio base: 10.0, Duracion: 45 min | Precio obtenido: 12.0
Servicio: Nombre: CORTE2, Precio base: 10.0, Duracion: 45 min | Precio obtenido: 15.0
Servicio: Nombre: TINT1, Precio base: 40.0, Incluye producto: false | Precio obtenido: 35.0
Servicio: Nombre: TINT2, Precio base: 40.0, Incluye producto: true | Precio obtenido: 43.0
```
