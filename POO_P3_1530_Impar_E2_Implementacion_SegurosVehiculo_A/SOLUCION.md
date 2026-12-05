# Solución paso a paso: Seguros de vehículo, versión A (MainSeguros)

Paquetes: `personas` (`Asegurado`), `seguros` (`Poliza`, `CoberturaPoliza`, `TipoCobertura`), `vehiculos` (`Vehiculo`). Main: `MainSeguros` (sin paquete).

## 1. Leer el diagrama (diferencia con la versión B)

| Relación | Qué implica |
|---|---|
| `Poliza "0..*" -- Asegurado` | la póliza exige un asegurado; el asegurado guarda sus pólizas |
| `Poliza *-- 0..* CoberturaPoliza` | **una póliza puede tener varias coberturas** (lista) |
| `CoberturaPoliza "0..1" -- Vehiculo` | **cada cobertura conoce su vehículo** (0 o 1) |

(En la versión B, la póliza tiene exactamente una cobertura y un vehículo.)

## 2. Orden de escritura

1. `Vehiculo`, `TipoCobertura`, `Asegurado`.
2. `CoberturaPoliza`.
3. `Poliza`.
4. `MainSeguros`.

## 3. Decisiones clave

### `Vehiculo.getEdad`
`anioActual - anio`. Se dejan dos versiones: `getEdad(int anioActual)` (determinista, ideal para pruebas) y `getEdad()` con `LocalDate.now().getYear()`, que es la que muestra el enunciado.

### `CoberturaPoliza`
- `calcularRecargoPorEdad(edad)`: edad > 10 → 15 % de la prima base; edad > 5 → 8 %; si no, 0. Los límites están en constantes. Atención a los bordes: edad 10 da 8 %, edad 5 da 0 %.
- `calcularPrima(anioActual)`: prima base + recargo por la edad del vehículo de **esa** cobertura (sin vehículo, recargo 0).

### Constructor de `Poliza`
Recibe número, fecha, asegurado, **la cobertura** y los datos del vehículo (`placa`, `marca`, `anio`), tal como dice el enunciado ("crea el vehículo a partir de la placa, la marca y el año"). Valida, crea el `Vehiculo`, lo enlaza a la cobertura (`setVehiculo`), la agrega a la lista y calcula `prima = calcularPrima()`.

### `Poliza.calcularPrima`
Suma `cobertura.calcularPrima(anioActual)` de **todas** las coberturas. También hay una versión sin parámetros que usa el año actual, y `agregarCobertura(cobertura, placa, marca, anio)` para agregar más coberturas (cada una con su vehículo) y recalcular la prima.

### Nota
En el diagrama la clase `MainSeguros` muestra `operation1`; es un valor por defecto de la herramienta. Se implementó `main`.

## 4. El Main

Tres pólizas con vehículos de 2, 7 y 15 años (primas 500, 540 y 575 con prima base 500), una segunda cobertura en la tercera, y pruebas de póliza sin asegurado, sin cobertura y cobertura sin tipo.

## 5. Pruebas

`SegurosATest` usa un año fijo (2026) para que los resultados no cambien con el tiempo: recargos, primas y multiplicidades.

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
