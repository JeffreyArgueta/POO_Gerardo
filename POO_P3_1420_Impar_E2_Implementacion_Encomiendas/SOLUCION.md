# Solución paso a paso: Encomiendas (RapidoExpress)

Paquetes: `personas` (`Cliente`), `logistica` (`Sucursal`, `Vehiculo`), `operaciones` (`Encomienda`, `Paquete`). Main: `RapidoExpress` (sin paquete).

## 1. Leer el diagrama

| Relación | Qué implica |
|---|---|
| `Sucursal "1" -- "0..*" Vehiculo` | `Vehiculo` exige sucursal |
| `Cliente -- 0..* Encomienda` (dos veces) | una encomienda tiene **remitente** y **destinatario** |
| `Sucursal -- 0..* Encomienda` (dos veces) | **sucursal origen** y **sucursal destino** |
| `Vehiculo -- 0..* Encomienda` | el vehículo se asigna después (no está en el constructor) |
| `Encomienda "1" *-- "1..*" Paquete` | al menos un paquete, creado por la encomienda |
| `Encomienda .. EstadoEncomienda : enum anidado` | enum **dentro** de `Encomienda` |

## 2. Orden de escritura

1. `Cliente`, `Sucursal`.
2. `Vehiculo` (necesita `Sucursal`).
3. `Paquete` y `Encomienda`.
4. `RapidoExpress`.

## 3. Decisiones clave

### Constructor de `Encomienda`
Recibe descripción, valor declarado, remitente, destinatario, ambas sucursales y los datos del **primer paquete** (`codigoPaquete`, `pesoPaquete`). Valida en el orden de las precondiciones del enunciado:
1. remitente, 2. destinatario, 3. sucursal origen, 4. sucursal destino, 5. al menos un paquete.

Después: genera el número de guía (`GUIA-0001`, `GUIA-0002`... con un contador estático), pone la fecha actual, deja el estado en `REGISTRADA` y se registra en las listas del remitente, destinatario y ambas sucursales (relaciones en los dos sentidos). Solo se enlaza al final, así que si algo falla no queda enlazada.

### `calcularPesoTotal`
Suma el peso de los paquetes; si no hay ninguno lanza excepción (precondición del enunciado).

### `Sucursal.asignarVehiculo(encomienda)`
Busca un vehículo **disponible** de la sucursal cuya capacidad soporte el peso total; lo marca como no disponible y lo enlaza con la encomienda. Si no hay, lanza `IllegalStateException`. El diagrama la muestra sin parámetros, pero necesita saber a qué encomienda asignar el vehículo.

### Lo que se dejó fuera
La tabla del enunciado incluye una operación de la clase **Envío** (pago por días, precio de alquiler) que **no existe en el diagrama**: parece un residuo de otro ejercicio y no se implementó.

## 4. El Main

Crea clientes, sucursales y dos vehículos (50 kg y 500 kg); registra una encomienda con 2 paquetes (52.5 kg); asigna vehículo (se elige el de 500 kg porque el de 50 kg no soporta el peso); intenta asignar de nuevo (no hay otro) y prueba encomiendas sin remitente, sin sucursal destino y sin paquete.

## 5. Pruebas

`EncomiendasTest`: creación, enlaces bidireccionales, peso total, precondiciones y asignación de vehículo.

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
