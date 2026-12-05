# PRÁCTICA · Tipo P3 · Ejercicio de Implementación: Hotel (HotelUES)

**Tipo de ejercicio:** `P3 – IMPLEMENTACIÓN` · Implementar un modelo validando multiplicidades máximas, formatos de código con `length`/`startsWith` y operaciones que devuelven boolean (se parece a *POO_P3_..._E2_Implementacion_...*, por ejemplo RitmoUES y CosechaUES).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta
- Duración sugerida: 35 minutos (en la práctica real, el ejercicio de implementación vale 50% de un examen de 70 minutos)
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías (salvo JUnit si desea probar). Proyectos que no compilen no serán calificados.

## Enunciado

Implemente el modelo que se presenta.

```mermaid
classDiagram
direction TB
namespace hoteles {
class Hotel {
    -nombre : String
    -ciudad : String
    +agregarHabitacion(codigo : String, tipo : TipoHabitacion, tarifaNoche : double) boolean
    +imprimirOcupacion() void
}
class Habitacion {
    -codigo : String
    -tipo : TipoHabitacion
    -tarifaNoche : double
    +reservar(huesped : Huesped, entrada : LocalDate, salida : LocalDate) boolean
}
class TipoHabitacion {
    <<enumeration>>
    SENCILLA
    DOBLE
    SUITE
}
}
namespace huespedes {
class Huesped {
    -dui : String
    -nombre : String
    -categoria : Categoria
}
class Categoria {
    <<enumeration>>
    REGULAR
    FRECUENTE
    VIP
}
}
namespace estadias {
class Estadia {
    -entrada : LocalDate
    -salida : LocalDate
    -monto : double
    +Estadia(habitacion : Habitacion, huesped : Huesped, entrada : LocalDate, salida : LocalDate)
    +calcularMonto() double
}
}
class HotelUES {
    +main(args : String[])$ void
}
Hotel "1" *-- "0..8" Habitacion
Habitacion -- "0..*" Estadia
Huesped *-- "0..*" Estadia
Huesped ..> Categoria
Habitacion ..> TipoHabitacion
HotelUES ..> Hotel : usa paquete hoteles
HotelUES ..> Huesped : usa paquete huespedes
HotelUES ..> Estadia : usa paquete estadias
```

El modelo que se presenta permite registrar las estadías de los huéspedes en las habitaciones de un hotel. Todos los atributos de todas las clases son obligatorios. Debe implementar el modelo validando las multiplicidades. Para las clases en las que no se especifique un constructor en el modelo, identifique e implemente, cuando sea necesario, los constructores requeridos para validar las multiplicidades. Tome en cuenta que sus constructores deben recibir como parámetro únicamente los atributos que se especifican como obligatorios en el modelo y los necesarios para validar las multiplicidades. También debe tener en cuenta que las habitaciones se agregan al hotel a través del método agregarHabitacion de la clase Hotel, y que la reservación se realiza a través del método reservar de la clase Habitacion, que crea la estadía y la registra tanto en la habitación como en el huésped. Si la fecha de salida no es posterior a la de entrada, o si las fechas se traslapan con una estadía ya registrada en la habitación, la estadía no debe crearse. Todas las clases deben estar encapsuladas. Utilice excepciones para lanzar al método main de la clase HotelUES los errores de incumplimiento de multiplicidades y precondiciones de las operaciones. El método main debe capturar las excepciones y mostrar los errores. A continuación se detalla la especificación de algunas de las operaciones de la API del modelo.

| Campo | Detalle |
|---|---|
| **Clase** | Hotel |
| **Operación** | agregarHabitacion |
| **Breve descripción** | Valida que el hotel tenga menos de 8 habitaciones.<br>Valida que el código de la habitación tenga exactamente 5 caracteres y comience con "H-". Utilice los métodos length y startsWith de la clase String:<br>int caracteres = codigo.length();<br>boolean prefijo = codigo.startsWith("H-");<br>Si se cumplen las validaciones, crea la habitación con el código, el tipo y la tarifa por noche recibidos y la agrega a la lista de habitaciones del hotel. |
| **Precondición** | El hotel tiene menos de 8 habitaciones. El código tiene 5 caracteres y comienza con "H-" |
| **Poscondición** | Habitación agregada al hotel. Devuelve true si se agregó y false en caso contrario |

| Campo | Detalle |
|---|---|
| **Clase** | Habitacion |
| **Operación** | reservar |
| **Breve descripción** | Valida que la fecha de salida sea posterior a la fecha de entrada. Utilice el método isAfter de la clase LocalDate:<br>boolean valida = salida.isAfter(entrada);<br>Valida que las fechas no se traslapen con ninguna estadía ya registrada en la habitación (hay traslape si entrada < salidaExistente y salida > entradaExistente).<br>Si se cumplen las validaciones, crea la estadía y la registra en la habitación y en el huésped. |
| **Precondición** | Salida posterior a entrada. Sin traslape con estadías existentes |
| **Poscondición** | Estadía registrada en la habitación y en el huésped. Devuelve true si se registró y false en caso contrario |

| Campo | Detalle |
|---|---|
| **Clase** | Estadia |
| **Operación** | Constructor |
| **Breve descripción** | Asigna la habitación, el huésped, la entrada y la salida.<br>Calcula el monto a pagar a través del método calcularMonto. |
| **Precondición** | No hay |
| **Poscondición** | Objeto estadía creado con el monto a pagar |

| Campo | Detalle |
|---|---|
| **Clase** | Estadia |
| **Operación** | calcularMonto |
| **Breve descripción** | El monto base es la cantidad de noches (días entre entrada y salida, use ChronoUnit.DAYS.between) por la tarifa por noche de la habitación.<br>Si la habitación es SUITE, se agregan $20.00 por cada noche.<br>Si el huésped es FRECUENTE se aplica un descuento del 5 % sobre el monto acumulado; si es VIP, del 15 %.<br>Por ejemplo, 3 noches en una SUITE con tarifa de $100.00 para un huésped VIP: 3 × 100 = 300; 300 + 3 × 20 = 360; 360 − 15 % = $306.00. |
| **Precondición** | No hay |
| **Poscondición** | Devuelve el monto a pagar |

| Campo | Detalle |
|---|---|
| **Clase** | Hotel |
| **Operación** | imprimirOcupacion |
| **Breve descripción** | Muestra el nombre del hotel.<br>Por cada habitación muestra: código, tipo, y por cada estadía el nombre del huésped, entrada, salida y monto.<br>Al final muestra el total facturado (suma de los montos de todas las estadías) y la cantidad de habitaciones sin estadías. |
| **Precondición** | No hay |
| **Poscondición** | Datos requeridos mostrados en pantalla |
