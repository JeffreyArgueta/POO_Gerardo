# Solución paso a paso: Taller mecánico (servicios y vehículos)

Tipo **P4 – abstracta + clase intermedia** (como Veterinaria y Gimnasio). Paquete `poo.taller`, código en `src/main/java/poo/taller/`.

## 1. Leer el diagrama

| Clase | Qué es | Pista |
|---|---|---|
| `Servicio` | abstracta | `registrarIntervencion` y `toString` comunes; `#costoEstimado` protegido |
| `ServicioRevision`, `ServicioReparacion` | hijas | herencia |
| `Intervencion` | clase intermedia | `Servicio -- 0..* Intervencion -- Vehiculo`: guarda el costo |
| `Vehiculo` | entidad | guarda sus intervenciones y suma el gasto |

Igual que el gimnasio: `Vehiculo` tiene un método de acumulación, `calcularGastoTotal()`.

## 2. Orden de escritura

1. `Vehiculo`. 2. `Intervencion`. 3. `Servicio`. 4. `ServicioRevision`. 5. `ServicioReparacion`. 6. `MainTaller`.

## 3. Decisiones clave

### `registrarIntervencion` en `Servicio`
Valida primero (`"El vehículo no existe"`, `"El costo debe ser mayor o igual a 0"`), luego crea la `Intervencion` y la agrega a la lista del servicio **y** del vehículo.

### `registrarReparacion` en `ServicioReparacion`
```java
double costoTotal = usaRepuestosImportados
        ? manoObra + repuestos * (1 + RECARGO_IMPORTADO)
        : manoObra + repuestos;
registrarIntervencion(vehiculo, costoTotal);
```
- `RECARGO_IMPORTADO = 0.10` es constante.
- Valida el vehículo y los **dos** costos antes de calcular, y delega en `registrarIntervencion` con una sola llamada.
- REP1 (sin importados) 80 y 100 da 180. REP2 (con importados) 80 y 100 da `80 + 100*1.10 = 190.0`.

### `calcularGastoTotal` en `Vehiculo`
Suma `intervencion.getCosto()` con un `for-each`. En el Main: 25 + 40 + 180 + 190 = **435.0**.

### `toString` encadenado
`Servicio`: `Nombre: X, Costo estimado: Y`. `ServicioRevision` agrega `, Kilometraje: 50000`; `ServicioReparacion` agrega `, Usa repuestos importados: false`. El mensaje de costo negativo es el mismo para `costo`, `manoObra` y `repuestos`.

## 4. El Main

Mismo patrón de siempre: objetos, casos válidos, casos inválidos con `try/catch`, recorrido final y, al final, el gasto total del vehículo.

## 5. Pruebas

`TallerTest` (10 tests): incluye una prueba específica de `calcularGastoTotal`, ambas fórmulas de reparación y la relación bidireccional.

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
