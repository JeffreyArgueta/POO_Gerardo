# Solución paso a paso: CosechaUES

Paquetes: `beneficios` (`Beneficio`, `Entrega`), `productores` (`Productor`), `fincas` (`Finca`, `Lote`, `Variedad`). Main: `CosechaUES` (sin paquete).

## 1. Leer el diagrama

| Relación | Qué implica |
|---|---|
| `Productor "1" -- "0..*" Finca` | `Finca` exige productor |
| `Finca "1" -- "0..5" Lote` | máximo **5 lotes**; `Lote` exige su finca |
| `Beneficio *-- 0..* Entrega` y `Lote -- 0..* Entrega` | la entrega tiene beneficio y lote; ambos la guardan |
| `Lote ..> Variedad` | enum en `fincas` |

## 2. Orden de escritura

1. `Variedad`, `Productor`.
2. `Finca`, `Lote` (se referencian entre sí).
3. `Beneficio` y `Entrega` (también se referencian).
4. `CosechaUES`.

## 3. Decisiones clave

### `Lote` necesita la finca
El diagrama no dibuja `Lote -> Finca`, pero `imprimirEntregas` debe mostrar **el nombre del productor** de cada entrega. El camino es `entrega.getLote().getFinca().getProductor().getNombre()`, así que `Lote` recibe la `Finca` en su constructor. El atributo `area` figura en el diagrama pero `agregarLote(codigo, variedad, altitud)` no la recibe: queda con un `setArea` aparte.

### `Finca.agregarLote`
Valida menos de 5 lotes y `codigo.length() == 4` y `codigo.startsWith("L-")` (constantes `MAXIMO_LOTES`, `LONGITUD_CODIGO`, `PREFIJO_CODIGO`); luego crea el `Lote` y lo agrega. Devuelve `true`; si falla, lanza excepción.

### `Beneficio.recibir`
1. Mes con `fecha.getMonthValue()`. Fuera de temporada si `mes < 10 && mes > 3` (es decir, de abril a septiembre).
2. Capacidad: `quintalesRecibidos + nuevos > capacidad` → excepción.
3. Si todo pasa: `new Entrega(this, lote, fecha, quintales)` y se registra en **beneficio y lote**.

### `Entrega.calcularMonto` (el constructor la invoca)
```
monto = quintales * precioQuintal
si altitud >= 1200: monto += monto * 0.25
si variedad == PACAMARA: monto += quintales * 10
```
Ejemplo del enunciado: 10 × 160 = 1600; +25 % = 2000; + 10×10 = **$2100**. Hay una prueba que lo comprueba.

### `imprimirEntregas`
Muestra el beneficio, cada entrega (lote, variedad, productor, fecha, quintales, monto), el **total pagado** y la **capacidad disponible** (capacidad menos quintales recibidos).

## 4. El Main

Lotes (código inválido, prefijo inválido, sexto lote), entregas válidas (dos), una **fuera de temporada** y una que **excede la capacidad**, y al final `imprimirEntregas()`.

## 5. Pruebas

`CosechaUESTest`: límites de lotes, monto del enunciado y monto base, `recibir` (ambos lados) y casos inválidos que no crean nada.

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
