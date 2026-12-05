# Solución paso a paso: RitmoUES

Paquetes: `artistas` (`Artista`), `catalogo` (`Album`, `Cancion`, `Valoracion`), `oyentes` (`Oyente`, `Suscripcion`). Main: `RitmoUES` (sin paquete).

## 1. Leer el diagrama

| Relación | Qué implica |
|---|---|
| `Artista "1" -- "0..*" Album` | `Album` exige un artista (va en su constructor); el artista guarda sus álbumes |
| `Album "1" *-- "0..6" Cancion` | composición con **máximo 6**; `Cancion` exige su álbum |
| `Cancion -- 0..* Valoracion` y `Oyente *-- 0..* Valoracion` | la valoración tiene canción y oyente; ambos guardan sus valoraciones |
| `Suscripcion` | enum en `oyentes` |

Todos los atributos son obligatorios.

## 2. Orden de escritura

1. `Suscripcion`, `Oyente`, `Artista`.
2. `Album` (necesita `Artista`).
3. `Cancion` (necesita `Album`).
4. `Valoracion` (necesita `Cancion` y `Oyente`).
5. `RitmoUES`.

## 3. Decisiones clave

### Quién crea qué
- `Album.agregarCancion(isrc, titulo, duracion)` **crea** la `Cancion` (composición: el álbum es dueño). Por eso `Cancion(isrc, titulo, duracion, album)` recibe el álbum.
- `Cancion.valorar(oyente, estrellas, fecha)` hace `new Valoracion(this, oyente, estrellas, fecha)` y la registra en la canción y en el oyente.

### `agregarCancion`
Valida **menos de 6 canciones** y un ISRC con `isrc.length() == 12` y `isrc.startsWith("SV")`. Las constantes son `MAXIMO_CANCIONES`, `LONGITUD_ISRC` y `PREFIJO_ISRC`.

### `valorar` y `Valoracion`
Las validaciones van **en el constructor de `Valoracion`**, así la valoración inválida nunca se crea:
1. Suscripción distinta de `GRATUITA`.
2. Estrellas entre 1 y 5.
3. `!fecha.isBefore(album.getFechaLanzamiento())`.

### ¿`boolean` o excepción?
La API dice que `agregarCancion` y `valorar` devuelven `true`/`false`, pero el enunciado también exige lanzar excepciones hasta el `main`. Se resolvió así: **si falla una precondición se lanza la excepción** (mensaje claro) y **si todo sale bien se devuelve `true`**.

### `calcularPromedio` e `imprimirResumen`
- Promedio = suma de estrellas / cantidad; **0** si no hay valoraciones (evita dividir entre cero).
- Duración con `String.format("%d:%02d", segundos / 60, segundos % 60)`: 215 s se imprime `3:35`.
- El resumen muestra título del álbum, nombre artístico, cada canción (título, duración, número de valoraciones, promedio) y la **duración total**.

## 4. El Main

Agrega canciones, prueba ISRC con prefijo malo, ISRC corto y una séptima canción; valora con dos oyentes y prueba oyente GRATUITA, 6 estrellas y fecha anterior al lanzamiento; termina con `imprimirResumen()`.

## 5. Pruebas

`RitmoUESTest`: composición, `agregarCancion`, promedio, y valoraciones inválidas que no dejan rastro en canción ni oyente.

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
