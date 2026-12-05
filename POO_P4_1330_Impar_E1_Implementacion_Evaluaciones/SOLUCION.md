# Solución paso a paso: Evaluaciones

Paquete `poo.evaluaciones`. Ruta del código: `src/main/java/poo/evaluaciones/`.

## 1. Leer el diagrama

| Clase | Qué es | Pista |
|---|---|---|
| `Evaluacion` | abstracta | `<<abstract>>`: no se instancia; tiene `calificar` con lógica común |
| `ExamenParcial`, `Proyecto` | hijas de `Evaluacion` | flecha `<\|--` = herencia |
| `Nota` | clase intermedia | `Evaluacion -- 0..* Nota -- Alumno`: la relación Alumno-Evaluación lleva un dato propio (la nota) |
| `Alumno` | entidad | guarda sus notas |
| `MainEvaluaciones` | demostración | sigue el orden del enunciado |

Los signos: `-` es `private`, `#` es `protected`, `+` es `public`, `$` es `static`.

## 2. Orden recomendado de escritura

Escribe primero lo que no depende de nada y deja el Main para el final.

1. **`Alumno`**: nombre y `List<Nota> notas` inicializada con `new ArrayList<>()`. Si la lista fuera `null`, `calificar` fallaría con `NullPointerException`.
2. **`Nota`**: solo datos (`nota`, `alumno`, `evaluacion`), constructor y getters. Es de solo lectura porque una nota registrada no se modifica.
3. **`Evaluacion`** (abstracta): `nombre`, `ponderacion` (`protected`, como indica el diagrama) y su lista de notas.
4. **`ExamenParcial`**: agrega `preguntas` y su `toString`.
5. **`Proyecto`**: agrega `requiereDefensa`, la constante y `calificarProyecto`.
6. **`MainEvaluaciones`**.

## 3. Decisiones clave

### `calificar` en `Evaluacion` (reutilización)
```java
if (alumno == null) throw new IllegalArgumentException("El alumno no existe");
if (notaEvaluacion < 0) throw new IllegalArgumentException("Las notas deben ser mayores o igual a 0");
Nota nota = new Nota(notaEvaluacion, alumno, this);
notas.add(nota);
alumno.getNotas().add(nota);
```
- **Validar primero**: así, si algo falla, no queda nada a medias en ninguna lista.
- **`this`** es la evaluación que recibe la llamada: la nota queda enlazada a ella.
- **Se agrega a ambas listas** (relación bidireccional): la poscondición dice "en la evaluación y en el alumno". El Main recorre las notas *del alumno*, por eso es obligatorio.

### `calificarProyecto` en `Proyecto`
El enunciado dice "debe reutilizar código" y "la nota resultante debe enviarse para calificación". Por eso `calificarProyecto` solo calcula y luego llama a `calificar(alumno, notaProyecto)`; no crea `Nota` por su cuenta.

```java
double notaProyecto = requiereDefensa
        ? notaDocumento * (1 - PORCENTAJE_DEFENSA) + notaDefensa * PORCENTAJE_DEFENSA
        : notaDocumento;
```
- `PORCENTAJE_DEFENSA = 0.4` es constante (`private final static`): sin números mágicos.
- Se validan **ambas notas** antes de calcular, aunque no haya defensa. Lo exige la salida esperada para `PROY2` con defensa -2 ("Las notas deben ser mayores o igual a 0", en plural).
- Caso `PROY2` 7.5 y 7.5: `7.5*0.6 + 7.5*0.4 = 7.5`.
- Caso `PROY1` (sin defensa) 8.0 y 3.5: la nota es 8.0, la defensa se ignora.

### `toString` encadenado
`Evaluacion` imprime `Nombre: X, Ponderacion: Y`. Cada hija hace `super.toString() + ", Preguntas: " + preguntas`, así no se repite código. Con eso el Main imprime la evaluación "según su tipo" sin `if`: eso es **polimorfismo** (`nota.getEvaluacion()` es una `Evaluacion`, pero Java llama al `toString` del tipo real).

### Constructores
Primero los atributos propios y luego los del padre, como en el diagrama: `ExamenParcial(int preguntas, String nombre, double ponderacion)` llama a `super(nombre, ponderacion)`.

## 4. El Main

1. Crea los objetos (Alumno "Ana", PARC1, PARC2, PROY1, PROY2). La ponderación se pasa como `0.2` y `0.3` porque la salida esperada muestra `Ponderacion: 0.2`.
2. Casos válidos: llaman y luego imprimen la confirmación.
3. Casos inválidos: `try { ...; println("ERROR...") } catch (IllegalArgumentException e) { println("OK ... " + e.getMessage()) }`. Si la excepción no se lanza, el `ERROR` delata el fallo.
4. Recorrido final con `for-each` sobre `alumno.getNotas()`.

## 5. Pruebas (`EvaluacionesTest`)

Siguen el orden de las reglas: instanciación, herencia/polimorfismo, operaciones, validaciones, relaciones bidireccionales. `@BeforeEach` crea objetos nuevos antes de cada test para que no se contaminen. En los casos de error se verifica el mensaje **y** que las listas sigan vacías.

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
