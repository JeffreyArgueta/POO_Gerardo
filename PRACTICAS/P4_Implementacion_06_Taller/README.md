# PRÁCTICA · Tipo P4 · Ejercicio de Implementación: Taller mecánico (servicios y vehículos)

**Tipo de ejercicio:** `P4 – IMPLEMENTACIÓN` · Herencia con clase abstracta + clase intermedia (`Intervencion`) con relación bidireccional, fórmula con constante y un método de acumulación en la entidad (se parece a *POO_P4_..._E1_Implementacion_...*, por ejemplo Evaluaciones y Veterinaria).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta
- Duración sugerida: 60 minutos
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.

## Enunciado

Implemente el modelo que se le presenta según las especificaciones dadas. Tome en cuenta que debe reutilizar código cuando sea posible. Debe lanzar excepciones de tipo IllegalArgumentException cuando no se cumplan las precondiciones especificadas en el API.

```mermaid
classDiagram
direction LR
class Servicio {
    <<abstract>>
    -nombre : String
    #costoEstimado : double
    +Servicio(nombre : String, costoEstimado : double)
    +registrarIntervencion(vehiculo : Vehiculo, costo : double) void
    +toString() String
}
class Intervencion {
    -costo : double
    +Intervencion(costo : double, vehiculo : Vehiculo, servicio : Servicio)
}
class ServicioReparacion {
    -RECARGO_IMPORTADO : double = 0.10$
    -usaRepuestosImportados : boolean
    +ServicioReparacion(usaRepuestosImportados : boolean, nombre : String, costoEstimado : double)
    +registrarReparacion(vehiculo : Vehiculo, manoObra : double, repuestos : double) void
    +toString() String
}
class ServicioRevision {
    -kilometraje : int
    +ServicioRevision(kilometraje : int, nombre : String, costoEstimado : double)
    +toString() String
}
class Vehiculo {
    -placa : String
    +Vehiculo(placa : String)
    +calcularGastoTotal() double
}
class MainTaller {
    +main(args : String[])$ void
}
Servicio <|-- ServicioReparacion
Servicio <|-- ServicioRevision
Servicio -- "0..*" Intervencion
Intervencion "0..*" -- Vehiculo
```

## API del modelo

| Campo | Detalle |
|---|---|
| **Clase** | Servicio |
| **Operación** | registrarIntervencion |
| **Breve descripción** | Registra una intervención del vehículo en el servicio con el costo recibido. Crea un objeto Intervencion con el costo, el vehículo y el servicio, y lo agrega tanto a la lista de intervenciones del servicio como a la lista de intervenciones del vehículo. |
| **Precondición** | El vehículo debe existir y el costo debe ser mayor o igual que 0. |
| **Poscondición** | La intervención queda registrada en el servicio y en el vehículo. |

| Campo | Detalle |
|---|---|
| **Clase** | Servicio |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del servicio con su nombre y su costo estimado. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre y el costo estimado. |

| Campo | Detalle |
|---|---|
| **Clase** | ServicioRevision |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del servicio de revisión con su nombre, costo estimado y kilometraje. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre, el costo estimado y el kilometraje. |

| Campo | Detalle |
|---|---|
| **Clase** | ServicioReparacion |
| **Operación** | registrarReparacion |
| **Breve descripción** | Registra una reparación del vehículo a partir de la mano de obra y del costo de repuestos. Si el servicio usa repuestos importados, el costo total se calcula como manoObra + repuestos * (1 + RECARGO_IMPORTADO). Si no los usa, el costo total es manoObra + repuestos. El resultado se envía a registrarIntervencion para su registro. |
| **Precondición** | El vehículo debe existir y los costos (manoObra, repuestos) deben ser mayores o iguales que 0. |
| **Poscondición** | La reparación queda registrada en el servicio y en el vehículo a través de registrarIntervencion. |

| Campo | Detalle |
|---|---|
| **Clase** | ServicioReparacion |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del servicio de reparación con su nombre, costo estimado y si usa repuestos importados. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre, el costo estimado y el indicador de repuestos importados. |

| Campo | Detalle |
|---|---|
| **Clase** | Vehiculo |
| **Operación** | calcularGastoTotal |
| **Breve descripción** | Suma los costos de todas las intervenciones registradas del vehículo. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve la suma de los costos de sus intervenciones. |

| Campo | Detalle |
|---|---|
| **Clase** | MainTaller |
| **Operación** | Main |
| **Breve descripción** | Crea un objeto Vehiculo con placa "P123-456"<br>Crea un objeto ServicioRevision con nombre "REV1", 50000 km y 20 de costo estimado.<br>Crea un objeto ServicioRevision con nombre "REV2", 120000 km y 35 de costo estimado.<br>Crea un objeto ServicioReparacion con nombre "REP1", 150 de costo estimado, que no usa repuestos importados.<br>Crea un objeto ServicioReparacion con nombre "REP2", 150 de costo estimado, que sí usa repuestos importados.<br>Ejecuta registrarIntervencion de REV1 para el vehículo con costo 25.<br>Ejecuta registrarIntervencion de REV2 con null como vehículo y costo 30.<br>Ejecuta registrarIntervencion de REV2 para el vehículo con costo -10.<br>Ejecuta registrarIntervencion de REV2 para el vehículo con costo 40.<br>Ejecuta registrarReparacion de REP1 para el vehículo con manoObra = 80 y repuestos = 100.<br>Ejecuta registrarReparacion de REP2 con null como vehículo, manoObra = 60 y repuestos = 50.<br>Ejecuta registrarReparacion de REP2 para el vehículo con manoObra = 60 y repuestos = -1.<br>Ejecuta registrarReparacion de REP2 para el vehículo con manoObra = 80 y repuestos = 100.<br>Recorre la lista de intervenciones del vehículo e imprime, para cada intervención, los datos completos del servicio y el costo.<br>Imprime el gasto total del vehículo. |
| **Precondición** | Ninguna |
| **Poscondición** | Debe imprimirse en consola el resultado de cada caso válido y un mensaje confirmando la excepción capturada en el caso inválido |

## Salida esperada

```text
REV1 registrada con costo 25
OK REV2 vehículo null -> excepción esperada: El vehículo no existe
OK REV2 costo -10 -> excepción esperada: El costo debe ser mayor o igual a 0
REV2 registrada con costo 40
REP1 registrada con mano de obra 80 y repuestos 100 (sin importados -> costo = 80+100)
OK REP2 vehículo null -> excepción esperada: El vehículo no existe
OK REP2 repuestos -1 -> excepción esperada: El costo debe ser mayor o igual a 0
REP2 registrada con mano de obra 80 y repuestos 100 (costo = 80+100*1.10)

=== RECORRIDO DE INTERVENCIONES DEL VEHÍCULO ===
Vehículo: P123-456 | Cantidad de intervenciones: 4
Servicio: Nombre: REV1, Costo estimado: 20.0, Kilometraje: 50000 | Costo: 25.0
Servicio: Nombre: REV2, Costo estimado: 35.0, Kilometraje: 120000 | Costo: 40.0
Servicio: Nombre: REP1, Costo estimado: 150.0, Usa repuestos importados: false | Costo: 180.0
Servicio: Nombre: REP2, Costo estimado: 150.0, Usa repuestos importados: true | Costo: 190.0
Gasto total del vehículo: 435.0
```
