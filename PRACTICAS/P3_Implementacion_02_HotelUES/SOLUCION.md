# Solución paso a paso: Hotel (HotelUES)

Tipo **P3 – Implementación** (como RitmoUES y CosechaUES). Paquetes: `hoteles` (`Hotel`, `Habitacion`, `TipoHabitacion`), `huespedes` (`Huesped`, `Categoria`), `estadias` (`Estadia`). Main: `HotelUES` (sin paquete).

## 1. Leer el diagrama

| Relación | Qué implica |
|---|---|
| `Hotel "1" *-- "0..8" Habitacion` | máximo **8 habitaciones**; `Habitacion` exige su hotel |
| `Habitacion -- 0..* Estadia` y `Huesped *-- 0..* Estadia` | la estadía tiene habitación y huésped; ambos la guardan |
| `Habitacion ..> TipoHabitacion`, `Huesped ..> Categoria` | enums en sus paquetes |

Todos los atributos son obligatorios.

## 2. Orden de escritura

1. `TipoHabitacion`, `Categoria`, `Huesped`.
2. `Hotel` y `Habitacion` (se referencian entre sí).
3. `Estadia`.
4. `HotelUES`.

## 3. Decisiones clave

### Quién crea qué
- `Hotel.agregarHabitacion(codigo, tipo, tarifa)` **crea** la `Habitacion` (el hotel es dueño); por eso `Habitacion` recibe el hotel.
- `Habitacion.reservar(huesped, entrada, salida)` crea la `Estadia` y la registra en la habitación y en el huésped.

### `agregarHabitacion`
Valida menos de 8 habitaciones y `codigo.length() == 5` y `codigo.startsWith("H-")` (constantes `MAXIMO_HABITACIONES`, `LONGITUD_CODIGO`, `PREFIJO_CODIGO`). Atención: `"H-101"` tiene 5 caracteres; `"H-1004"` tiene 6 y se rechaza.

### `reservar`
Validaciones, en orden:
1. Huésped y fechas no nulos.
2. `salida.isAfter(entrada)`.
3. **Sin traslape**: hay traslape si `entrada < salidaExistente && salida > entradaExistente`. Con esa regla, una estadía que **sale** el día 3 y otra que **entra** el día 3 **no** se traslapan (el día de salida queda libre). Está en el método `seTraslapa`.
4. Solo si pasan todas, crea la estadía y la registra en ambos lados.

### `Estadia.calcularMonto`
```
noches = ChronoUnit.DAYS.between(entrada, salida)
monto  = noches * tarifaNoche
si SUITE: monto += noches * 20
VIP: monto -= monto * 0.15      FRECUENTE: monto -= monto * 0.05
```
Ejemplo del enunciado: 3 noches en SUITE a $100, VIP: 300 + 60 = 360; −15 % = **$306**. Hay una prueba que lo comprueba.

### Booleanos y excepciones
La API dice "devuelve true/false", pero el enunciado también pide excepciones hacia el `main`. Se resolvió así: si falla una precondición **se lanza la excepción** y si todo va bien se devuelve `true`.

### `imprimirOcupacion`
Muestra el hotel, cada habitación con sus estadías (huésped, fechas, monto), el **total facturado** y la cantidad de **habitaciones sin estadías**.

## 4. El Main

Agrega habitaciones (código largo, prefijo incorrecto, novena habitación), hace reservas válidas (una suite VIP = $306; dos estadías consecutivas en la misma habitación), prueba traslape, fechas inválidas, huésped nulo y `Estadia` sin habitación, y termina con `imprimirOcupacion()`.

## 5. Pruebas

`HotelUESTest` (6 tests): límites de habitaciones, monto del enunciado, descuentos, `reservar` en ambos lados, y casos inválidos que no dejan rastro.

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
