# Solución paso a paso: Veterinaria

Paquete `poo.veterinaria`. Ruta del código: `src/main/java/poo/veterinaria/`.

## 1. Leer el diagrama

| Clase | Qué es | Pista |
|---|---|---|
| `ServicioVeterinario` | abstracta | lógica común: `registrarAtencion` y `toString` |
| `Consulta`, `Cirugia` | hijas | herencia (`<\|--`) |
| `Atencion` | clase intermedia | `Servicio -- 0..* Atencion -- Mascota`: lleva su propio dato (`costo`) |
| `Mascota` | entidad | guarda sus atenciones |

`#costoBase` es `protected`; `-PORCENTAJE_ANESTESIA ... = 0.4$` es una constante estática.

## 2. Orden recomendado de escritura

1. `Mascota` (nombre + `List<Atencion>`).
2. `Atencion` (solo datos y getters).
3. `ServicioVeterinario` (abstracta, con `registrarAtencion`).
4. `Consulta`.
5. `Cirugia` (`registrarCirugia`).
6. `MainVeterinaria`.

## 3. Decisiones clave

### `registrarAtencion` (el método base que todos reutilizan)
```java
if (mascota == null) throw new IllegalArgumentException("La mascota no existe");
if (costoAtencion < 0) throw new IllegalArgumentException("El costo debe ser mayor o igual a 0");
Atencion atencion = new Atencion(costoAtencion, mascota, this);
atenciones.add(atencion);              // lista del servicio
mascota.getAtenciones().add(atencion); // lista de la mascota
```
El mismo objeto `Atencion` va en **ambas** listas. Por eso `Atencion` guarda mascota y servicio: desde la atención se llega a los dos lados.

### `registrarCirugia` (reutiliza, no duplica)
```java
double costoTotal = requiereAnestesia
        ? costoProcedimiento * (1 - PORCENTAJE_ANESTESIA) + costoAnestesia * PORCENTAJE_ANESTESIA
        : costoProcedimiento;
registrarAtencion(mascota, costoTotal);
```
- Valida mascota y **ambos costos** al inicio (mensaje en plural: "Los costos deben ser mayores o igual a 0"). Es necesario validar aquí porque `registrarAtencion` solo vería el total ya calculado y no sabría que `costoAnestesia` era negativo.
- Calcula en una variable local y registra al final con **una sola llamada**.
- Ejemplos: CIR1 (sin anestesia) 80 y 35 da 80. CIR2 75 y 75 da `75*0.6 + 75*0.4 = 75`.

### `toString` encadenado
`ServicioVeterinario`: `Nombre: X, Costo base: Y`. `Consulta` agrega `, Duracion: 30 min`. `Cirugia` agrega `, Requiere anestesia: false`. Los textos coinciden carácter por carácter con la salida esperada, incluida la palabra `Duracion` sin tilde.

### Polimorfismo en el recorrido
`mascota.getAtenciones()` devuelve `Atencion`; `atencion.getServicio()` es un `ServicioVeterinario`, pero al imprimirlo se ejecuta el `toString` de `Consulta` o `Cirugia` según corresponda.

## 4. El Main

Mismo patrón: crear objetos, casos válidos con confirmación, casos inválidos dentro de `try/catch (IllegalArgumentException e)` con `OK`/`ERROR`, y recorrido final con `for-each`. La mascota se llama "Firulais" porque así aparece en la salida esperada.

## 5. Pruebas (`VeterinariaTest`)

9 tests agrupados: instanciación, herencia, operaciones (cirugía con y sin anestesia), validaciones (mensaje + listas vacías) y relación bidireccional (la misma `Atencion` en servicio y mascota).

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
