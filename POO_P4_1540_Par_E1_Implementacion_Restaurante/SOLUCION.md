# Solución paso a paso: Restaurante

Paquete `poo.restaurante`. Ruta del código: `src/main/java/poo/restaurante/`.

## 1. Leer el diagrama

| Elemento | Qué es | Pista |
|---|---|---|
| `Personalizable` | interfaz | firma `agregarExtra(double)` |
| `Plato` | abstracta | `calcularPrecioFinal()*` abstracto |
| `PlatoFrio`, `PlatoCaliente` | hijas de `Plato` | `PlatoCaliente` además implementa `Personalizable` |
| `Pedido` | contenedor | `Pedido --> "*" Plato`: lista de platos |

En Java: `class PlatoCaliente extends Plato implements Personalizable`. Es la misma estructura que el ejercicio de Proyectos con otro dominio.

## 2. Orden recomendado de escritura

1. `Personalizable`.
2. `Plato` (abstracta).
3. `PlatoFrio`.
4. `PlatoCaliente`.
5. `Pedido`.
6. `MainRestaurante`.

## 3. Decisiones clave

### Precios
- Frío: `precioBase * 1.08` (constante `FACTOR_REFRIGERACION`). `120 * 1.08` da `129.60000000000002` por la representación binaria de `double`. La salida esperada también lo muestra, así que es correcto.
- Caliente: `precioBase + costoExtras`. Sin extras, `costoExtras` vale 0 (valor por defecto de `double`) y el precio es el base.

### `agregarExtra`
La descripción dice "el extra no se agrega" si ya hay uno o si el costo no es mayor que 0, pero la salida esperada muestra la excepción `No se puede agregar el extra` para `-5` y para `10` (cuando ya había 30). Por eso se lanza `IllegalArgumentException`:
```java
if (costoExtras > 0 || costoExtra <= 0) throw new IllegalArgumentException("No se puede agregar el extra");
costoExtras = costoExtra;
```
- El costo debe ser **mayor que 0** (estricto), por eso `costoExtra <= 0` es inválido.
- Solo un extra a la vez: si `costoExtras > 0` ya hay uno.
- Se lanza antes de asignar, así el estado no cambia en caso de error.

### `Pedido`
- `agregarPlato(null)` lanza `"El plato no existe"`.
- `calcularTotal` suma `calcularPrecioFinal()` de cada plato: polimorfismo, sin `instanceof`. Total: `129.6 + 194.4 + 280 + 220 = 824.0`.
- `toString`: `Cliente: María López, Cantidad de platos: 4`.

### `toString`
`Plato`: `Nombre: X, Precio base: Y`. `PlatoCaliente` agrega `, Costo extras: 30.0`. `PlatoFrio` no sobrescribe nada porque no tiene atributos propios.

## 4. El Main

Secciones `=== calcularPrecioFinal ===`, `=== agregarExtra ===` y `=== pedido y polimorfismo ===`. Casos inválidos en `try/catch (IllegalArgumentException e)` con `ERROR` si no se lanzó. El archivo se guarda en UTF-8 por los acentos (`César`, `María`, `Excepción`).

## 5. Pruebas (`RestauranteTest`)

Cubren precios, `Personalizable`, extras inválidos (-5, 0 y segundo extra), `agregarPlato(null)` y `calcularTotal`.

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
