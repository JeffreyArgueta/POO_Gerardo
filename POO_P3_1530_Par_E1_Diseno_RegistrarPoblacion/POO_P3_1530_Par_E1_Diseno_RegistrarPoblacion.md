# POO115 · 3ª Práctica Evaluada · Ejercicio 1: Diseño de clases (50%)

**Jueves, 23 de octubre de 2026, 15:40 p.m.** · Turno (según archivo): 1530 · Clave Par

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 70 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Los diagramas UML deben ser realizados en un solo proyecto de Astah Community. El archivo Astah debe tener como nombre su número de carnet
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0 en el problema.
- Debe entregar el diagrama de Astah y el proyecto de código fuente en una sola carpeta comprimida que debe tener como nombre su número de carnet.

## Enunciado

Para el problema que se le presenta, elabore el Diagrama de secuencia del caso de uso Registrar población, encontrando las operaciones (métodos) de las clases del modelo y de las clases controladoras.

```mermaid
flowchart LR
actor["«actor»<br>Supervisor"]
a(["Registrar escuela"])
b(["Registrar población"])
actor --- a
b -. "«extend»" .-> a
```

Al registrar la población de la escuela previamente seleccionada, el supervisor deberá seleccionar el nivel educativo que desea ingresar e indicar la cantidad de estudiantes inscritos en ese nivel en ese centro educativo. Agregará tantas poblaciones por nivel como sea necesario.

Las clases del modelo tendrán la responsabilidad de almacenar y consultar los datos correspondientes. Todas las operaciones de consulta serán estáticas, por lo que no requieren crear objetos para su ejecución. Las operaciones de almacenamiento sí requieren la creación de objetos para su ejecución.

```mermaid
classDiagram
direction LR
class Escuela {
    -codigo : String
    -nombre : String
    -direccion : String
}
class Poblacion {
    -cantidad : int
}
class NivelEducativo {
    -codigo : String
    -nombre : String
}
class Departamento {
    -codigo : String
    -nombre : String
}
class Municipio {
    -codigo : String
    -nombre : String
}
class Distrito {
    -codigo : String
    -nombre : String
}
Escuela -- NivelEducativo : Poblacion ▶
Poblacion .. Escuela : clase asociación con NivelEducativo
Escuela "0..*" -- Distrito
Departamento -- "1..*" Municipio
Municipio -- "1..*" Distrito
```
