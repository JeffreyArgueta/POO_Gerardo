# POO115 · 3ª Práctica Evaluada · Ejercicio 2: Implementación de clases (50%)

**Jueves, 23 de octubre de 2026, 14:20 p.m.** · Turno (según archivo): 1420 · Clave Impar

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 70 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Los diagramas UML deben ser realizados en un solo proyecto de Astah Community. El archivo Astah debe tener como nombre su número de carnet
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0 en el problema.
- Debe entregar el diagrama de Astah y el proyecto de código fuente en una sola carpeta comprimida que debe tener como nombre su número de carnet.

## Enunciado

Implemente el modelo que se presenta.

```mermaid
classDiagram
direction LR
namespace personas {
class Cliente {
    -dui : String
    -nombre : String
    -telefono : String
    -direccion : String
}
}
namespace logistica {
class Sucursal {
    -codigo : String
    -nombre : String
    -direccion : String
    -telefono : String
    -ciudad : String
    +asignarVehiculo() void
}
class Vehiculo {
    -numeroPlaca : String
    -capacidadKg : double
    -disponible : boolean
}
}
namespace operaciones {
class Encomienda {
    -numeroGuia : String
    -fechaRegistro : LocalDate
    -descripcion : String
    -valorDeclarado : double
    -estado : EstadoEncomienda = REGISTRADA
    +calcularPesoTotal() double
}
class EstadoEncomienda {
    <<enumeration>>
    REGISTRADA
    EN_TRANSITO
    ENTREGADA
    EXTRAVIADA
}
class Paquete {
    -codigo : String
    -pesoKg : double
}
}
class RapidoExpress {
    +main(args : String[])$ void
}
Sucursal "1" -- "0..*" Vehiculo
Cliente -- "0..*" Encomienda
Cliente -- "0..*" Encomienda
Sucursal -- "0..*" Encomienda
Sucursal -- "0..*" Encomienda
Vehiculo -- "0..*" Encomienda
Encomienda .. EstadoEncomienda : enum anidado
Encomienda "1" *-- "1..*" Paquete
RapidoExpress ..> Cliente : usa paquete personas
RapidoExpress ..> Sucursal : usa paquete logistica
RapidoExpress ..> Encomienda : usa paquete operaciones
```

El modelo que se presenta permite gestionar el envío y distribución de encomiendas. Todos los atributos de todas las clases son obligatorios. Debe implementar el modelo validando las multiplicidades. Para las clases en las que no se especifique un constructor en el modelo, identifique e implemente, cuando sea necesario, los constructores requeridos para validar las multiplicidades. Tome en cuenta que sus constructores deben recibir como parámetro únicamente los atributos que se especifican como obligatorios en el modelo y los necesarios para validar las multiplicidades. Todas las clases deben estar encapsuladas. Utilice excepciones para lanzar al método main de la clase RadioExpress los errores de incumplimiento de multiplicidades y precondiciones de las operaciones. El método main debe capturar las excepciones y mostrar los errores. A continuación se detalla la especificación de algunas de las operaciones de la API del modelo.

| Campo | Detalle |
|---|---|
| **Clase** | Encomienda |
| **Operación** | Constructor |
| **Breve descripción** | Se crea una encomienda con todos sus datos y al menos un paquete, se le asigna un número de guía, y<br>queda en estado de REGISTRADA |
| **Precondición** | El cliente remitente debe existir.<br>El cliente destinatario debe existir.<br>Debe existir una sucursal origen.<br>Debe existir una sucursal destino.<br>Debe registrarse al menos un paquete |
| **Poscondición** | Se crea una encomienda.<br>Se genera el número de guía.<br>La encomienda queda en estado REGISTRADA. |
| **** | Clase:   Envío |
| **** | Operación:   Constructor |
| **Breve descripción** | Breve descripción:  Calcula el pago por los días transcurridos |
| **En todos los casos, el pago es el precio de alquiler del vehículo por la cantidad de días especificadas** |  |
| **Precondición** | La encomienda debe existir. |
| **Debe existir un vehículo disponible.** |  |
| **Poscondición** | Se crea un envío. |
| **El envío queda en estado EN_ESPERA.** |  |
| **La encomienda se mantiene en estado REGISTRADA.** |  |

| Campo | Detalle |
|---|---|
| **Clase** | Sucursal |
| **Operación** | asignarVehiculo |
| **Breve descripción** | Asigna uno de los vehículos disponibles para entregar una encomienda |
| **Precondición** | El vehículo debe estar disponible |
| **Poscondición** |  |

| Campo | Detalle |
|---|---|
| **Clase** | Encomienda |
| **Operación** | calcularPesoTotal |
| **Breve descripción** | Calcula la suma acumulada del peso de cada paquete registrado en la encomienda |
| **Precondición** | Debe tener registrado al menos un paquete |
| **Poscondición** | Devuelve el peso total de todos los paquetes registrados en la encomienda |
