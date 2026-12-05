# POO115 · 3ª Práctica Evaluada · Ejercicio 1: Diseño de clases (50%)

**Jueves, 23 de octubre de 2026, 14:20 p.m.** · Turno (según archivo): 1420 · Clave Impar

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 70 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Los diagramas UML deben ser realizados en un solo proyecto de Astah Community. El archivo Astah debe tener como nombre su número de carnet
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0 en el problema.
- Debe entregar el diagrama de Astah y el proyecto de código fuente en una sola carpeta comprimida que debe tener como nombre su número de carnet.

## Enunciado

Para el problema que se le presenta, elabore el Diagrama de secuencia del caso de uso Registrar prestamo, encontrando las operaciones (métodos) de las clases del modelo y de las clases controladoras.

```mermaid
flowchart LR
actor["«actor»<br>UsuarioBiblioteca"]
a(["Registrar prestamo"])
b(["Consultar historial de préstamos"])
actor --- a
actor --- b
```

Cuando un usuario solicita un préstamo, el sistema registrará el préstamo con los datos del usuario y la fecha del préstamo (fecha actual). También el sistema le mostrará el título de todos los libros disponibles en la biblioteca. Y así el usuario podrá seleccionar el libro que desea prestar, y además podrá seleccionar la fecha que devolverá el libro. Cuando el usuario seleccione el libro y la fecha de devolución, el sistema busca el libro y selecciona un ejemplar disponible para agregarlo al préstamo, y además se establece en el préstamo la fecha de devolución del libro. Finalmente, el sistema le solicita al usuario que confirme el préstamo presionando el botón guardar. Un usuario puede tener varios préstamos simultáneamente, y en cada préstamo solo se presta un libro.

Dado que el caso de uso Registrar orden de servicio tiene como precondición haber iniciado sesión, se puede conocer el Usuario de la biblioteca que registra la orden a través del usuario que ha iniciado sesión. Las clases del modelo tendrán la responsabilidad de almacenar y consultar los datos correspondientes. Todas las operaciones de consulta serán estáticas, por lo que no requieren crear objetos para su ejecución. Las operaciones de almacenamiento sí requieren la creación de objetos para su ejecución.

```mermaid
classDiagram
direction LR
class Usuario {
    -identificador : String
    -nombres : String
    -apellidos : String
    -correoElectronico : String
    -esEstudiante : boolean
}
class Prestamo {
    -fecha : LocalDate
    -fechaLimite : LocalDate
    +Prestamo()
}
class Devolucion {
    -fecha : LocalDate
}
class Multa {
    -diasRetraso : int
    -monto : double
}
class Ejemplar {
    -numero : int
    -estado : EstadoEjemplar
}
class Libro {
    -codigo : String
    -titulo : String
    -isbn : String
    -año : String
}
class Autor {
    -identificador : String
    -nombre : String
}
Usuario "1" -- "0..*" Prestamo
Prestamo "1" -- "0..1" Devolucion
Devolucion "1" -- "0..1" Multa
Prestamo "0..1" -- "1" Ejemplar
Ejemplar "1..*" -- "1" Libro
Libro "0..*" -- "1..*" Autor
```
