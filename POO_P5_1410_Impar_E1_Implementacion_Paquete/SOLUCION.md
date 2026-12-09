# Solución paso a paso: Registrar Paquete (dos Clientes → Paquete)

Proyecto JavaFX + MongoDB, paquete base `poo.pe5` (igual que `EJEMPLO_P5`). Ruta del código: `src/main/java/poo/pe5/`.

## 1. Leer el enunciado y el diagrama

| Clase | Rol | Pista |
|---|---|---|
| `Cliente` | Entidad que se **busca por código** | `codigo` es el dato que escribe el usuario |
| `Paquete` | Lo que se **guarda** | Tiene **dos** flechas a `Cliente` (`clienteEnvia`, `clienteRecibe`) → dos `ObjectId` |

Diferencia con Animal/Tarea: aquí no hay combo, hay **búsqueda por código con botón**, y la misma clase `Cliente` se usa dos veces (quien envía y quien recibe).

Requisitos: (1) buscar cada cliente por código (mensaje si no existe, nombre si existe); (2) no permitir el mismo cliente en ambos lados; (3) `costo = peso * 5.75`; (4) guardar con referencias a ambos clientes y mostrar éxito/error; (5) mostrar el costo en `lblCosto`.

## 2. Estructura del proyecto base (no se cambia)

| Carpeta / archivo | Qué hace | ¿Lo tocas? |
|---|---|---|
| `pom.xml`, `nbactions.xml` | Dependencias (JavaFX 25, driver MongoDB) y `mainClass` | No (solo `mainClass` si cambias `MainApp`) |
| `MainApp` | Carga el FXML y cierra Mongo en `stop()` | Solo el nombre del FXML y el título |
| `bd/MongoDBConnection` | Conexión y datos iniciales | **Sí**: `DB_NAME` = tu carnet e `initializeCollections` |
| `model/` | Clases del modelo **con el acceso a datos** | **Sí** |
| `controller/` | Lee la interfaz, llama al modelo, muestra alertas | **Sí** |
| `resources/poo/pe5/view/*.fxml` | La interfaz | Solo agregar `fx:controller` y `onAction` |

Regla de oro del enunciado: **"las clases del modelo son las responsables del acceso a los datos"**. El controlador nunca usa `MongoCollection` ni `Document`; solo llama métodos del modelo.

## 3. Orden recomendado de escritura

1. **`MongoDBConnection.initializeCollections`**: colección `clientes` (CLI-001..003).
2. **`Cliente`**: `id, codigo, nombre` + `obtenerPorCodigo(String)`.
3. **`Paquete`**: atributos, constante `COSTO_POR_LIBRA`, `calcularCosto`, `guardar()`.
4. **FXML**: `fx:controller`, `onAction="#buscarClienteEnvia"` en el primer *Buscar cliente*, `onAction="#buscarClienteRecibe"` en el segundo, y `#guardar` / `#cancelar`. **Cada botón necesita su propio método**.
5. **`RegistrarPaqueteController`**.
6. **`MainApp`** → `RegistrarPaquete.fxml`.

## 4. Decisiones clave

### Buscar en el modelo
```java
public static Cliente obtenerPorCodigo(String codigo) {
    Document d = MongoDBConnection.obtenerColeccion("clientes").find(eq("codigo", codigo)).first();
    return d == null ? null : new Cliente(d.getObjectId("_id"), d.getString("codigo"), d.getString("nombre"));
}
```
`.first()` devuelve `null` si no hay coincidencia; el controlador usa ese `null` para decir "no se encuentra".

### Dos búsquedas, un solo método auxiliar
`buscarClienteEnvia()` y `buscarClienteRecibe()` llaman a `buscar(txtCodigo, txtNombre, lblResultado, otro)`, que recibe los controles de **su** lado y el cliente ya elegido del **otro** lado. Así no se duplica el código y la validación del punto 2 sale gratis:
```java
if (otro != null && otro.getId().equals(c.getId())) {
    mostrarAlerta(ERROR, "Error", "No se puede seleccionar el mismo cliente.");
    return null;           // la selección de este lado queda vacía
}
```
Se comparan los `ObjectId` (no los nombres: dos clientes podrían llamarse igual).

### Atributos del controlador
`private Cliente clienteEnvia, clienteRecibe;` guardan lo encontrado. Si la búsqueda falla se asigna `null`, para que `guardar()` sepa que falta.

### Calcular el costo
`Paquete.calcularCosto(peso)` es `static` y usa la constante (no hay número mágico):
```java
private static final double COSTO_POR_LIBRA = 5.75;
public static double calcularCosto(double pesoLibras) { return pesoLibras * COSTO_POR_LIBRA; }
```
En el controlador, un *listener* sobre `txtPeso` actualiza `lblCosto` mientras se escribe (no hay botón "Calcular" en el FXML):
```java
txtPeso.textProperty().addListener((obs, anterior, nuevo) -> calcularCosto());
```
Si el texto no es número (`NumberFormatException`), se deja la etiqueta vacía.

### Guardar
El controlador solo asigna `pesoLibras`, `clienteEnviaId`, `clienteRecibeId` y llama `paquete.guardar()`. Ahí el **modelo**: valida que no sean el mismo cliente (defensa extra), calcula `costo`, y hace `insertOne` con `{pesoLibras, costo, clienteEnviaId, clienteRecibeId}`.

## 5. Validaciones
- Código vacío al buscar → alerta `WARNING`.
- Peso no numérico o clientes sin buscar → alerta `WARNING` en `guardar()`.
- Cualquier excepción al guardar → alerta `ERROR` con `e.getMessage()`.

## Comandos

Necesitas MongoDB corriendo en `localhost:27017`, JDK y Maven. Desde la carpeta del ejercicio:

```bash
mvn compile        # compila
mvn clean javafx:run   # abre la ventana
```

Cambia `DB_NAME` en `MongoDBConnection` por tu número de carnet (en este repo quedó `RI25001`, como en `EJEMPLO_P5`). Las colecciones y sus datos se crean solos la primera vez.
