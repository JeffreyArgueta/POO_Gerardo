# PRÁCTICA · Tipo P4 · Ejercicio de Implementación: Agencia de viajes (itinerario)

**Tipo de ejercicio:** `P4 – IMPLEMENTACIÓN` · Interfaz + clase abstracta con método abstracto + clase contenedora que usa polimorfismo; las precondiciones de la interfaz también lanzan excepción (se parece a *POO_P4_..._E1_Implementacion_...*, por ejemplo Restaurante y Proyectos).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta
- Duración sugerida: 60 minutos
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.

## Enunciado

Implemente el modelo que se le presenta según las especificaciones dadas. Tome en cuenta que debe reutilizar código cuando sea posible. Debe lanzar excepciones de tipo IllegalArgumentException cuando no se cumplan las precondiciones especificadas en el API.

```mermaid
classDiagram
direction LR
class Asegurable {
    <<interface>>
    +contratarSeguro(costoSeguro : double)* void
}
class Boleto {
    <<abstract>>
    -destino : String
    -precioBase : double
    +Boleto(destino : String, precioBase : double)
    +calcularPrecioFinal()* double
    +toString() String
}
class Itinerario {
    -pasajero : String
    +Itinerario(pasajero : String)
    +agregarBoleto(boleto : Boleto) void
    +calcularTotal() double
    +toString() String
}
class BoletoAvion {
    -TASA_AEROPUERTO : double = 15$
    -costoSeguro : double
    +BoletoAvion(destino : String, precioBase : double)
}
class BoletoBus {
    +BoletoBus(destino : String, precioBase : double)
}
class MainViajes {
    +main(args : String[])$ void
}
Asegurable <|.. BoletoAvion
Boleto <|-- BoletoAvion
Boleto <|-- BoletoBus
Itinerario --> "*" Boleto
```

## API del modelo

| Campo | Detalle |
|---|---|
| **Clase** | Boleto |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del boleto con su destino y su precio base. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el destino y el precio base. |

| Campo | Detalle |
|---|---|
| **Clase** | BoletoBus |
| **Operación** | calcularPrecioFinal |
| **Breve descripción** | Calcula el precio final del boleto de bus. El precio final es el precio base multiplicado por 1.05 (5% de tasa de terminal). |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve el precio final calculado. |

| Campo | Detalle |
|---|---|
| **Clase** | BoletoAvion |
| **Operación** | calcularPrecioFinal |
| **Breve descripción** | Calcula el precio final del boleto de avión. El precio final es el precio base más TASA_AEROPUERTO más el costo del seguro. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve el precio final calculado. |

| Campo | Detalle |
|---|---|
| **Clase** | BoletoAvion |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del boleto de avión con su destino, precio base y costo del seguro. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el destino, el precio base y el costo del seguro. |

| Campo | Detalle |
|---|---|
| **Interfaz** | Asegurable |
| **Operación** | contratarSeguro |
| **Breve descripción** | Contrata un seguro de viaje para el boleto de avión. Solo se permite un seguro a la vez: si el boleto ya tiene seguro (mayor que 0), no se contrata. El costo del seguro debe ser mayor que 0. Si no se puede contratar, lanza una excepción con el mensaje "No se puede contratar el seguro". |
| **Precondición** | Ninguna |
| **Poscondición** | Si el seguro se contrata, el costo queda registrado en el boleto. Si no, el costo del seguro no se modifica. |

| Campo | Detalle |
|---|---|
| **Clase** | Itinerario |
| **Operación** | agregarBoleto |
| **Breve descripción** | Agrega un boleto a la lista de boletos del itinerario. |
| **Precondición** | El boleto debe existir. |
| **Poscondición** | El boleto queda agregado a la lista de boletos del itinerario. |

| Campo | Detalle |
|---|---|
| **Clase** | Itinerario |
| **Operación** | calcularTotal |
| **Breve descripción** | Calcula el total del itinerario sumando el precio final de cada boleto de la lista, en el orden en que fueron agregados. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve la suma de los precios finales de todos los boletos del itinerario. |

| Campo | Detalle |
|---|---|
| **Clase** | Itinerario |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del itinerario con el nombre del pasajero y la cantidad de boletos. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el pasajero y la cantidad de boletos. |

| Campo | Detalle |
|---|---|
| **Clase** | MainViajes |
| **Operación** | Main |
| **Breve descripción** | Crea un objeto BoletoBus con destino "Santa Ana" y precio base 5.<br>Crea un objeto BoletoBus con destino "San Miguel" y precio base 8.<br>Crea un objeto BoletoAvion con destino "Miami" y precio base 300.<br>Crea un objeto BoletoAvion con destino "Guatemala" y precio base 120.<br>Ejecuta calcularPrecioFinal del bus a "Santa Ana" e imprime el resultado.<br>Ejecuta calcularPrecioFinal del avión a "Miami" (sin seguro) e imprime el resultado.<br>Ejecuta contratarSeguro del avión a "Miami" para costo 25 e imprime el nuevo calcularPrecioFinal.<br>Ejecuta contratarSeguro del avión a "Miami" para costo -5.<br>Ejecuta contratarSeguro del avión a "Miami" para costo 10.<br>Crea un objeto Itinerario con pasajero "Sofía Reyes".<br>Agrega los cuatro boletos al itinerario usando agregarBoleto.<br>Ejecuta agregarBoleto con null.<br>Imprime la información del itinerario usando toString.<br>Recorre la lista de boletos del itinerario e imprime, para cada uno, toString de Boleto y calcularPrecioFinal.<br>Ejecuta calcularTotal del itinerario e imprime el resultado. |
| **Precondición** | Ninguna |
| **Poscondición** | Debe imprimirse en consola el resultado de cada caso válido y un mensaje confirmando la excepción capturada en el caso inválido |



## Salida esperada

```text
=== calcularPrecioFinal ===
Bus a Santa Ana: 5.25
Avión a Miami (sin seguro): 315.0

=== contratarSeguro ===
Avión a Miami tras seguro 25: 340.0
Contratar -5. Excepción esperada: No se puede contratar el seguro
Contratar 10. Excepción esperada: No se puede contratar el seguro

=== itinerario y polimorfismo ===
Agregar null. Excepción esperada: El boleto no existe
Itinerario: Pasajero: Sofía Reyes, Cantidad de boletos: 4
--- Boletos del itinerario ---
Destino: Santa Ana, Precio base: 5.0 | Precio final: 5.25
Destino: San Miguel, Precio base: 8.0 | Precio final: 8.4
Destino: Miami, Precio base: 300.0, Costo seguro: 25.0 | Precio final: 340.0
Destino: Guatemala, Precio base: 120.0, Costo seguro: 0.0 | Precio final: 135.0
Total del itinerario: 488.65
```

> **Nota:** el mensaje de excepción de `agregarBoleto(null)` es "El boleto no existe".
