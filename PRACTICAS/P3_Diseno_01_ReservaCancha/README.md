# PRÁCTICA · Tipo P3 · Ejercicio de Diseño: Registrar reserva de cancha

**Tipo de ejercicio:** `P3 – DISEÑO` · Diagrama de secuencia con clases controladoras y clases del modelo (se parece a *POO_P3_..._E1_Diseno_...*).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta
- Duración sugerida: 35 minutos (en la práctica real, el ejercicio de diseño vale 50% de un examen de 70 minutos)
- Los diagramas UML se realizan en un proyecto de Astah Community (o, para practicar, en Mermaid/papel)

## Enunciado

Para el problema que se le presenta, elabore el Diagrama de secuencia del caso de uso Registrar reserva, encontrando las operaciones (métodos) de las clases del modelo y de las clases controladoras.

```mermaid
flowchart LR
actor["«actor»<br>Recepcionista"]
a(["Consultar clientes"])
b(["Mantener cliente"])
c(["Registrar reserva"])
d(["Consultar canchas"])
actor --- a
actor --- c
b -. "«extend»" .-> a
d -. "«extend»" .-> c
```

Al momento de registrar una reserva, el recepcionista digitará el DUI del cliente. El sistema deberá validarlo y, en caso de que el DUI sea válido, mostrar el nombre y el teléfono del cliente encontrado y crear la reserva. Si el cliente no se encuentra registrado, mostrará el mensaje "Cliente no encontrado". Para agregar canchas a la reserva se debe consultar la cancha; esto se realiza a través del caso de uso Consultar canchas.

Al seleccionar la cancha, el recepcionista indicará la fecha, la hora de inicio y la cantidad de horas. El sistema verificará que la cancha esté disponible en ese horario. Si está disponible, agrega la cancha a la reserva y calcula el subtotal (tarifa por hora multiplicada por la cantidad de horas); si no lo está, muestra el mensaje "Cancha no disponible en ese horario". Este proceso se repite por cada cancha que se agregue a la reserva. Al finalizar, el recepcionista registrará la reserva; el sistema calculará el total de la reserva (suma de los subtotales) y la guardará. Dado que el caso de uso Registrar reserva tiene como precondición haber iniciado sesión, se puede conocer el empleado que registra la reserva a través del usuario que ha iniciado sesión. Las clases del modelo tendrán la responsabilidad de almacenar y consultar los datos correspondientes. Todas las operaciones de consulta serán estáticas, por lo que no requieren crear objetos para su ejecución. Las operaciones de almacenamiento sí requieren la creación de objetos para su ejecución. Modele los flujos alternativos que sean necesarios.

```mermaid
classDiagram
direction LR
class Cliente {
    -dui : String
    -nombre : String
    -telefono : String
}
class Reserva {
    -numero : String
    -fecha : LocalDate
    -total : double
}
class Cancha {
    -codigo : String
    -nombre : String
    -tipo : String
    -tarifaHora : double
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
class DetalleReserva {
    -fechaUso : LocalDate
    -horaInicio : LocalTime
    -horas : int
    -subtotal : double
}
Cliente "1" -- "0..*" Reserva
Empleado "1" -- "0..*" Reserva
Usuario "0..1" -- "1" Empleado
Reserva "0..*" -- "1..*" Cancha : DetalleReserva ▶
DetalleReserva .. Reserva : clase asociación con Cancha
```
