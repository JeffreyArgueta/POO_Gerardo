# Solución paso a paso: Proyectos

Paquete `poo.proyectos`. Ruta del código: `src/main/java/poo/proyectos/`.

## 1. Leer el diagrama

| Elemento | Qué es | Pista |
|---|---|---|
| `Priorizable` | interfaz | `<<interface>>`, solo la firma `asignarPrioridad(int)` |
| `Tarea` | abstracta | `calcularCostoFinal()*` es abstracto: cada hija lo define |
| `TareaDesarrollo`, `TareaDisenio` | hijas de `Tarea` | `TareaDisenio` además implementa `Priorizable` (`<\|..`) |
| `Proyecto` | contenedor | `Tarea "*" -- Proyecto`: tiene una `List<Tarea>` |

En Java: `class TareaDisenio extends Tarea implements Priorizable`.

## 2. Orden recomendado de escritura

1. `Priorizable`.
2. `Tarea` (abstracta).
3. `TareaDesarrollo`.
4. `TareaDisenio`.
5. `Proyecto`.
6. `MainProyectos`.

## 3. Decisiones clave

### Método abstracto y polimorfismo
`Tarea.calcularCostoFinal()` es abstracto, no tiene cuerpo. `Proyecto.calcularCostoTotal()` recorre `List<Tarea>` y llama `tarea.calcularCostoFinal()`; Java ejecuta la versión de cada hija. `Proyecto` no necesita saber qué tipo de tarea es.

### Costos
- Desarrollo: `costoBase * 1.15`. Constante `FACTOR_OVERHEAD`.
- Diseño: `costoBase * (1 + 0.05 * prioridad)`. Con prioridad 0 queda `costoBase * 1`, igual que el costo base, así que **no hace falta un `if`**.
- Respeta el orden exacto de la fórmula: `800 * (1 + 0.05*3)` da `919.9999999999999` (error normal de `double`, igual que en la salida esperada). Otra forma de escribirla podría dar `920.0` y no coincidir.

### `asignarPrioridad`: ¿excepción o silencio?
La descripción dice que si ya hay prioridad "la asignación no se realiza", pero la salida esperada imprime `Excepción esperada: No se puede asignar la prioridad` para el nivel 0 y para el nivel 2 (después del 3). Por eso se lanza `IllegalArgumentException` en ambos casos:
```java
if (prioridad > 0 || nivel < 1 || nivel > 5) throw new IllegalArgumentException("No se puede asignar la prioridad");
prioridad = nivel;
```
- Como lanza antes de modificar nada, la poscondición "si no se realiza, la prioridad no cambia" se cumple.
- `PRIORIDAD_MINIMA` y `PRIORIDAD_MAXIMA` son constantes.

### Otras piezas
- `agregarTarea(null)` lanza `"La tarea no existe"` antes de tocar la lista.
- `calcularCostoTotal` acumula en una variable local con un `for-each`. Suma `1150 + 1725 + 920 + 500`, que imprime `4295.0`.
- `toString`: `Tarea` imprime `Descripcion: X, Costo base: Y`; `TareaDisenio` agrega `, Prioridad: 3`. `TareaDesarrollo` no sobrescribe nada porque no tiene atributos propios.
- En el Main, `"Proyecto: " + proyecto` produce `Proyecto: Proyecto: Redisenio App...` (el prefijo repetido está en la salida esperada).

## 4. El Main

Sigue las secciones de la salida (`=== calcularCostoFinal ===`, `=== asignarPrioridad ===`, `=== proyecto y polimorfismo ===`). Cada caso con excepción va en `try/catch` e imprime `ERROR` si no se lanzó.

## 5. Pruebas (`ProyectosTest`)

Cubren cálculo de costos, `Priorizable`, el rechazo de niveles 0 y 6, el rechazo de una segunda asignación, `agregarTarea(null)` y `calcularCostoTotal`.

## 6. Comandos para ver el resultado

Requisitos: JDK 25 y Maven. Ejecuta todo **desde la carpeta de este ejercicio** (donde está `pom.xml`).

```bash
mvn compile                 # compila el código
mvn test                    # corre las pruebas unitarias (9 tests en verde)
mvn compile exec:java       # ejecuta el Main e imprime la salida esperada
```

Para ver solo la salida del programa, sin los avisos de Maven: `mvn -q compile exec:java`.

Para entregar: borra la carpeta `target/` (`mvn clean`) y comprime la carpeta. En NetBeans: *File > Open Project* y selecciona esta carpeta.

## 7. Cómo estudiarlo

1. Lee el diagrama del `README.md` e intenta dibujar las clases en papel.
2. Escribe tú las clases sin mirar y compara con `src/main/java`.
3. Cambia una fórmula en el código y mira qué test falla.
