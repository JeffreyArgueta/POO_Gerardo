# POO115 · 3ª Práctica Evaluada · Ejercicio 2: Implementación de clases (50%)

**Jueves, 23 de octubre de 2026, 15:40 p.m.** · Turno (según archivo): 1530 · Clave Impar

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
namespace personas {
class Asegurado {
    -docIdentidad : String
    -nombre : String
}
}
namespace seguros {
class Poliza {
    -numero : int
    -fechaEmision : LocalDate
    -prima : double
}
class TipoCobertura {
    RESPONSABILIDAD_CIVIL
    TERCEROS_COMPLETO
    TODO_RIESGO
}
class CoberturaPoliza {
    -primaBase : double
    -mesesVigencia : int
    +calcularRecargoPorEdad() double
    +calcularPrima() double
}
}
namespace vehiculos {
class Vehiculo {
    -marca : String
    -placa : String
    -anio : int
    +getEdad() int
}
}
class MainSeguros {
    +operation1(args : int[])$ void
}
Poliza "0..*" -- Asegurado
Poliza *-- "0..*" CoberturaPoliza
CoberturaPoliza "0..1" -- Vehiculo
CoberturaPoliza ..> TipoCobertura
MainSeguros ..> Asegurado : usa paquete personas
MainSeguros ..> Poliza : usa paquete seguros
MainSeguros ..> Vehiculo : usa paquete vehiculos
```

El modelo que se presenta permite gestionar Seguros de vehículo. Todos los atributos de todas las clases son obligatorios. Debe implementar el modelo validando las multiplicidades. Para las clases en las que no se especifique un constructor en el modelo, identifique e implemente, cuando sea necesario, los constructores requeridos para validar las multiplicidades. Tome en cuenta que sus constructores deben recibir como parámetro únicamente los atributos que se especifican como obligatorios en el modelo y los necesarios para validar las multiplicidades. Todas las clases deben estar encapsuladas. Utilice excepciones para lanzar al método main de la clase MainSeguros los errores de incumplimiento de multiplicidades y precondiciones de las operaciones. El método main debe capturar las excepciones y mostrar los errores. A continuación se detalla la especificación de algunas de las operaciones de la API del modelo.

| Campo | Detalle |
|---|---|
| **Clase** | CoberturaPoliza |
| **Operación** | calcularRecargo por edad |
| **Breve descripción** | Calcula un recargo sobre la prima base según la edad del vehículo. Si la edad es mayor a 10 años, el<br>recargo es del 15 % de la prima base. Si la edad es mayor a 5 años, el recargo es del 8 % de la prima base.<br>En caso contrario, el recargo es 0. |
| **Precondición** |  |
| **Poscondición** |  |

| Campo | Detalle |
|---|---|
| **Clase** | Poliza |
| **Operación** | Constructor |
| **Breve descripción** | Asigna el número, la fecha de emisión, los datos del asegurado y la cobertura. Crea el vehículo a partir de<br>la placa, la marca y el año recibidos Calcula la prima a pagar a través del método calcularPrima. |
| **Precondición** |  |
| **Poscondición** | Objeto póliza creado con su vehículo y prima calculada |
| **** | Clase:   Poliza |
| **** | Operación:   calcularPrima |
| **Breve descripción** | Breve descripción:  Calcula la prima de la póliza sumando a la prima base de la cobertura el recargo por edad del vehículo. |
| **Para obtener la edad del vehículo se usa el año actual recibido como parámetro y el método getEdad de** |  |
| **la clase Vehiculo.** |  |
| **** | Precondición: |
| **** | Poscondición: |

| Campo | Detalle |
|---|---|
| **Clase** | Vehiculo |
| **Operación** | getEdad |
| **Breve descripción** | Devuelve la edad del vehículo calculada como la diferencia entre el año actual recibido y el año del<br>vehículo.<br>LocalDate.now().getYear() – año del vehículo |
| **Precondición** |  |
| **Poscondición** |  |
