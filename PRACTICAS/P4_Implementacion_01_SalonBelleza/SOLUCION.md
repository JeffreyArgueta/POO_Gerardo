# Solución paso a paso: Salón de belleza

Tipo **P4 – abstracta + clase intermedia** (como Veterinaria). Paquete `poo.salon`, código en `src/main/java/poo/salon/`.

## 1. Leer el diagrama

| Clase | Qué es | Pista |
|---|---|---|
| `ServicioBelleza` | abstracta | `<<abstract>>`: `registrarCita` y `toString` comunes |
| `Corte`, `Tintura` | hijas | flecha `<\|--` = herencia |
| `Cita` | clase intermedia | `Servicio -- 0..* Cita -- Cliente`: la relación lleva un dato propio (`precio`) |
| `Cliente` | entidad | guarda sus citas |

`#precioBase` es `protected`; `-PORCENTAJE_PRODUCTO = 0.35$` es una constante estática.

## 2. Orden de escritura

1. `Cliente`. 2. `Cita`. 3. `ServicioBelleza`. 4. `Corte`. 5. `Tintura`. 6. `MainSalon`.

## 3. Decisiones clave

### `registrarCita` (el método base que todos reutilizan)
```java
if (cliente == null) throw new IllegalArgumentException("El cliente no existe");
if (precioCita < 0) throw new IllegalArgumentException("El precio debe ser mayor o igual a 0");
Cita cita = new Cita(precioCita, cliente, this);
citas.add(cita);                  // lista del servicio
cliente.getCitas().add(cita);     // lista del cliente
```
El mismo objeto `Cita` va en **ambas** listas (relación bidireccional).

### `registrarTintura` (reutiliza, no duplica)
```java
double precioTotal = incluyeProducto
        ? precioServicio * (1 - PORCENTAJE_PRODUCTO) + precioProducto * PORCENTAJE_PRODUCTO
        : precioServicio;
registrarCita(cliente, precioTotal);
```
- Valida cliente y **ambos precios** antes de calcular (mensaje en plural: "Los precios deben ser mayores o igual a 0"). Es necesario validar aquí porque `registrarCita` solo vería el total.
- Ejemplos: TINT1 (sin producto) 35 y 20 da 35. TINT2 50 y 30 da `50*0.65 + 30*0.35 = 43`.

### `toString` encadenado
`ServicioBelleza`: `Nombre: X, Precio base: Y`. `Corte` agrega `, Duracion: 45 min`; `Tintura` agrega `, Incluye producto: true`. Los textos coinciden carácter por carácter con la salida esperada (incluida la palabra `Duracion` sin tilde).

### Polimorfismo en el recorrido
`cita.getServicio()` es un `ServicioBelleza`, pero al imprimirlo se ejecuta el `toString` de `Corte` o `Tintura`.

## 4. El Main

Crear objetos; casos válidos con confirmación; casos inválidos en `try/catch (IllegalArgumentException e)` con `OK`/`ERROR`; recorrido final con `for-each`. El cliente se llama "Lucía", igual que en la salida esperada.

## 5. Pruebas

`SalonTest` (9 tests): instanciación, herencia, operaciones (tintura con y sin producto), validaciones (mensaje + listas vacías) y relación bidireccional.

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
