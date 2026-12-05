# POO115 · 3ª Práctica Evaluada · Ejercicio 2: Implementación de clases (50%)

**Jueves, 23 de octubre de 2026, 14:20 p.m.** · Turno (según archivo): 1420 · Clave Par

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
class Empleado {
    -dui : String
    -nombre : String
    -pagoHora : double
}
}
namespace proyectos {
class Proyecto {
    -codigo : String
    -nombre : String
    +calcularTotalHoras() int
    +toString() String
}
class Tarea {
    -codigo : String
    -descripcion : String
    -estado : EstadoTarea
}
class EstadoTarea {
    <<enumeration>>
    PENDIENTE
    EN_PROCESO
    COMPLETADA
    CANCELADA
}
}
namespace asignaciones {
class Participacion {
    -fechaAsignacion : LocalDate
    -horas : int
    +calcularCosto() double
}
class Equipo {
    -nombre : String
    -fechaInicio : LocalDate
    -fechaFin : LocalDate
    +Equipo(nombre : String, jefe : Empleado, fechaInicio : LocalDate) Equipo
}
}
class GestorProyectos {
    +main(args : String[]) void
}
Empleado "1" -- "1" Proyecto : Participacion ▶
Participacion "0..*" .. Empleado : clase asociación
Empleado "0..* subordinados" -- "1 jefe" Empleado : Equipo ▶
Equipo "1" .. Empleado : clase asociación
Proyecto "1" *-- "1..*" Tarea
Tarea .. EstadoTarea : enum anidado
GestorProyectos ..> Empleado : usa paquete personas
GestorProyectos ..> Proyecto : usa paquete proyectos
GestorProyectos ..> Participacion : usa paquete asignaciones
```

El modelo que se presenta permite gestionar los proyectos de una empresa. Todos los atributos de todas las clases son obligatorios. Debe implementar el modelo validando las multiplicidades. Para las clases en las que no se especifique un constructor en el modelo, identifique e implemente, cuando sea necesario, los constructores requeridos para validar las multiplicidades. Tome en cuenta que sus constructores deben recibir como parámetro únicamente los atributos que se especifican como obligatorios en el modelo y los necesarios para validar las multiplicidades. Todas las clases deben estar encapsuladas. Utilice excepciones para lanzar al método main de la clase RadioExpress los errores de incumplimiento de multiplicidades y precondiciones de las operaciones. El método main debe capturar las excepciones y mostrar los errores. A continuación se detalla la especificación de algunas de las operaciones de la API del modelo.

| Campo | Detalle |
|---|---|
| **Clase** | Proyecto |
| **Operación** | calcularTotalHoras |
| **Breve descripción** | Calcula la suma de la cantidad de horas de cada participación asociadas con el proyecto |
| **Precondición** | Ninguna |
| **Poscondición** | Retorna la suma de horas de todas las participaciones del proyecto |

| Campo | Detalle |
|---|---|
| **Clase** | Participacion |
| **Operación** | calcularCosto |
| **Breve descripción** | Calcula el costo de la participación de un empleado en un proyecto, multiplicando las horas de la<br>participación y el pago por hora del empleado. |
| **Precondición** | horas >= 0 y empleado asociado válido |
| **Poscondición** | retorna horas * pagoHora del empleado. |

| Campo | Detalle |
|---|---|
| **Clase** | Proyecto |
| **Operación** | calcularCosto |
| **Breve descripción** | El costo del proyecto se calcula sumando el costo de cada participación asociada con el proyecto. |
| **Precondición** | Ninguna |
| **Poscondición** | retorna la suma del costo de todas las participaciones del proyecto. |
