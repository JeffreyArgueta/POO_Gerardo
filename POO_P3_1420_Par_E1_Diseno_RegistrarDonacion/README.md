# POO115 · 3ª Práctica Evaluada · Ejercicio 1: Diseño de clases (50%)

**Jueves, 23 de octubre de 2026, 14:20 p.m.** · Turno (según archivo): 1420 · Clave Par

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
actor["«actor»<br>Empleado"]
a(["Registrar encomienda"])
b(["Registrar entrega"])
actor --- a
actor --- b
```

Cuando un empleado desea registrar una encomienda, el sistema solicita identificar al remitente. Para ello, se ejecuta el caso de uso Buscar Cliente. Luego, el sistema solicita identificar al destinatario. Para ello, también se ejecuta el caso de uso Buscar Cliente. Una vez identificado el remitente y el destinatario, el sistema crea una nueva encomienda con un número de guía generado por el sistema, el remitente, el destinatario, la fecha de registro y estado “REGISTRADA”.

La encomienda puede estar compuesta por uno o varios paquetes. Por cada paquete agregado, el sistema solicita el número, contenido y peso, y luego traslada los datos a la encomienda para que cree el objeto correspondiente y lo incorpore a la lista de paquetes de la encomienda. El empleado podrá repetir este proceso tantas veces como sea necesario hasta completar todos los paquetes que forman parte de la encomienda. Cuando ya no existan más paquetes por registrar, el sistema confirmar los datos de la encomienda y presionar el botón guardar. Las clases del modelo tendrán la responsabilidad de almacenar y consultar los datos correspondientes. Todas las operaciones de consulta serán estáticas, por lo que no requieren crear objetos para su ejecución. Las operaciones de almacenamiento sí requieren la creación de objetos para su ejecución. Modele los flujos alternativos que sean necesarios.

```mermaid
classDiagram
direction LR
class Cliente {
    -identificador : String
    -nombre : String
    -telefono : String
    -correoElectronico : String
    -direccion : String
}
class Sucursal {
    -codigo : String
    -nombre : String
    -direccion : String
    -telefono : String
}
class Encomienda {
    -numeroGuia : String
    -fechaRegistro : LocalDate
    -fechaSalida : LocalDate
    -fechaEntrega : LocalDate
    -estado : String
}
class Paquete {
    -numero : int
    -contenido : String
    -pesoKg : double
}
Cliente "0..*" -- "1" Sucursal
Cliente "1 remitente" -- "1 destinatario" Cliente : Encomienda ▶
Cliente .. "0..*" Encomienda : clase asociación
Encomienda "1" *-- "1..*" Paquete : paquetes
```
