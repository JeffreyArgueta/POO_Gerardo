# POO115 · 4ª Práctica Evaluada · Ejercicio 1: Implementación de clases

**Jueves, 12 de noviembre de 2026, 13:30 p.m.** · Turno (según archivo): 1330 · Clave Par

## Indicaciones generales

- Desarrolle los ejercicios que se le presentan
- Duración de la práctica: 60 minutos que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual
- Su proyecto de código fuente debe ser realizado con Apache NetBeans, utilizando el gestor de dependencias Maven. No requiere el uso de librerías. El proyecto debe tener como nombre su número de carnet. Proyectos que no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.

## Enunciado

Implemente el modelo que se le presenta según las especificaciones dadas. Tome en cuenta que debe reutilizar código cuando sea posible. Debe lanzar excepciones de tipo IllegalArgumentException cuando no se cumplan las precondiciones especificadas en el API.

```mermaid
classDiagram
direction LR
class ServicioVeterinario {
    <<abstract>>
    -nombre : String
    #costoBase : double
    +ServicioVeterinario(nombre : String, costoBase : double)
    +registrarAtencion(mascota : Mascota, costoAtencion : double) void
    +toString() String
}
class Atencion {
    -costo : double
    +Atencion(costo : double, mascota : Mascota, servicio : ServicioVeterinario)
}
class Cirugia {
    -PORCENTAJE_ANESTESIA : double = 0.4$
    -requiereAnestesia : boolean
    +Cirugia(requiereAnestesia : boolean, nombre : String, costoBase : double)
    +registrarCirugia(mascota : Mascota, costoProcedimiento : double, costoAnestesia : double) void
}
class Consulta {
    -duracionMinutos : int
    +Consulta(duracionMinutos : int, nombre : String, costoBase : double)
}
class Mascota {
    -nombre : String
    +Mascota(nombre : String)
}
class MainVeterinaria {
    +main(args : String[])$ void
}
ServicioVeterinario <|-- Cirugia
ServicioVeterinario <|-- Consulta
ServicioVeterinario -- "0..*" Atencion
Atencion "0..*" -- Mascota
```

## API del modelo

| Campo | Detalle |
|---|---|
| **Clase** | ServicioVeterinario |
| **Operación** | registrarAtencion |
| **Breve descripción** | Registra una atención de la mascota en el servicio veterinario con el costo recibido. Crea un objeto Atencion<br>con el costo, la mascota y el servicio, y lo agrega tanto a la lista de atenciones del servicio como a la lista de<br>atenciones de la mascota. |
| **Precondición** | La mascota debe existir y el costo debe ser mayor o igual que 0. |
| **Poscondición** | La atención queda registrada en el servicio y en la mascota. |

| Campo | Detalle |
|---|---|
| **Clase** | ServicioVeterinario |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual del servicio veterinario con su nombre y su costo base. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre y el costo base. |

| Campo | Detalle |
|---|---|
| **Interfaz** | Consulta |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual de la consulta con su nombre, costo base y duración en minutos |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre, el costo base y la duración. |

| Campo | Detalle |
|---|---|
| **Interfaz** | Cirugia |
| **Operación** | registrarCirugia |
| **Breve descripción** | Registra una cirugía para la mascota a partir del costo del procedimiento y del costo de la anestesia. Si la cirugía<br>requiere anestesia, el costo total se calcula como costoProcedimiento * (1 - PORCENTAJE_ANESTESIA) +<br>costoAnestesia * PORCENTAJE_ANESTESIA. Si la cirugía no requiere anestesia, el costo total es<br>costoProcedimiento. El costo resultante se envía a registrarAtencion para su registro |
| **Precondición** | La mascota debe existir y los costos (costoProcedimiento, costoAnestesia) deben ser mayores o iguales que 0. |
| **Poscondición** | La atención de la cirugía queda registrada en el servicio y en la mascota a través de registrarAtencion. |

| Campo | Detalle |
|---|---|
| **Clase** | Cirugia |
| **Operación** | toString |
| **Breve descripción** | Devuelve una representación textual de la cirugía con su nombre, costo base y si requiere anestesia. |
| **Precondición** | Ninguna |
| **Poscondición** | Devuelve una cadena con el nombre, el costo base y el indicador de anestesia. |

| Campo | Detalle |
|---|---|
| **Interfaz** | MainVererinaria |
| **Operación** | Main |
| **Breve descripción** | Crea un objeto Mascota<br>Crea un objeto Consulta con nombre "CONS1", 30 minutos de duración y costo base 50.<br>Crea un objeto Consulta con nombre "CONS2", 30 minutos de duración y costo base 50.<br>Crea un objeto Cirugia con nombre "CIR1", costo base 200, que no requiere anestesia.<br>Crea un objeto Cirugia con nombre "CIR2", costo base 200, que sí requiere anestesia.<br>Ejecuta registrarAtencion de CONS1 para la mascota con costo 75.<br>Ejecuta registrarAtencion de CONS2 con null como mascota y costo 80<br>Ejecuta registrarAtencion de CONS2 para la mascota con costo -20<br>Ejecuta registrarAtencion de CONS2 para la mascota con costo 80.<br>Ejecuta registrarCirugia de CIR1 para la mascota con costoProcedimiento = 80 y costoAnestesia = 35<br>Ejecuta registrarCirugia de CIR2 con null como mascota, costoProcedimiento = 90 y costoAnestesia = 75<br>Ejecuta registrarCirugia de CIR2 para la mascota con costoProcedimiento = 100 y costoAnestesia = -2<br>Ejecuta registrarCirugia de CIR2 para la mascota con costoProcedimiento = 75 y costoAnestesia = 75.<br>Recorre la lista de atenciones de la mascota e imprime, para cada atención, los datos completos del servicio y<br>el costo obtenido. |
| **Precondición** | Ninguna |
| **Poscondición** | Debe imprimirse en consola el resultado de cada caso válido y un mensaje confirmando la excepción capturada<br>en el caso inválido |

```text
CONS1 registrado con costo 75
OK CONS2 mascota null -> excepción esperada: La mascota no existe
OK CONS2 costo -20 -> excepción esperada: El costo debe ser mayor o igual a 0
CONS2 registrado con costo 80
CIR1 registrado con procedimiento 80 y anestesia 35 (sin anestesia -> costo = 80)
OK CIR2 mascota null -> excepción esperada: La mascota no existe
OK CIR2 anestesia -2 -> excepción esperada: Los costos deben ser mayores o igual a 0
CIR2 registrado con procedimiento 75 y anestesia 75 (costo = 75*0.6 + 75*0.4 = 75)

=== RECORRIDO DE ATENCIONES DE LA MASCOTA ===
Mascota: Firulais | Cantidad de atenciones: 4
Servicio: Nombre: CONS1, Costo base: 50.0, Duracion: 30 min | Costo obtenido: 75.0
Servicio: Nombre: CONS2, Costo base: 50.0, Duracion: 30 min | Costo obtenido: 80.0
Servicio: Nombre: CIR1, Costo base: 200.0, Requiere anestesia: false | Costo obtenido: 80.0
Servicio: Nombre: CIR2, Costo base: 200.0, Requiere anestesia: true | Costo obtenido: 75.0
```
