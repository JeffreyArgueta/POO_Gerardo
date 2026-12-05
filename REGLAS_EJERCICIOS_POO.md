# Reglas base para resolver ejercicios de POO (Java + Maven)

Derivadas del ejemplo `POO_P4_1330_Par_E1_ejemplo_resuelto` (Veterinaria).

## 1. Estructura del proyecto

- Proyecto Maven, `packaging` jar, `maven.compiler.release` = 25, encoding UTF-8.
- Dependencia única: `junit-jupiter` 5.10.2 (scope `test`).
- `exec.mainClass` apunta a la clase Main del ejercicio.
- Paquete: `poo.<dominio>` en minúsculas (ej. `poo.veterinaria`).
- Rutas: `src/main/java/poo/<dominio>/` y `src/test/java/poo/<dominio>/`.
- Una clase por archivo, con el mismo nombre que la clase.
- Nombre de la carpeta del ejercicio: `POO_P<práctica>_<id>_<Par|Impar>_E<n>`.

## 2. Clases requeridas

- Una clase por cada entidad del enunciado.
- Un `Main<Dominio>` con `main` que demuestra todo el flujo.
- Una clase de prueba `<Dominio>Test` con JUnit 5.

## 3. Convenciones de código

- Nombres de clases, atributos y métodos en español, `PascalCase` para clases y `camelCase` para miembros.
- Constantes: `private final static` (o `static final`) en `MAYUSCULAS_CON_GUION_BAJO`, sin números mágicos (ej. `PORCENTAJE_ANESTESIA`).
- Atributos `private` por defecto.
- Se usa `protected` solo en los atributos de la clase padre que las subclases o los tests necesitan (ej. `costoBase`, `atenciones`).
- Constructores que reciben primero los atributos propios de la clase y después los del padre. Llaman a `super(...)` con los del padre.
- Getters y setters estándar. Un atributo sin setter es inmutable. Los booleanos usan `isXxx()`.
- Las listas se inicializan siempre (`new ArrayList<>()`) en el constructor o en la declaración. Nunca quedan en `null`.
- Los tipos de las listas son interfaces: `List<T>`.
- Código compacto, sin comentarios innecesarios. Se agrega Javadoc solo en los métodos de lógica no trivial, para explicar la fórmula o la regla de negocio.
- Imports explícitos (sin `*`) en el código principal.

## 4. Herencia y polimorfismo

- Si varias clases comparten atributos y comportamiento, se crea una clase padre `abstract` (ej. `ServicioVeterinario`).
- El comportamiento común va en el padre. Las subclases agregan solo lo propio.
- `toString()` del padre imprime sus datos. Cada subclase hace `super.toString() + ", Campo: " + valor`.
- Los métodos específicos de una subclase se declaran en ella (ej. `registrarCirugia`). Delegan en el método común del padre para guardar el resultado.
- Se usa `@Override` siempre que corresponda.

## 5. Relaciones entre objetos

- Relaciones bidireccionales: al registrar algo se agrega a **ambas** listas (la del servicio y la de la mascota).
- Se crea una clase intermedia (ej. `Atencion`) cuando la relación lleva datos propios (costo). Tiene constructor con todos los atributos y solo getters.
- La lógica de creación y enlace va en un solo método del dominio (ej. `registrarAtencion`). No se repite en el Main.

## 6. Validaciones y excepciones

- Se valida al **inicio** del método, antes de calcular o modificar estado.
- Un parámetro objeto `null` lanza `IllegalArgumentException("La <entidad> no existe")`.
- Un valor numérico inválido (ej. negativo) lanza `IllegalArgumentException("El/Los <campo> debe(n) ser mayor(es) o igual a 0")`.
- Si hay varias reglas, se validan todas antes de ejecutar la lógica.
- Los mensajes de excepción son claros y en español.

## 7. Cálculos

- La fórmula del enunciado se documenta en el Javadoc del método.
- Se usa `double` para dinero y porcentajes.
- Se calcula en una variable local (`costoTotal`) y se registra al final con una sola llamada.

## 8. Clase Main

- Sigue el orden del enunciado, un paso por bloque. Cada bloque lleva un comentario con la instrucción del enunciado.
- Primero crea los objetos, luego ejecuta los casos válidos y por último los casos inválidos.
- Los casos con excepción esperada van en `try/catch (IllegalArgumentException e)`:
  - Si no lanza: `System.out.println("ERROR: ... no lanzó excepción")`.
  - Si lanza: `System.out.println("OK ... -> excepción esperada: " + e.getMessage())`.
- Cada operación imprime un mensaje de confirmación.
- Al final recorre las colecciones con un `for-each` e imprime el `toString()` del objeto y su resultado (ej. costo), bajo un título `=== RECORRIDO DE ... ===`.

## 9. Pruebas unitarias (JUnit 5)

- Archivo `<Dominio>Test`, con `@BeforeEach setUp()` que crea objetos frescos para cada test.
- Cada test lleva `@Test` y `@DisplayName("...")` descriptivo en español.
- Los tests se agrupan con separadores comentados y numerados, en este orden:
  1. Instanciación de cada clase concreta (valores, listas inicializadas y vacías).
  2. Herencia y polimorfismo (`instanceof`, `toString`).
  3. Operaciones principales (casos válidos y fórmulas).
  4. Validaciones (`assertThrows(IllegalArgumentException.class, ...)`, y se comprueba el mensaje).
  5. Relaciones bidireccionales (el objeto aparece en ambas listas).
- Para `double` se usa `assertEquals(esperado, real, 0.001)`.
- En los casos de excepción se verifica también que no se modificó el estado (las listas siguen vacías).
- Los tests están en el mismo paquete que el código, para poder acceder a los atributos `protected`.

## 10. Verificación antes de entregar

- `mvn compile` sin errores.
- `mvn test` con todos los tests en verde.
- `mvn exec:java` (o ejecutar el Main) imprime solo mensajes `OK`, ningún `ERROR`.
- No se entrega la carpeta `target/`.
