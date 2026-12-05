# Solución paso a paso: Salón de eventos (SalonEventos)

Paquetes: `reservas` (`Reserva`), `eventos` (`Salon`, `Evento`, `TipoEvento`), `clientes` (`Cliente`). Main: `SalonEventos` (sin paquete).

## 1. Leer el diagrama

| Relación | Qué implica |
|---|---|
| `Salon -- 0..* Evento` | un `Evento` pertenece a un `Salon`: el constructor de `Evento` lo recibe |
| `Reserva 0..* o-- Evento` | cada `Reserva` tiene un `Evento`; el evento guarda sus reservas |
| `Cliente *-- 0..* Reserva` | cada `Reserva` tiene un `Cliente`; el cliente guarda sus reservas |
| `TipoEvento` | enum en el paquete `eventos`, usado por `Evento` y `Reserva` |

## 2. Orden de escritura

1. `TipoEvento`, `Cliente`.
2. `Salon`.
3. `Evento` (necesita `Salon`).
4. `Reserva` (necesita `Evento` y `Cliente`).
5. `SalonEventos`.

## 3. Decisiones clave

### Constructores
- `Evento(codigo, nombre, tipoEvento, salon)`: se agrega a la lista de eventos del salón.
- `Reserva(fechaEvento, horaInicio, tipoEvento, cantidadPersonas, evento, cliente)`: los obligatorios más `evento` y `cliente` (multiplicidades). **`cantidadPersonas` no es obligatorio en el diagrama, pero se incluye** porque sin él no se puede validar el cupo ni calcular el pago.

### El constructor de `Reserva` (en este orden)
1. Valida campos obligatorios y que existan `evento` y `cliente`.
2. Si el salón **no está disponible** → `IllegalStateException`.
3. `evento.validarCupo(cantidadPersonas)` → si es `false`, `IllegalStateException` (supera el cupo).
4. Solo si todo pasó: asigna los atributos, calcula `montoTotal = calcularPago()`, cambia el salón a **no disponible**, registra la reserva en el evento (suma las personas a `inscripciones`) y en el cliente.

Como las excepciones salen antes de modificar nada, el objeto no se crea y el estado queda intacto.

> El enunciado dice en un lugar que al fallar se cambie el salón a `false` y en la tabla que se cambie **al reservar con éxito**. Se siguió la tabla (la que describe el constructor).

### `Evento.validarCupo(cupoSolicitado)`
`inscripciones + cupoSolicitado <= salon.cupo` → `true`; si lo supera → `false`.

### `Reserva.calcularPago()`
Tarifa por tipo (CORPORATIVO $10, SOCIAL $20, ACADEMICO $30) × cantidad de personas. El diagrama la llama `calcularCosto()` y la tabla `calcularPago()`: se dejaron ambas (la primera delega en la segunda). El enunciado menciona "horas reservadas", pero la fórmula de la operación usa solo personas, y la clase no tiene atributo de horas.

## 4. El Main

Reserva válida (`1600.0` = 80 × $20), salón ya reservado, cupo excedido (se comprueba que la lista de reservas sigue vacía), salón creado como no disponible y reserva sin cliente.

## 5. Pruebas

`SalonEventosTest`: instanciación, `validarCupo`, reserva válida (monto, estado del salón, listas), tarifas, casos inválidos y multiplicidades.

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
