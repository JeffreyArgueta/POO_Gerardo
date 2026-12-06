# Solución paso a paso: Biblioteca (materiales de un usuario)

Tipo **P4 – interfaz + contenedor** (como Restaurante). Paquete `poo.biblioteca`, código en `src/main/java/poo/biblioteca/`.

## 1. Leer el diagrama

| Elemento | Qué es | Pista |
|---|---|---|
| `Renovable` | interfaz | firma `renovar(int)` |
| `Material` | abstracta | `calcularCostoFinal()*` abstracto |
| `Libro`, `Revista` | hijas | `Libro` además implementa `Renovable` |
| `Usuario` | contenedor | `Usuario --> * Material`: lista de materiales |

Es la misma estructura que el ejercicio de la tienda con otro dominio.

## 2. Orden de escritura

1. `Renovable`. 2. `Material`. 3. `Libro`. 4. `Revista`. 5. `Usuario`. 6. `MainBiblioteca`.

## 3. Decisiones clave

### Costos
- Libro: `costoBase + diasExtra * CARGO_DIA` (`CARGO_DIA = 0.5`). Con 2 días extra y base 2 da `3.0`.
- Revista: `numeroEdicion < 100 ? costoBase * 0.8 : costoBase`. La edición 85 da `0.8`; la 150 queda en su costo base. El límite es estricto: la edición 100 ya no tiene descuento.

### `renovar`: ¿excepción o silencio?
La descripción dice que "no se renueva", pero la salida esperada imprime una excepción. Por eso se lanza `IllegalArgumentException("No se puede renovar el libro")`:
```java
if (this.diasExtra > 0 || diasExtra < 1 || diasExtra > 7) throw new IllegalArgumentException("No se puede renovar el libro");
this.diasExtra = diasExtra;
```
- Renovar 0: fuera de rango. Renovar 3 después de 2: ya hay renovación.
- El parámetro y el atributo se llaman igual, por eso se usa `this.diasExtra` para el atributo.
- Se lanza antes de asignar, así el estado no cambia.

### Otras piezas
- `agregarMaterial(null)` lanza `"El material no existe"`.
- `calcularTotal` recorre `List<Material>` y llama `calcularCostoFinal()`: polimorfismo, sin `instanceof`. Total: `3.0 + 1.5 + 0.8 + 1.2 = 6.5`.
- `toString`: `Material` imprime `Titulo: X, Costo base: Y`. `Libro` agrega `, Dias extra: 2`; `Revista` agrega `, Edicion: 85`. Sin tildes en las etiquetas.
- En el Main, `"Usuario: " + usuario` produce `Usuario: Nombre: Ana Pérez, ...` (el prefijo está en la salida esperada).

## 4. El Main

Sigue las secciones de la salida (`=== calcularCostoFinal ===`, `=== renovar ===`, `=== usuario y polimorfismo ===`). Cada caso con excepción va en `try/catch` e imprime `ERROR` si no se lanzó.

## 5. Pruebas

`BibliotecaTest` (9 tests): límites de la edición (99 y 100), cargo por días extra, rechazo de 0 y 8 días, rechazo de una segunda renovación y total del usuario.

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
