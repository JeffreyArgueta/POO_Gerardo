# POO115 · 3ª Práctica Evaluada · Ejercicio 1: Diseño de clases (50%)

**Jueves, 23 de octubre de 2026, 13:10 p.m.** · Turno (según archivo): 1310 · Clave Impar

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 70 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Los diagramas UML deben ser realizados en un solo proyecto de Astah Community. El archivo Astah debe tener como nombre su número de carnet
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0 en el problema.
- Debe entregar el diagrama de Astah y el proyecto de código fuente en una sola carpeta comprimida que debe tener como nombre su número de carnet.

## Enunciado

Para el problema que se le presenta, elabore el Diagrama de secuencia del caso de uso Registrar orden, encontrando las operaciones (métodos) de las clases del modelo y de las clases controladoras.

```mermaid
flowchart LR
actor["«actor»<br>Recepcionista"]
a(["Consultar vehículos"])
b(["Mantener vehículo"])
c(["Registrar orden de servicio"])
d(["Consultar repuestos"])
actor --- a
actor --- c
b -. "«extend»" .-> a
d -. "«extend»" .-> c
```

Al momento de registrar una orden de servicio, el recepcionista digitará la placa del vehículo. El sistema deberá validarla y, en caso de que la placa sea válida, mostrar la marca, el modelo y el propietario del vehículo encontrado y crear la orden de servicio. Para agregar repuestos a la orden se debe consultar el repuesto; esto se realiza a través del caso de uso Consultar repuestos.

Al seleccionar el repuesto, el recepcionista indicará la cantidad requerida. El sistema verificará que la existencia del repuesto sea suficiente para cubrir esa cantidad. Si la existencia es suficiente, agrega el repuesto a la orden, calcula el subtotal (precio por cantidad) y descuenta la cantidad de la existencia del repuesto; si no lo es, muestra el mensaje “Existencia insuficiente”. Este proceso se repite por cada repuesto que se agregue a la orden. Al finalizar, el recepcionista registrará la orden; el sistema calculará el total de la orden (suma de los subtotales) y la guardará. Dado que el caso de uso Registrar orden de servicio tiene como precondición haber iniciado sesión, se puede conocer el empleado que registra la orden a través del usuario que ha iniciado sesión. Las clases del modelo tendrán la responsabilidad de almacenar y consultar los datos correspondientes. Todas las operaciones de consulta serán estáticas, por lo que no requieren crear objetos para su ejecución. Las operaciones de almacenamiento sí requieren la creación de objetos para su ejecución.

```mermaid
classDiagram
direction LR
class Vehiculo {
    -placa : String
    -marca : String
    -modelo : String
    -anio : int
    -propietario : String
}
class OrdenServicio {
    -numero : String
    -fecha : LocalDate
    -total : double
}
class Repuesto {
    -codigo : String
    -nombre : String
    -precio : double
    -existencia : int
}
class Usuario {
    -nombreUsuario : String
    -clave : String
}
class Empleado {
    -codigo : String
    -nombre : String
    -cargo : String
}
class DetalleOrden {
    -cantidad : int
    -subtotal : double
}
Vehiculo "1" -- "0..*" OrdenServicio
Empleado "1" -- "0..*" OrdenServicio
Usuario "0..1" -- "1" Empleado
OrdenServicio "0..*" -- "1..*" Repuesto : DetalleOrden ▶
DetalleOrden .. OrdenServicio : clase asociación con Repuesto
```
