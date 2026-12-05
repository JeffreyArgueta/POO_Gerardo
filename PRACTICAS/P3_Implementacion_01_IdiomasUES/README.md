# PRÁCTICA · Tipo P3 · Ejercicio de Implementación: Academia de idiomas (IdiomasUES)

**Tipo de ejercicio:** `P3 – IMPLEMENTACIÓN` · Implementar un modelo validando multiplicidades, con paquetes (*namespaces*), enum anidado y excepciones capturadas en el `main` (se parece a *POO_P3_..._E2_Implementacion_...*, por ejemplo AcademiaBaile).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta
- Duración sugerida: 35 minutos (en la práctica real, el ejercicio de implementación vale 50% de un examen de 70 minutos)
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías (salvo JUnit si desea probar). Proyectos que no compilen no serán calificados.

## Enunciado

Implemente el modelo que se presenta.

```mermaid
classDiagram
direction LR
namespace cursos {
class CursoIdioma {
    -codigo : String «obligatorio»
    -nombre : String «obligatorio»
    -cupoMaximo : int «obligatorio»
    -nivel : Nivel «obligatorio»
    -matriculados : int
    -semanas : int «obligatorio»
    +calcularCostoMatricula() double
}
class Nivel {
    <<enumeration>>
    BASICO
    INTERMEDIO
    AVANZADO
}
class Profesor {
    -codigo : int «obligatorio»
    -nombre : String «obligatorio»
    -idioma : String «obligatorio»
}
}
namespace matriculas {
class Matricula {
    -fechaMatricula : Date «obligatorio»
}
}
namespace estudiantes {
class Estudiante {
    -dui : String «obligatorio»
    -nombre : String «obligatorio»
    -apellido : String «obligatorio»
    -activo : boolean «obligatorio»
}
}
class IdiomasUES {
    +main(args : String[])$ void
}
CursoIdioma *--> "0..*" Matricula
CursoIdioma .. Nivel : enum anidado
CursoIdioma "0..*" -- "1" Profesor
Matricula "0..*" o--> Estudiante
IdiomasUES ..> CursoIdioma : usa paquete cursos
IdiomasUES ..> Matricula : usa paquete matriculas
IdiomasUES ..> Estudiante : usa paquete estudiantes
```

El modelo que se presenta permite la gestión y matrícula de estudiantes en cursos de idiomas. Todos los atributos son opcionales, excepto aquellos que tienen la restricción {obligatorio}. Debe implementar el modelo validando las multiplicidades. Para las clases en las que no se especifique un constructor en el modelo, identifique e implemente, cuando sea necesario, los constructores requeridos para validar las multiplicidades.

Tome en cuenta que sus constructores deben recibir como parámetro únicamente los atributos que se especifican como obligatorios en el modelo y los necesarios para validar las multiplicidades. También debe tener en cuenta que al momento de crear la matrícula se debe validar que el estudiante esté activo y que el curso tenga cupo disponible respetando su cupo máximo. Si el estudiante no está activo o el cupo máximo ha sido alcanzado, debe lanzarse una excepción para que el objeto no sea creado. Todas las clases deben estar encapsuladas. Utilice excepciones para lanzar al método main de la clase IdiomasUES los errores de incumplimiento de multiplicidades y precondiciones de las operaciones. El método main debe capturar las excepciones y mostrar los errores. A continuación se detalla la especificación de algunas de las operaciones de la API del modelo.

| Campo | Detalle |
|---|---|
| **Clase** | Matricula |
| **Operación** | Constructor |
| **Breve descripción** | Valida que el estudiante esté activo.<br>Valida que el curso tenga cupo disponible.<br>Si se realiza la matrícula, incrementa en 1 la cantidad de matriculados del curso y agrega la matrícula a la lista del curso.<br>Se calcula el pago a realizar de acuerdo con el nivel del curso y se muestra en pantalla. |
| **Precondición** | No hay |
| **Poscondición** | Objeto Matricula creado.<br>Datos requeridos mostrados en pantalla. |

| Campo | Detalle |
|---|---|
| **Clase** | CursoIdioma |
| **Operación** | matricularEstudiante |
| **Breve descripción** | Crea la matrícula del estudiante en el curso para la fecha recibida.<br>Muestra el mensaje: "Matrícula realizada con éxito". |
| **Precondición** | El estudiante existe y está activo; el curso tiene cupo |
| **Poscondición** | Matrícula creada y registrada en el curso. |

| Campo | Detalle |
|---|---|
| **Clase** | CursoIdioma |
| **Operación** | calcularCostoMatricula |
| **Breve descripción** | Calcula el pago por la matrícula al curso.<br>En todos los casos, el pago es el precio base según el nivel (Básico = $15, Intermedio = $25, Avanzado = $35), más la duración en semanas * $4. |
| **Precondición** |  |
| **Poscondición** | Devuelve el monto total a pagar. |

Utilice el método main de la clase IdiomasUES para probar su implementación: cree un profesor, dos cursos, tres estudiantes (uno inactivo), realice matrículas válidas y pruebe los casos inválidos (curso lleno, estudiante inactivo, estudiante null y curso sin profesor).
