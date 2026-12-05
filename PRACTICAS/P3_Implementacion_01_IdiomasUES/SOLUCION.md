# Solución paso a paso: Academia de idiomas (IdiomasUES)

Tipo **P3 – Implementación** (como AcademiaBaile). Paquetes: `cursos` (`CursoIdioma`, `Profesor`), `matriculas` (`Matricula`), `estudiantes` (`Estudiante`). Main: `IdiomasUES` (sin paquete).

## 1. Leer el diagrama

| Relación | Qué implica en el código |
|---|---|
| `CursoIdioma *--> 0..* Matricula` | el curso guarda una `List<Matricula>` (composición) |
| `CursoIdioma 0..* -- 1 Profesor` | **todo curso exige un profesor**: va en el constructor |
| `Matricula 0..* o--> Estudiante` | cada matrícula apunta a un estudiante (obligatorio) |
| `CursoIdioma .. Nivel : enum anidado` | el enum se declara **dentro** de `CursoIdioma` |
| `«obligatorio»` | atributos que van en el constructor y se validan |

`matriculados` no es obligatorio: empieza en 0 y lo maneja el curso.

## 2. Orden de escritura

1. `Estudiante` y `Profesor` (no dependen de nada).
2. `CursoIdioma` (con el enum anidado).
3. `Matricula`.
4. `IdiomasUES`.

## 3. Decisiones clave

### Constructores = multiplicidades
- `CursoIdioma(codigo, nombre, cupoMaximo, nivel, semanas, profesor)`: los obligatorios **más** el profesor, porque la multiplicidad es `1`.
- `Matricula(fechaMatricula, curso, estudiante)`: la fecha (obligatoria) más el curso y el estudiante.
- `Estudiante` incluye `activo` en el constructor porque es obligatorio.

### Dos validaciones en el constructor de `Matricula`
1. **Estudiante activo**: si no lo está, `IllegalStateException`.
2. **Cupo disponible**: `curso.registrarMatricula(this)` lanza `IllegalStateException` si `matriculados >= cupoMaximo`; si hay cupo, agrega la matrícula y suma 1 a `matriculados`.

Como las excepciones salen del constructor **antes** de que el objeto exista en alguna lista, la matrícula no se crea y el estado queda intacto. El cupo se valida y se registra en un solo lugar (`registrarMatricula`) para no contar dos veces.

El constructor también muestra el pago (`calcularCostoMatricula`), como pide la API. `CursoIdioma.matricularEstudiante(estudiante, fecha)` hace el `new Matricula(...)` y muestra "Matrícula realizada con éxito".

### `calcularCostoMatricula`
Precio base por nivel (BASICO $15, INTERMEDIO $25, AVANZADO $35) + semanas × $4, con un `switch` sobre el enum y constantes. Ejemplo: AVANZADO de 12 semanas = 35 + 12×4 = **$83**.

### Encapsulamiento y excepciones
Todo `private` con getters. Los errores llegan a `IdiomasUES.main`, que los atrapa con `try/catch` y los imprime.

## 4. El Main

Matrículas válidas; luego **curso lleno**, **estudiante inactivo**, **estudiante nulo** y **curso sin profesor**, cada uno con "OK excepción esperada: ...".

## 5. Pruebas

`IdiomasUESTest` (6 tests): instanciación, costos por nivel, matrícula válida, sin cupo, estudiante inactivo y multiplicidades.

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
