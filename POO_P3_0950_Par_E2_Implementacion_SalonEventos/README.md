# POO115 · 3ª Práctica Evaluada · Ejercicio 2: Implementación de clases (50%)

**Jueves, 23 de octubre de 2026, 9:50 a.m.** · Turno (según archivo): 0950 · Clave Par

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 70 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Los diagramas UML deben ser realizados en un solo proyecto de Astah Community. El archivo Astah debe tener como nombre su número de carnet
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0 en el problema.
- Debe entregar el diagrama de Astah y el proyecto de código fuente en una sola carpeta comprimida que debe tener como nombre su número de carnet.

## Enunciado

```mermaid
classDiagram
direction LR
namespace reservas {
class Reserva {
    -fechaEvento : Date «obligatorio»
    -horaInicio : LocalTime «obligatorio»
    -montoTotal : double
    -tipoEvento : TipoEvento «obligatorio»
    -cantidadPersonas : int
    +calcularCosto() double
}
}
namespace eventos {
class Salon {
    -codigo : String «obligatorio»
    -nombre : String «obligatorio»
    -cupo : int «obligatorio»
    -disponible : boolean «obligatorio»
}
class Evento {
    -codigo : int «obligatorio»
    -nombre : String «obligatorio»
    -tipoEvento : TipoEvento «obligatorio»
    -inscripciones : int
    +validarCupo() boolean
}
class TipoEvento {
    <<enumeration>>
    SOCIAL
    CORPORATIVO
    ACADEMICO
}
}
namespace clientes {
class Cliente {
    -dui : String «obligatorio»
    -nombre : String «obligatorio»
    -telefono : String «obligatorio»
}
}
class SalonEventos {
    +main(args : String[])$ void
}
Salon -- "0..*" Evento
Reserva "0..*" o-- Evento
Cliente *-- "0..*" Reserva
Evento ..> TipoEvento
Reserva ..> TipoEvento
SalonEventos ..> Evento : usa paquete eventos
SalonEventos ..> Reserva : usa paquete reservas
SalonEventos ..> Cliente : usa paquete clientes
```

El modelo que se presenta permite la gestión y reserva de salones para eventos. Todos los atributos son opcionales, excepto aquellos que tienen la restricción {obligatorio}. Debe implementar el modelo validando las multiplicidades. Para las clases en las que no se especifique un constructor en el modelo, identifique e implemente cuando sea necesario los constructores requeridos para validar las multiplicidades. Tome en cuenta que sus constructores deben recibir como parámetro únicamente los atributos que se especifican como obligatorios en el modelo y los necesarios para validar las multiplicidades. Al momento de crear la Reserva, debe verificar que el salón esté disponible y que la cantidad de asistentes no supere el cupo del salón. Si el salón no está disponible o supera la capacidad, debe lanzarse una excepción para que el objeto no sea creado y cambiar el estado del salón de disponible a false. Todas las clases deben estar encapsuladas. Utilice excepciones para lanzar al método main de la clase SalonEventos los errores de incumplimiento de multiplicidades, capacidad y precondiciones de las operaciones El método main debe capturar las excepciones y mostrar los errores. A continuación, se detalla la especificación de algunas de las operaciones de la API del modelo.

| Campo | Detalle |
|---|---|
| **Clase** | Reserva |
| **Operación** | Constructor |
| **Breve descripción** | Valida que el salón esté disponible y valida que haya cupo suficiente.<br>Si la reserva se realiza con éxito, cambia el estado del salón a no disponible<br>Se calcula el pago a realizar en función de las horas reservadas y el tipo de evento. |
| **Precondición** | No hay |
| **Postcondición** | Objeto Reserva instanciado, estado del salón modificado y datos requeridos mostrados en<br>pantalla. Si no hay disponibilidad o se excede la capacidad, lanza una excepción. |

| Campo | Detalle |
|---|---|
| **Clase** | Reserva |
| **Operación** | calcularPago |
| **Breve descripción** | Calcula el costo del servicio multiplicando la tarifa por hora del salón según el tipo de evento<br>(CORPORATIVO = $10, SOCIAL = $20, ACADEMICO = $30), por la cantidad de personas para las<br>que se está realizando la reserva. |
| **Precondición** |  |
| **Poscondición** | Devuelve el monto total a cobrar o el monto del recargo. |

| Campo | Detalle |
|---|---|
| **Clase** | Evento |
| **Operación** | validarCupo |
| **Breve descripción** | Valida que las inscripciones no sobrepasen el cupo del salón.<br>Si las inscripciones ya realizadas + el cupo solicitado en la reserva es mayor que el cupo del<br>salón, devuelve false. Si no, devuelve true |
| **Precondición** |  |
| **Poscondición** |  |

Utilice el método main de la clase SaloEventos para probar su implementación.
