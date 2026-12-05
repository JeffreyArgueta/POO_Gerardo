# PRÁCTICA · Tipo P4 · Ejercicio de Implementación: Gimnasio (rutinas y sesiones)

**Tipo de ejercicio:** `P4 – IMPLEMENTACIÓN` · Herencia con clase abstracta + clase intermedia (`Sesion`) con relación bidireccional, fórmula con constante y un método de acumulación en la entidad (se parece a *POO_P4_..._E1_Implementacion_...*, por ejemplo Evaluaciones y Veterinaria).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta
- Duración sugerida: 60 minutos
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.

## Enunciado

Implemente el modelo que se le presenta según las especificaciones dadas. Tome en cuenta que debe reutilizar código cuando sea posible. Debe lanzar excepciones de tipo IllegalArgumentException cuando no se cumplan las precondiciones especificadas en el API.

```mermaid
classDiagram
direction LR
class Rutina {
    <<abstract>>
    -nombre : String
    #caloriasEstimadas : double
    +Rutina(nombre : String, caloriasEstimadas : double)
    +registrarSesion(atleta : Atleta, caloriasQuemadas : double) void
    +toString() String
}
class Sesion {
    -calorias : double
    +Sesion(calorias : double, atleta : Atleta, rutina : Rutina)
}
class RutinaFuerza {
    -FACTOR_CARGA : double = 0.25$
    -usaPesas : boolean
    +RutinaFuerza(usaPesas : boolean, nombre : String, caloriasEstimadas : double)
    +registrarSesionFuerza(atleta : Atleta, caloriasBase : double, caloriasCarga : double) void
    +toString() String
}
class RutinaCardio {
    -distanciaKm : double
    +RutinaCardio(distanciaKm : double, nombre : String, caloriasEstimadas : double)
    +toString() String
}
class Atleta {
    -nombre : String
    +Atleta(nombre : String)
    +calcularCaloriasTotales() double
}
class MainGimnasio {
    +main(args : String[])$ void
}
Rutina <|-- RutinaFuerza
Rutina <|-- RutinaCardio
Rutina -- "0..*" Sesion
Sesion "0..*" -- Atleta
```

## API del modelo

| Campo | Detalle |
|---|---|
| **Clase** | Rutina |
| **Operación** | registrarSesion |
| **Breve descripción** | Registra una sesión del atleta en la rutina con las calorías recibidas. Crea un objeto Sesion con las calorías, el atleta y la rutina, y lo agrega tanto a la lista de sesiones de la rutina como a la lista de sesiones del atleta. |
| **Precondición** | El atleta debe existir y las calorías deben ser mayores o iguales que 0. |
| **Poscondición** | La sesión queda registrada en la rutina y en el atleta. |

| Campo | Detalle |
|---|---|
| **Clase** | Rutina |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual de la rutina con su nombre y sus calorías estimadas. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre y las calorías estimadas. |

| Campo | Detalle |
|---|---|
| **Clase** | RutinaCardio |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual de la rutina de cardio con su nombre, calorías estimadas y distancia en kilómetros. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre, las calorías estimadas y la distancia. |

| Campo | Detalle |
|---|---|
| **Clase** | RutinaFuerza |
| **Operación** | registrarSesionFuerza |
| **Breve descripción** | Registra una sesión de fuerza para el atleta a partir de las calorías base y de las calorías de carga. Si la rutina usa pesas, las calorías totales se calculan como caloriasBase * (1 - FACTOR_CARGA) + caloriasCarga * FACTOR_CARGA. Si no usa pesas, las calorías totales son caloriasBase. El resultado se envía a registrarSesion para su registro. |
| **Precondición** | El atleta debe existir y las calorías (caloriasBase, caloriasCarga) deben ser mayores o iguales que 0. |
| **Poscondición** | La sesión de fuerza queda registrada en la rutina y en el atleta a través de registrarSesion. |

| Campo | Detalle |
|---|---|
| **Clase** | RutinaFuerza |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual de la rutina de fuerza con su nombre, calorías estimadas y si usa pesas. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre, las calorías estimadas y el indicador de pesas. |

| Campo | Detalle |
|---|---|
| **Clase** | Atleta |
| **Operación** | calcularCaloriasTotales |
| **Breve descripción** | Suma las calorías de todas las sesiones registradas del atleta. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve la suma de las calorías de sus sesiones. |

| Campo | Detalle |
|---|---|
| **Clase** | MainGimnasio |
| **Operación** | Main |
| **Breve descripción** | Crea un objeto Atleta con nombre "Marco"<br>Crea un objeto RutinaCardio con nombre "CARD1", 5 km de distancia y 300 calorías estimadas.<br>Crea un objeto RutinaCardio con nombre "CARD2", 8 km de distancia y 450 calorías estimadas.<br>Crea un objeto RutinaFuerza con nombre "FUER1", 400 calorías estimadas, que no usa pesas.<br>Crea un objeto RutinaFuerza con nombre "FUER2", 400 calorías estimadas, que sí usa pesas.<br>Ejecuta registrarSesion de CARD1 para el atleta con 320 calorías.<br>Ejecuta registrarSesion de CARD2 con null como atleta y 400 calorías<br>Ejecuta registrarSesion de CARD2 para el atleta con -10 calorías<br>Ejecuta registrarSesion de CARD2 para el atleta con 480 calorías.<br>Ejecuta registrarSesionFuerza de FUER1 para el atleta con caloriasBase = 350 y caloriasCarga = 500<br>Ejecuta registrarSesionFuerza de FUER2 con null como atleta, caloriasBase = 300 y caloriasCarga = 200<br>Ejecuta registrarSesionFuerza de FUER2 para el atleta con caloriasBase = 300 y caloriasCarga = -1<br>Ejecuta registrarSesionFuerza de FUER2 para el atleta con caloriasBase = 400 y caloriasCarga = 200.<br>Recorre la lista de sesiones del atleta e imprime, para cada sesión, los datos completos de la rutina y las calorías quemadas.<br>Imprime el total de calorías del atleta. |
| **Precondición** | Ninguna |
| **Poscondición** | Debe imprimirse en consola el resultado de cada caso válido y un mensaje confirmando la excepción capturada en el caso inválido |



## Salida esperada

```text
CARD1 registrada con 320 calorías
OK CARD2 atleta null -> excepción esperada: El atleta no existe
OK CARD2 calorías -10 -> excepción esperada: Las calorías deben ser mayores o igual a 0
CARD2 registrada con 480 calorías
FUER1 registrada con base 350 y carga 500 (sin pesas -> calorías = 350)
OK FUER2 atleta null -> excepción esperada: El atleta no existe
OK FUER2 carga -1 -> excepción esperada: Las calorías deben ser mayores o igual a 0
FUER2 registrada con base 400 y carga 200 (calorías = 400*0.75 + 200*0.25)

=== RECORRIDO DE SESIONES DEL ATLETA ===
Atleta: Marco | Cantidad de sesiones: 4
Rutina: Nombre: CARD1, Calorias estimadas: 300.0, Distancia: 5.0 km | Calorías quemadas: 320.0
Rutina: Nombre: CARD2, Calorias estimadas: 450.0, Distancia: 8.0 km | Calorías quemadas: 480.0
Rutina: Nombre: FUER1, Calorias estimadas: 400.0, Usa pesas: false | Calorías quemadas: 350.0
Rutina: Nombre: FUER2, Calorias estimadas: 400.0, Usa pesas: true | Calorías quemadas: 350.0
Total de calorías del atleta: 1500.0
```
