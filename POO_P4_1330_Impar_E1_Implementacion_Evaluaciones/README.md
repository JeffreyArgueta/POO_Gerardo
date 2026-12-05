# POO115 · 4ª Práctica Evaluada · Ejercicio 1: Implementación de clases

**Jueves, 12 de noviembre de 2026, 13:30 p.m.** · Turno (según archivo): 1330 · Clave Impar

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 60 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.

## Enunciado

Implemente el modelo que se le presenta según las especificaciones dadas. Tome en cuenta que debe reutilizar código cuando sea posible. Debe lanzar excepciones de tipo IllegalArgumentException cuando no se cumplan las precondiciones especificadas en el API.

```mermaid
classDiagram
direction LR
class Evaluacion {
    <<abstract>>
    -nombre : String
    #ponderacion : double
    +Evaluacion(nombre : String, ponderacion : double)
    +calificar(alumno : Alumno, notaEvaluacion : double) void
    +toString() String
}
class Nota {
    -nota : double
    +Nota(nota : double, alumno : Alumno, evaluacion : Evaluacion)
}
class Proyecto {
    -PORCENTAJE_DEFENSA : double = 0.4$
    -requiereDefensa : boolean
    +Proyecto(requiereDefensa : boolean, nombre : String, ponderacion : double)
    +calificarProyecto(alumno : Alumno, notaDocumento : double, notaDefensa : double) void
    +toString() String
}
class ExamenParcial {
    -preguntas : int
    +ExamenParcial(preguntas : int, nombre : String, ponderacion : double)
    +toString() String
}
class Alumno {
    -nombre : String
    +Alumno(nombre : String)
}
class MainEvaluaciones {
    +main(args : String[])$ void
}
Evaluacion <|-- Proyecto
Evaluacion <|-- ExamenParcial
Evaluacion -- "0..*" Nota
Nota "0..*" -- Alumno
```

## API del modelo

| Campo | Detalle |
|---|---|
| **Clase** | Evaluacion |
| **Operación** | calificar |
| **Breve descripción** | Califica a un alumno en la evaluación con la nota recibida. |
| **Precondición** | El alumno debe existir y la nota debe ser mayor o igual que 0 |
| **Poscondición** | La nota queda registrada en la evaluación y en el alumno. |

| Campo | Detalle |
|---|---|
| **Clase** | Evaluacion |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual de la evaluación con su nombre y su ponderación. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre y la ponderación. |

| Campo | Detalle |
|---|---|
| **Clase** | ExamenParcial |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del examen parcial con su nombre, ponderación y cantidad de preguntas. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre, la ponderación y la cantidad de preguntas |

| Campo | Detalle |
|---|---|
| **Clase** | Proyecto |
| **Operación** | calificarProyecto |
| **Breve descripción** | Califica un proyecto a un alumno a partir de la nota del documento y la nota de la defensa. Si el proyecto<br>requiere defensa, la nota del proyecto se calcula como notaDocumento * (1 - PORCENTAJE_DEFENSA) +<br>notaDefensa * PORCENTAJE_DEFENSA. Si el proyecto no requiere defensa, la nota del proyecto es<br>notaDocumento (la nota de defensa se ignora). La nota resultante debe enviarse para calificación. |
| **Precondición** | El alumno debe existir y la nota debe ser mayor o igual que 0 |
| **Poscondición** | La nota del proyecto queda registrada en la evaluación y en el alumno a través de calificar. |

| Campo | Detalle |
|---|---|
| **Clase** | Proyecto |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del proyecto con su nombre, ponderación y si requiere defensa. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre, la ponderación y el indicador de defensa. |

| Campo | Detalle |
|---|---|
| **Clase** | MainEvaluaciones |
| **Operación** | Main |
| **Breve descripción** | Crea un objeto Alumno<br>Crea un objeto ExamenParcial con nombre PARC1, con 20% de ponderación y 20 preguntas<br>Crea un objeto ExamenParcial con nombre PARC2, con 20% de ponderación y 20 preguntas<br>Crea un objeto Proyecto con nombre PROY1, con 30% de ponderación que no requiere defensa<br>Crea un objeto Proyecto con nombre PROY2, con 30% de ponderación que requiere defensa<br>Califica PARC1 para el alumno con nota 7.5<br>Califica PARC2 enviando null como alumno con nota 8.0<br>Califica PARC2 para el alumno con nota -2<br>Califica PARC2 para el alumno con nota 8.0<br>Califica PROY1 para el alumno con notas 3.5 en la defensa y 8.0 en el documento.<br>Califica PROY2 enviando null como alumno con nota 7.5 en la defensa y 9.0 en el documento<br>Califica PROY2 para el alumno con nota -2 en la defensa, y 10 en el documento<br>Califica PROY2 para el alumno con nota 7.5 en la defensa y 7.5 en el documento<br>Recorre las notas del alumno e imprime los datos completos de la evaluación según su tipo, y la nota obtenida<br>en cada uno. |
| **Precondición** | Ninguna |
| **Poscondición** | Debe imprimirse en consola el resultado de cada caso válido y un mensaje confirmando la excepción capturada<br>en el caso inválido |

## Salida esperada

```text
PARC1 calificado con 7.5
OK PARC2 alumno null -> excepción esperada: El alumno no existe
OK PARC2 nota -2 -> excepción esperada: Las notas deben ser mayores o igual a 0
PARC2 calificado con 8.0
PROY1 calificado con documento 8.0 y defensa 3.5 (sin defensa -> nota = 8.0)
OK PROY2 alumno null -> excepción esperada: El alumno no existe
OK PROY2 defensa -2 -> excepción esperada: Las notas deben ser mayores o igual a 0
PROY2 calificado con documento 7.5 y defensa 7.5 (nota = 7.5*0.6 + 7.5*0.4 = 7.5)

=== RECORRIDO DE NOTAS DEL ALUMNO ===
Alumno: Ana | Cantidad de notas: 4
Evaluación: Nombre: PARC1, Ponderacion: 0.2, Preguntas: 20 | Nota obtenida: 7.5
Evaluación: Nombre: PARC2, Ponderacion: 0.2, Preguntas: 20 | Nota obtenida: 8.0
Evaluación: Nombre: PROY1, Ponderacion: 0.3, Requiere defensa: false | Nota obtenida: 8.0
Evaluación: Nombre: PROY2, Ponderacion: 0.3, Requiere defensa: true | Nota obtenida: 7.5
```
