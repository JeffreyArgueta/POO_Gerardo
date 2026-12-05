# Solución paso a paso: Academia de baile (DanceAcademy)

Paquetes: `clases` (`ClaseBaile`, `Instructor`), `inscripciones` (`Inscripcion`), `alumnos` (`Alumno`). Main: `DanceAcademy` (sin paquete).

## 1. Leer el diagrama

| Relación | Qué implica en el código |
|---|---|
| `ClaseBaile *--> 0..* Inscripcion` | la clase guarda una `List<Inscripcion>` (composición) |
| `ClaseBaile 0..* -- 1 Instructor` | **todo `ClaseBaile` exige un instructor**: va en el constructor |
| `Inscripcion 0..* o--> Alumno` | cada inscripción apunta a un alumno (obligatorio) |
| `ClaseBaile .. NivelBaile : enum anidado` | el enum se declara **dentro** de `ClaseBaile` |
| `«obligatorio»` | atributos que van en el constructor y se validan (no nulos/vacíos) |

`inscritos` no es obligatorio: empieza en 0 y lo maneja la clase.

## 2. Orden de escritura

1. `Alumno` e `Instructor` (no dependen de nada).
2. `ClaseBaile` (con el enum anidado).
3. `Inscripcion`.
4. `DanceAcademy`.

## 3. Decisiones clave

### Constructores = multiplicidades
- `ClaseBaile(codigo, nombre, cupos, nivel, duracion, instructor)`: los obligatorios **más** el instructor, porque la multiplicidad es `1`. Si el instructor es `null`, lanza `IllegalArgumentException` y el objeto no se crea.
- `Inscripcion(fechaInscripcion, clase, alumno)`: la fecha (obligatoria) más la clase y el alumno, necesarios para la multiplicidad.

### El cupo (la parte más confusa del enunciado)
El texto dice a la vez que `inscribirAlumno` incrementa los inscritos, que el constructor de `Inscripcion` valida el cupo y que "disminuye los cupos". Para que nada se cuente dos veces se interpretó así:
- `cupos` es la **capacidad máxima** (no cambia). Cupos disponibles = `cupos - inscritos` (`getCuposDisponibles`).
- El **constructor de `Inscripcion`** valida los campos y llama `clase.registrarInscripcion(this)`, que lanza `IllegalStateException` si no hay cupo ("No hay capacidad para la inscripción…"), agrega la inscripción e incrementa `inscritos`. Como la excepción sale del constructor, **el objeto no se crea**.
- `ClaseBaile.inscribirAlumno(alumno, fecha)` hace `new Inscripcion(...)` y muestra "Inscripción realizada con éxito".
- El constructor de `Inscripcion` también muestra el pago (`calcularCostoInscripcion`).

### `calcularCostoInscripcion`
Precio base por nivel (PRINCIPIANTE $10, INTERMEDIO $20, AVANZADO $30) + duración en semanas × $5. Se usa un `switch` sobre el enum y constantes (`PRECIO_PRINCIPIANTE`, `PRECIO_POR_SEMANA`...). Ejemplo: AVANZADO de 8 semanas = 30 + 8×5 = **$70**.

### Encapsulamiento y excepciones
Todos los atributos `private` con getters (y setters donde tiene sentido). Los errores se lanzan hacia `DanceAcademy.main`, que los atrapa con `try/catch` y los muestra.

## 4. El Main

Crea instructor, clases y alumnos; hace inscripciones válidas; luego prueba una **clase llena**, un **alumno nulo** y una **clase sin instructor**, mostrando "OK excepción esperada: ..." en cada una.

## 5. Pruebas

`AcademiaBaileTest` cubre instanciación, costo, inscripción válida, clase sin cupo (el estado no cambia) y multiplicidades.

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
