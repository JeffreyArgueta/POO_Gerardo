# Solución paso a paso: Seguros de vehículo, versión B (MainSeguros)

Paquetes: `asegurados` (`Asegurado`), `polizas` (`Poliza`, `CoberturaPoliza`, `TipoCobertura`), `vehiculos` (`Vehiculo`). Main: `MainSeguros` (sin paquete).

## 1. Leer el diagrama (diferencia con la versión A)

| Relación | Qué implica |
|---|---|
| `Poliza "0..*" -- Asegurado` | la póliza exige un asegurado |
| `Poliza *-- CoberturaPoliza` | **exactamente una cobertura** (campo simple, obligatorio) |
| `Poliza *-- Vehiculo` | **exactamente un vehículo**, que la póliza crea y posee |

La cobertura **no conoce** al vehículo: es la póliza quien tiene ambos y los junta para calcular la prima.

## 2. Orden de escritura

1. `Vehiculo`, `TipoCobertura`, `Asegurado`.
2. `CoberturaPoliza`.
3. `Poliza`.
4. `MainSeguros`.

## 3. Decisiones clave

### `CoberturaPoliza`
Como no tiene vehículo, recibe la **edad** como parámetro:
- `calcularRecargoPorEdad(edad)`: > 10 años → 15 %; > 5 años → 8 %; si no, 0.
- `calcularPrima(edad)`: prima base + recargo.

### Constructor de `Poliza`
Recibe número, fecha, asegurado, cobertura y `placa`, `marca`, `anio` (el vehículo lo **crea la póliza**, como indica el enunciado). Valida que haya fecha, asegurado y cobertura; luego crea el vehículo y calcula la prima. Solo al final se agrega a la lista del asegurado, por lo que una póliza fallida no deja rastro.

### `calcularPrima`
`cobertura.calcularPrima(vehiculo.getEdad(anioActual))`. Hay una versión con `anioActual` (pruebas deterministas) y una sin parámetros con `LocalDate.now().getYear()` (la del enunciado).

### `Vehiculo.getEdad`
`anioActual - anio`, también con sus dos versiones.

## 4. El Main

Tres pólizas con vehículos de 2, 7 y 15 años (primas 500, 540 y 575 con prima base 500) y pruebas de póliza sin asegurado, sin cobertura y con placa vacía (se comprueba que el asegurado sigue con 3 pólizas).

## 5. Pruebas

`SegurosBTest`: edad, recargos, primas (con año fijo 2026), creación del vehículo y multiplicidades.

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
