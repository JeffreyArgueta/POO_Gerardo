# Solución paso a paso: Registrar Animal (Especie → Animal)

Proyecto JavaFX + MongoDB, paquete base `poo.pe5` (igual que `EJEMPLO_P5`). Ruta del código: `src/main/java/poo/pe5/`.

## 1. Leer el enunciado y el diagrama

| Clase | Rol | Pista |
|---|---|---|
| `Especie` | **Padre** (el "uno") | Se **lee** de la BD; solo se muestran las `activo == true` |
| `Animal` | **Hijo** (el "muchos") | `Animal "0..*" --> Especie`: guarda `especieId` (una referencia, no el objeto) |

Las anotaciones a mano del enunciado (Especie = Facultad, Animal = Carreras) lo dicen igual: un padre con muchos hijos; el hijo guarda el `ObjectId` del padre.

Requisitos funcionales: (1) el combo muestra solo especies activas; (2) al guardar, el animal lleva la referencia a la especie y se muestra éxito o el texto de la excepción.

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

1. **`MongoDBConnection.initializeCollections`**: pega el método del enunciado (colección `especies`, con una inactiva "Ave" para comprobar el filtro).
2. **`Especie`**: atributos `id, nombre, activo`, getters/setters y un método estático de consulta.
3. **`Animal`**: atributos, `guardar()` y `toDocument()`.
4. **FXML**: agregar `fx:controller="poo.pe5.controller.RegistrarAnimalController"` en el `VBox` y `onAction="#guardar"` / `onAction="#cancelar"` en los botones.
5. **`RegistrarAnimalController`**.
6. **`MainApp`**: apuntar a `RegistrarAnimal.fxml`.

## 4. Decisiones clave

### Filtrar activas en el modelo
```java
public static List<Especie> obtenerActivas() {
    List<Especie> especies = new ArrayList<>();
    for (Document d : MongoDBConnection.obtenerColeccion("especies").find(eq("activo", true))) {
        especies.add(new Especie(d.getObjectId("_id"), d.getString("nombre"), d.getBoolean("activo")));
    }
    return especies;
}
```
- El filtro `eq("activo", true)` se hace **en Mongo**, no con un `if` en el controlador.
- Se convierte cada `Document` a un objeto `Especie` (así el controlador trabaja con objetos, no con documentos).

### `toString()` en `Especie`
El `ComboBox<Especie>` muestra lo que devuelve `toString()`. Con `return nombre;` el usuario ve "Canino", "Felino", y al mismo tiempo `cbEspecie.getValue()` te da el objeto completo (con su `id`). Sin esto verías `poo.pe5.model.Especie@3f2a...`.

### Llenar el combo en `initialize`
```java
cbEspecie.getItems().setAll(Especie.obtenerActivas());
```
Se ejecuta al abrir la ventana. El controlador implementa `Initializable` para eso.

### Guardar la referencia
```java
animal.setEspecieId(especie.getId());   // solo el ObjectId
animal.guardar();
```
El documento queda `{nombre, raza, caracteristicas, especieId}`. `guardar()` está en `Animal` (el modelo), y hace `insertOne` si `id == null` (patrón del ejemplo).

### Éxito / error
El `try/catch` rodea a `guardar()`. En el `catch` se muestra `"Ocurrió un error: " + e.getMessage()`: es exactamente "mensaje de error con el texto de la excepción".

### Campo `caracteristicas`
El FXML trae un `TextArea` de características que el diagrama no lista. Se agregó el atributo `caracteristicas` a `Animal` para no perder el dato.

## 5. Validaciones del controlador
Antes de guardar: nombre, raza y especie no vacíos (`cbEspecie.getValue() == null` significa que no eligió). Si falta algo, alerta `WARNING` y `return`.

## Comandos

Necesitas MongoDB corriendo en `localhost:27017`, JDK y Maven. Desde la carpeta del ejercicio:

```bash
mvn compile        # compila
mvn clean javafx:run   # abre la ventana
```

Cambia `DB_NAME` en `MongoDBConnection` por tu número de carnet (en este repo quedó `RI25001`, como en `EJEMPLO_P5`). Las colecciones y sus datos se crean solos la primera vez.
