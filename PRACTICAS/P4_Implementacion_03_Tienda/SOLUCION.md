# Solución paso a paso: Tienda (carrito de compras)

Tipo **P4 – interfaz + contenedor** (como Proyectos). Paquete `poo.tienda`, código en `src/main/java/poo/tienda/`.

## 1. Leer el diagrama

| Elemento | Qué es | Pista |
|---|---|---|
| `Descontable` | interfaz | solo la firma `aplicarDescuento(int)` |
| `Producto` | abstracta | `calcularPrecioFinal()*` es abstracto: cada hija lo define |
| `ProductoPerecedero`, `ProductoElectronico` | hijas | `ProductoElectronico` además implementa `Descontable` (`<\|..`) |
| `Carrito` | contenedor | `Carrito --> * Producto`: lista de productos |

En Java: `class ProductoElectronico extends Producto implements Descontable`.

## 2. Orden de escritura

1. `Descontable`. 2. `Producto`. 3. `ProductoPerecedero`. 4. `ProductoElectronico`. 5. `Carrito`. 6. `MainTienda`.

## 3. Decisiones clave

### Método abstracto y polimorfismo
`Carrito.calcularTotal()` recorre una `List<Producto>` y llama `producto.calcularPrecioFinal()`: Java ejecuta la versión de cada hija sin que `Carrito` sepa de qué tipo es.

### Precios (respeta el orden exacto de las fórmulas)
- Perecedero: `diasParaVencer <= 3 ? precioBase * 0.7 : precioBase`. Leche (3 × 0.7) imprime `2.0999999999999996`; es el error normal de `double` y también aparece en la salida esperada.
- Electrónico: `precioBase * 1.13 * (1 - descuento / 100.0)`. Con `descuento = 0` queda `90.39999999999999` para 80. Si escribieras las operaciones en otro orden, podrías obtener `90.4` y la salida no coincidiría.

### `aplicarDescuento`: ¿excepción o silencio?
La descripción dice que "no se aplica" cuando ya hay descuento, pero la salida esperada imprime una excepción en esos casos. Por eso se lanza `IllegalArgumentException("No se puede aplicar el descuento")`:
```java
if (descuento > 0 || porcentaje < 5 || porcentaje > 50) throw new IllegalArgumentException("No se puede aplicar el descuento");
descuento = porcentaje;
```
- Descuento 3: fuera de rango. Descuento 10 después del 20: ya hay uno.
- Se lanza antes de modificar nada, así el estado no cambia.

### Otras piezas
- `agregarProducto(null)` lanza `"El producto no existe"`.
- `calcularTotal` acumula en una variable local, **en el orden de la lista**: la suma de decimales cambia con el orden. Total: `132.92`.
- `toString`: `Producto` imprime `Nombre: X, Precio base: Y`. `ProductoPerecedero` agrega `, Dias para vencer: 2`; `ProductoElectronico` agrega `, Descuento: 20%`.
- En el Main, `"Carrito: " + carrito` produce `Carrito: Cliente: Carlos Ruiz, ...` (el prefijo está en la salida esperada).

## 4. El Main

Sigue las secciones de la salida (`=== calcularPrecioFinal ===`, `=== aplicarDescuento ===`, `=== carrito y polimorfismo ===`). Cada caso con excepción va en `try/catch` e imprime `ERROR` si no se lanzó.

## 5. Pruebas

`TiendaTest` (9 tests): límites de la rebaja (2, 3 y 4 días), IVA con descuento, rechazo de porcentajes 4 y 51, rechazo de un segundo descuento y total del carrito.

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
