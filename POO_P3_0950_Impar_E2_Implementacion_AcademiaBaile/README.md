# POO115 · 3ª Práctica Evaluada · Ejercicio 2: Implementación de clases (50%)

**Jueves, 23 de octubre de 2026, 9:50 a.m.** · Turno (según archivo): 0950 · Clave Impar

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 70 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Los diagramas UML deben ser realizados en un solo proyecto de Astah Community. El archivo Astah debe tener como nombre su número de carnet
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0 en el problema.
- Debe entregar el diagrama de Astah y el proyecto de código fuente en una sola carpeta comprimida que debe tener como nombre su número de carnet.

## Enunciado

Implemente el modelo que se presenta

```mermaid
classDiagram
direction LR
namespace clases {
class ClaseBaile {
    -codigo : String «obligatorio»
    -nombre : String «obligatorio»
    -cupos : int «obligatorio»
    -nivel : NivelBaile «obligatorio»
    -inscritos : int
    -duracion : int «obligatorio»
    +calcularCostoInscripcion() double
}
class NivelBaile {
    <<enumeration>>
    PRINCIPIANTE
    INTERMEDIO
    AVANZADO
}
class Instructor {
    -codigo : int «obligatorio»
    -nombre : String «obligatorio»
    -especialidad : String «obligatorio»
}
}
namespace inscripciones {
class Inscripcion {
    -fechaInscripcion : Date «obligatorio»
}
}
namespace alumnos {
class Alumno {
    -dui : String «obligatorio»
    -nombre : String «obligatorio»
    -apellido : String «obligatorio»
}
}
class DanceAcademy {
    +main(args : String[])$ void
}
ClaseBaile *--> "0..*" Inscripcion
ClaseBaile .. NivelBaile : enum anidado
ClaseBaile "0..*" -- "1" Instructor
Inscripcion "0..*" o--> Alumno
DanceAcademy ..> ClaseBaile : usa paquete clases
DanceAcademy ..> Inscripcion : usa paquete inscripciones
DanceAcademy ..> Alumno : usa paquete alumnos
```

El modelo que se presenta permite la gestión e inscripción de alumnos en clases de baile. Todos los atributos son opcionales, excepto aquellos que tienen la restricción {obligatorio}. Debe implementar el modelo validando las multiplicidades. Para las clases en las que no se especifique un constructor en el modelo, identifique e implemente, cuando sea necesario, los constructores requeridos para validar las multiplicidades.

Tome en cuenta que sus constructores deben recibir como parámetro únicamente los atributos que se especifican como obligatorios en el modelo y los necesarios para validar las multiplicidades. También debe tener en cuenta que al momento de crear la inscripción se debe validar que la clase de baile tenga cupo disponible respetando su capacidad máxima. Si la capacidad máxima ha sido alcanzada, debe lanzarse una excepción para que el objeto no sea creado. Todas las clases deben estar encapsuladas. Utilice excepciones para lanzar al método main de la clase DanceAcademy los errores de incumplimiento de multiplicidades y precondiciones de las operaciones. El método main debe capturar las excepciones y mostrar los errores. A continuación, se detalla la especificación de algunas de las operaciones de la API del modelo.

| Campo | Detalle |
|---|---|
| **Clase** | Inscripcion |
| **Operación** | Constructor |
| **Breve descripción** | Valida que la clase de baile tenga cupo disponible.<br>Si se realiza la inscripción, disminuye la cantidad de cupos disponibles en la clase de baile.<br>Se calcula el pago a realizar de acuerdo con el nivel especificado de la clase de baile y se muestra en<br>pantalla. |
| **Precondición** | No hay |
| **Poscondición** | Objeto Inscripcion creado.<br>Datos requeridos mostrados en pantalla. |

| Campo | Detalle |
|---|---|
| **Clase** | ClaseBaile |
| **Operación** | inscribirAlumno |
| **Breve descripción** | Incrementa en 1 la cantidad de alumnos inscritos en la clase.<br>Disminuye la cantidad de cupos disponibles de la clase de baile.<br>Calcula la diferencia entre los alumnos inscritos actuales y el cupo. Si la diferencia es menor que 0<br>(no hay cupo disponible), lanza una excepción indicando que no hay capacidad para la inscripción.<br>Si hay cupo disponible, instancia el objeto Inscripcion correspondiente.<br>Muestra el mensaje: "Inscripción realizada con éxito". |
| **Precondición** |  |
| **Poscondición** | Datos requeridos mostrados en pantalla. |

| Campo | Detalle |
|---|---|
| **Clase** | ClaseBaile |
| **Operación** | calcularCostoInscripcion |
| **Breve descripción** | Calcula el pago por el costo de la inscripción a la clase de baile.<br>En todos los casos, el pago es el precio base configurado (Principiante = $10, Intermedio = $20,<br>Avanzado = $30), más la duración en semanas * $5. |
| **Precondición** |  |
| **Poscondición** | Devuelve el monto total de la cuota o tarifa de inscripción. |

Utilice el método main de la clase DaceAcademy para probar su implementación.
