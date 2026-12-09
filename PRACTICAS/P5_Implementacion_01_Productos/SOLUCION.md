# Solución paso a paso: Productos y categorías

Proyecto JavaFX + MongoDB, paquete base `poo.pe5` (el mismo del proyecto base de la práctica). Código en `src/main/java/poo/pe5/`.

## 1. Leer el enunciado y el diagrama

| Clase | Rol | Pista |
|---|---|---|
| `Categoria` | **Padre** | Se lee de la BD; solo las `activo == true` |
| `Producto` | **Hijo** | `Producto "0..*" --> Categoria`: guarda `categoriaId` |

Mismo patrón que Animal/Especie, más un cálculo en pantalla (precio con IVA).

## 2. Qué archivos se tocan

| Archivo | Qué haces |
|---|---|
| `bd/MongoDBConnection` | Pegar `initializeCollections` del enunciado y poner tu carnet en `DB_NAME` |
| `model/*` | Atributos, getters/setters y **todo el acceso a Mongo** (consultas y `guardar`) |
| `controller/*` | Leer la interfaz, validar, llamar al modelo y mostrar alertas |
| `view/*.fxml` | Solo agregar `fx:controller` y los `onAction` |
| `MainApp` | Solo el nombre del FXML y el título |

Regla del enunciado: **el controlador nunca usa `MongoCollection` ni `Document`**.

## 3. Orden recomendado

1. `initializeCollections` (colección `categorias`; "Juguetes" está inactiva para comprobar el filtro).
2. `Categoria`: atributos, `obtenerActivas()` y `toString()`.
3. `Producto`: atributos, constante `IVA`, `calcularPrecioIva`, `guardar()`.
4. FXML: `fx:controller="poo.pe5.controller.RegistrarProductoController"`, `#guardar`, `#cancelar`.
5. `RegistrarProductoController`.
6. `MainApp` → `RegistrarProducto.fxml`.

## 4. Decisiones clave

### Filtrar activas en el modelo
```java
for (Document d : MongoDBConnection.obtenerColeccion("categorias").find(eq("activo", true))) {
    categorias.add(new Categoria(d.getObjectId("_id"), d.getString("nombre"), d.getBoolean("activo")));
}
```
`toString()` devuelve `nombre`: así el `ComboBox<Categoria>` muestra el nombre y `getValue()` entrega el objeto completo (con su `id`).

### Precio con IVA en vivo
```java
private static final double IVA = 1.13;
public static double calcularPrecioIva(double precio) { return precio * IVA; }
```
En `initialize` se agrega un *listener*, porque el FXML no trae botón de cálculo:
```java
txtPrecio.textProperty().addListener((obs, anterior, nuevo) -> calcularPrecioIva());
```
Si el texto no es número se captura `NumberFormatException` y la etiqueta queda vacía. Con `100` muestra `113.00`.

### Validar antes de guardar
En el controlador: precio numérico, nombre y categoría presentes, precio > 0. El modelo vuelve a validar (`IllegalStateException`) como defensa.

### Guardar la referencia
`producto.setCategoriaId(categoria.getId())`: solo el `ObjectId`. Éxito → alerta + `limpiar()`; error → alerta con `e.getMessage()`.

## Comandos

Necesitas MongoDB en `localhost:27017`, JDK y Maven. Desde la carpeta del ejercicio:

```bash
mvn compile            # compila
mvn clean javafx:run   # abre la ventana
```

Cambia `DB_NAME` en `MongoDBConnection` por tu número de carnet (aquí quedó `RI25001`). Las colecciones y sus datos se crean solos la primera vez.
