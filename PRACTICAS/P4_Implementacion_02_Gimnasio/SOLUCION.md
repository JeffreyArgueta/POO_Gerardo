# Solución paso a paso: Gimnasio (rutinas y sesiones)

Tipo **P4 – abstracta + clase intermedia** (como Evaluaciones). Paquete `poo.gimnasio`, código en `src/main/java/poo/gimnasio/`.

## 1. Leer el diagrama

| Clase | Qué es | Pista |
|---|---|---|
| `Rutina` | abstracta | `registrarSesion` y `toString` comunes; `#caloriasEstimadas` protegido |
| `RutinaCardio`, `RutinaFuerza` | hijas | herencia |
| `Sesion` | clase intermedia | `Rutina -- 0..* Sesion -- Atleta`: guarda las calorías |
| `Atleta` | entidad | guarda sus sesiones y suma las calorías |

La diferencia con el ejercicio del salón: `Atleta` tiene un método de acumulación, `calcularCaloriasTotales()`.

## 2. Orden de escritura

1. `Atleta`. 2. `Sesion`. 3. `Rutina`. 4. `RutinaCardio`. 5. `RutinaFuerza`. 6. `MainGimnasio`.

## 3. Decisiones clave

### `registrarSesion` en `Rutina`
Valida primero (`"El atleta no existe"`, `"Las calorías deben ser mayores o igual a 0"`), luego crea la `Sesion` y la agrega a la lista de la rutina **y** del atleta.

### `registrarSesionFuerza` en `RutinaFuerza`
```java
double caloriasTotales = usaPesas
        ? caloriasBase * (1 - FACTOR_CARGA) + caloriasCarga * FACTOR_CARGA
        : caloriasBase;
registrarSesion(atleta, caloriasTotales);
```
- `FACTOR_CARGA = 0.25` es constante.
- Valida atleta y las **dos** calorías antes de calcular, y delega en `registrarSesion` con una sola llamada.
- FUER1 (sin pesas) 350 y 500 da 350. FUER2 (con pesas) 400 y 200 da `400*0.75 + 200*0.25 = 350`.

### `calcularCaloriasTotales` en `Atleta`
Suma `sesion.getCalorias()` de todas las sesiones con un `for-each`. En el Main: 320 + 480 + 350 + 350 = **1500.0**.

### `toString` encadenado
`Rutina`: `Nombre: X, Calorias estimadas: Y`. `RutinaCardio` agrega `, Distancia: 5.0 km`; `RutinaFuerza` agrega `, Usa pesas: false`. Ojo: en el `toString` no lleva tilde ("Calorias"), pero en los mensajes de excepción sí ("calorías").

## 4. El Main

Mismo patrón de siempre: objetos, casos válidos, casos inválidos con `try/catch`, recorrido final y, al final, el total de calorías del atleta.

## 5. Pruebas

`GimnasioTest` (10 tests): incluye una prueba específica de `calcularCaloriasTotales`.

## 6. Comandos para ver el resultado

Requisitos: JDK 25 y Maven. Ejecuta todo **desde la carpeta de este ejercicio** (donde está `pom.xml`).

```bash
mvn compile                 # compila el código
mvn test                    # corre las pruebas unitarias
mvn compile exec:java       # ejecuta el Main e imprime la salida esperada
```

Para ver solo la salida del programa: `mvn -q compile exec:java`. Compárala con la sección **Salida esperada** del `README.md`: debe ser idéntica (la solución se verificó así). Los avisos `WARNING: sun.misc.Unsafe...` de Maven con JDK 25 se pueden ignorar. Para entregar, ejecuta `mvn clean` y comprime la carpeta.

## 7. Cómo estudiarlo

1. Lee el diagrama del `README.md` e intenta dibujar las clases en papel.
2. Escribe tú las clases sin mirar y compara con `src/main/java`.
3. Cambia una fórmula y mira qué test falla.
