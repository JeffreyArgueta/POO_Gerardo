# POO115 · 3ª Práctica Evaluada · Ejercicio 1: Diseño de clases (50%)

**Jueves, 23 de octubre de 2026, 13:10 p.m.** · Turno (según archivo): 1310 · Clave Par

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 70 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Los diagramas UML deben ser realizados en un solo proyecto de Astah Community. El archivo Astah debe tener como nombre su número de carnet
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0 en el problema.
- Debe entregar el diagrama de Astah y el proyecto de código fuente en una sola carpeta comprimida que debe tener como nombre su número de carnet.

## Enunciado

Para el problema que se le presenta, elabore el Diagrama de secuencia del caso de uso Registrar donación, encontrando las operaciones (métodos) de las clases del modelo y de las clases controladoras.

```mermaid
flowchart LR
actor["«actor»<br>Voluntario"]
a(["Consultar donantes"])
b(["Mantener donante"])
c(["Registrar donación"])
d(["Consultar productos"])
actor --- a
actor --- c
b -. "«extend»" .-> a
d -. "«extend»" .-> c
```

Al momento de registrar una donación, el voluntario digitará el DUI del donante. El sistema deberá validarlo y, en caso de que el DUI sea válido, mostrar el nombre del donante encontrado y crear la donación. Para agregar productos a la donación se debe consultar el producto; esto se realiza a través del caso de uso Consultar productos. Al seleccionar el producto, el voluntario indicará la cantidad donada y la fecha de vencimiento. El sistema verificará que la vigencia del producto sea suficiente, es decir, que entre la fecha actual y la fecha de vencimiento haya al menos los días de vigencia mínima definidos para el producto. Si la vigencia es suficiente, agrega el producto a la donación y aumenta la existencia del producto en la cantidad donada; si no lo es, muestra el mensaje “Producto próximo a vencer”. Este proceso se repite por cada producto que se agregue a la donación. Al finalizar, el voluntario registrará la donación y el sistema la guardará. Dado que el caso de uso Registrar donación tiene como precondición haber iniciado sesión, se puede conocer el voluntario que registra la donación a través del usuario que ha iniciado sesión. Las clases del modelo tendrán la responsabilidad de almacenar y consultar los datos correspondientes. Todas las operaciones de consulta serán estáticas, por lo que no requieren crear objetos para su ejecución. Las operaciones de almacenamiento sí requieren la creación de objetos para su ejecución. Modele los flujos alternativos que sean necesarios.

```mermaid
classDiagram
direction LR
class Donante {
    -dui : String
    -nombre : String
    -telefono : String
    -correo : String
}
class Donacion {
    -numero : String
    -fecha : LocalDate
}
class Producto {
    -codigo : String
    -nombre : String
    -unidadMedida : String
    -existencia : int
    -diasVigenciaMinima : int
}
class Usuario {
    -nombreUsuario : String
    -clave : String
}
class Voluntario {
    -codigo : String
    -nombre : String
    -telefono : String
}
class DetalleDonacion {
    -cantidad : int
    -fechaVencimiento : LocalDate
}
Donante "1" -- "0..*" Donacion
Voluntario "1" -- "0..*" Donacion
Usuario "0..1" -- "1" Voluntario
Donacion "0..*" -- "1..*" Producto : DetalleDonacion ▶
DetalleDonacion .. Donacion : clase asociación con Producto
```
