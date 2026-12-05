# Solución paso a paso: Gestor de proyectos (GestorProyectos)

Paquetes: `personas` (`Empleado`), `proyectos` (`Proyecto`, `Tarea`), `asignaciones` (`Participacion`, `Equipo`). Main: `GestorProyectos` (sin paquete).

## 1. Leer el diagrama

| Relación | Qué implica |
|---|---|
| `Empleado -- Proyecto : Participacion` (clase asociación) | `Participacion` une un empleado y un proyecto y lleva `fechaAsignacion` y `horas` |
| `Empleado -- Empleado : Equipo` (clase asociación) | `Equipo` modela jefe y subordinados |
| `Proyecto "1" *-- "1..*" Tarea` | un proyecto tiene **al menos una tarea** |
| `Tarea .. EstadoTarea : enum anidado` | enum **dentro** de `Tarea` |

## 2. Orden de escritura

1. `Empleado` y `Tarea` (con su enum).
2. `Proyecto` (necesita una `Tarea`).
3. `Participacion` y `Equipo`.
4. `GestorProyectos`.

## 3. Decisiones clave

### Constructores = multiplicidades
- `Proyecto(codigo, nombre, tareaInicial)`: la tarea inicial es obligatoria (`1..*`); si es `null`, lanza excepción. `agregarTarea` añade más.
- `Participacion(fechaAsignacion, horas, empleado, proyecto)`: valida `horas >= 0` (precondición del enunciado), empleado y proyecto; se registra en `empleado.getParticipaciones()` y `proyecto.getParticipaciones()`.
- `Equipo(nombre, jefe, fechaInicio)`: exactamente la firma del diagrama; `fechaFin` queda para `setFechaFin` (se valida que no sea anterior al inicio).

### Cálculos
- `Participacion.calcularCosto()` = `horas * empleado.getPagoHora()`.
- `Proyecto.calcularTotalHoras()` = suma de horas de sus participaciones.
- `Proyecto.calcularCosto()` = suma de `calcularCosto()` de sus participaciones (reutiliza el método de cada participación).

### `Equipo`: una interpretación
El diagrama dice "0..* subordinados / 1 jefe" pero el constructor solo recibe el jefe. Se modeló el `Equipo` como un grupo con **un jefe** y una lista de **subordinados** que se agregan con `agregarSubordinado` (no puede ser el jefe ni estar repetido). Cada `Empleado` guarda los equipos que lidera y en los que está integrado.

### Nota del enunciado
Menciona la clase `RadioExpress` para las excepciones; es un residuo de otro ejercicio. Aquí las excepciones llegan a `GestorProyectos.main`.

## 4. El Main

Crea empleados y un proyecto con dos tareas, tres participaciones (80 horas, costo $1000: 40×12.5 + 30×10 + 10×20), una participación con horas negativas y otra sin empleado, y un equipo con dos subordinados (probando equipo sin jefe y jefe como subordinado).

## 5. Pruebas

`GestorProyectosTest`: tarea obligatoria, enlaces, costos, casos inválidos y reglas del equipo.

## Comandos para ver el resultado

Requisitos: JDK 25 y Maven. Ejecuta todo **desde la carpeta de este ejercicio** (donde está `pom.xml`).

```bash
mvn compile                 # compila el código
mvn test                    # corre las pruebas unitarias
mvn compile exec:java       # ejecuta el Main e imprime los casos de prueba
```

Para ver solo la salida del programa: `mvn -q compile exec:java`. Los avisos `WARNING: sun.misc.Unsafe...` de Maven con JDK 25 se pueden ignorar. Para entregar, ejecuta `mvn clean` y comprime la carpeta.

## Estructura

Los paquetes son los *namespaces* del diagrama; la clase principal está sin paquete (no aparece en ningún namespace) y es la clase de `exec.mainClass` del `pom.xml`. Las pruebas están en `src/test/java`.
