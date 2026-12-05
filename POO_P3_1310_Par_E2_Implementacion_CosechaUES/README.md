# POO115 · 3ª Práctica Evaluada · Ejercicio 2: Implementación de clases (50%)

**Jueves, 23 de octubre de 2026, 13:10 p.m.** · Turno (según archivo): 1310 · Clave Par

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 70 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Los diagramas UML deben ser realizados en un solo proyecto de Astah Community. El archivo Astah debe tener como nombre su número de carnet
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0 en el problema.
- Debe entregar el diagrama de Astah y el proyecto de código fuente en una sola carpeta comprimida que debe tener como nombre su número de carnet.

## Enunciado

Implemente el modelo que se presenta.

```mermaid
classDiagram
direction LR
namespace beneficios {
class Beneficio {
    -nombre : String
    -precioQuintal : double
    -capacidad : double
    +recibir(lote : Lote, fecha : LocalDate, quintales : double) boolean
    +imprimirEntregas() void
}
class Entrega {
    -fecha : LocalDate
    -quintales : double
    -monto : double
    +Entrega(beneficio : Beneficio, lote : Lote, fecha : LocalDate, quintales : double)
    +calcularMonto() double
}
}
namespace productores {
class Productor {
    -dui : String
    -nombre : String
    -telefono : String
}
}
namespace fincas {
class Finca {
    -nombre : String
    -municipio : String
    +agregarLote(codigo : String, variedad : Variedad, altitud : int) boolean
}
class Lote {
    -codigo : String
    -variedad : Variedad
    -altitud : int
    -area : double
}
class Variedad {
    <<enumeration>>
    BOURBON
    PACAS
    PACAMARA
}
}
class CosechaUES {
    +main(args : String[])$ void
}
Beneficio *-- "0..*" Entrega
Lote -- "0..*" Entrega
Productor "1" -- "0..*" Finca
Finca "1" -- "0..5" Lote
Lote ..> Variedad
CosechaUES ..> Beneficio : usa paquete beneficios
CosechaUES ..> Productor : usa paquete productores
CosechaUES ..> Finca : usa paquete fincas
```

El modelo que se presenta permite registrar las entregas de café que los productores de una cooperativa realizan, desde los lotes de sus fincas, a los beneficios que procesan el grano.

Todos los atributos de todas las clases son obligatorios. Debe implementar el modelo validando las multiplicidades. Para las clases en las que no se especifique un constructor en el modelo, identifique e implemente, cuando sea necesario, los constructores requeridos para validar las multiplicidades. Tome en cuenta que sus constructores deben recibir como parámetro únicamente los atributos que se especifican como obligatorios en el modelo y los necesarios para validar las multiplicidades. También debe tener en cuenta que los lotes se agregan a la finca a través del método agregarLote de la clase Finca, y que la entrega de café se realiza a través del método recibir de la clase Beneficio, que crea la entrega y la registra tanto en el beneficio como en el lote. Al crear la entrega se debe calcular el monto a pagar. Si la fecha de la entrega está fuera de la temporada de cosecha (de octubre a marzo) o si el beneficio no tiene capacidad para recibir los quintales, la entrega no debe crearse. Todas las clases deben estar encapsuladas. Utilice excepciones para lanzar al método main de la clase CosechaUES los errores de incumplimiento de multiplicidades y precondiciones de las operaciones. El método main debe capturar las excepciones y mostrar los errores. A continuación se detalla la especificación de algunas de las operaciones de la API del modelo.

| Campo | Detalle |
|---|---|
| **Clase** | Finca |
| **Operación** | agregarLote |
| **Breve descripción** | Valida que la finca tenga menos de 5 lotes.<br>Valida que el código del lote tenga exactamente 4 caracteres y comience con "L-".<br>Utilice los métodos length y startsWith de la clase String:<br>int caracteres = codigo.length();<br>boolean prefijo = codigo.startsWith("L-");<br>Si se cumplen las validaciones, crea el lote con el código, la variedad y la altitud (en<br>metros sobre el nivel del mar) recibidos y lo agrega a la lista de lotes de la finca. |
| **Precondición** | La finca tiene menos de 5 lotes. El código del lote tiene 4 caracteres y comienza con<br>"L-" |
| **Poscondición** | Lote agregado a la finca. Devuelve true si se agregó el lote y false en caso contrario |

| Campo | Detalle |
|---|---|
| **Clase** | Beneficio |
| **Operación** | recibir |
| **Breve descripción** | Valida que la fecha de la entrega esté dentro de la temporada de cosecha, que va de<br>octubre a marzo. Utilice el método getMonthValue de la clase LocalDate:<br>int mes = fecha.getMonthValue(); //1 = enero, ..., 12 = diciembre<br>Valida que el beneficio tenga capacidad para recibir los quintales: la suma de los<br>quintales de las entregas ya recibidas más los quintales de la nueva entrega no deben<br>superar la capacidad del beneficio.<br>Si se cumplen las validaciones, crea la entrega y la registra en el beneficio y en el lote. |
| **Precondición** | La fecha está entre octubre y marzo. El beneficio tiene capacidad para recibir los<br>quintales |
| **Poscondición** | Entrega registrada en el beneficio y en el lote. Devuelve true si se registró la entrega y<br>false en caso contrario |

| Campo | Detalle |
|---|---|
| **Clase** | Entrega |
| **Operación** | Constructor |
| **Breve descripción** | Asigna el beneficio, el lote, la fecha y los quintales.<br>Calcula el monto a pagar a través del método calcularMonto. |
| **Precondición** | No hay |
| **Poscondición** | Objeto entrega creado con el monto a pagar |

| Campo | Detalle |
|---|---|
| **Clase** | Entrega |
| **Operación** | calcularMonto |
| **Breve descripción** | El monto base es la cantidad de quintales por el precio por quintal del beneficio.<br>Si la altitud del lote es de 1200 metros o más (café de estricta altura), el monto base<br>aumenta un 25 %.<br>Si la variedad del lote es PACAMARA, se agregan $10.00 por cada quintal.<br>Por ejemplo, 10 quintales de un lote PACAMARA a 1500 m, con precio de $160.00 por<br>quintal: 10 × 160 = 1600; 1600 + 25 % = 2000; 2000 + 10 × 10 = $2100.00. |
| **Precondición** | No hay |
| **Poscondición** | Devuelve el monto a pagar |

| Campo | Detalle |
|---|---|
| **Clase** | Beneficio |
| **Operación** | imprimirEntregas |
| **Breve descripción** | Muestra el nombre del beneficio.<br>Por cada entrega muestra: código del lote, variedad, nombre del productor, fecha,<br>quintales y monto pagado.<br>Al final muestra el total pagado (suma de los montos de todas las entregas) y la<br>capacidad disponible del beneficio (capacidad menos los quintales recibidos). |
| **Precondición** | No hay |
| **Poscondición** | Datos requeridos mostrados en pantalla |
