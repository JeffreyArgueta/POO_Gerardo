# Solución paso a paso: Registrar Tarea (Técnico → Tarea)

Proyecto JavaFX + MongoDB, paquete base `poo.pe5` (igual que `EJEMPLO_P5`). Ruta del código: `src/main/java/poo/pe5/`.

## 1. Leer el enunciado y el diagrama

| Clase | Rol | Pista |
|---|---|---|
| `Tecnico` | **Padre** | Se lee de la BD; solo los `activo == true` |
| `Tarea` | **Hijo** | `Tarea "0..*" --> Tecnico`: guarda `tecnicoId` |

Es el mismo patrón que Animal/Especie: cambian los nombres y el padre tiene `dui` en lugar de solo `nombre`.

Requisitos: (3) el combo muestra solo técnicos activos; (4) al guardar la tarea se guarda la referencia al técnico, con mensaje de éxito o de error con el texto de la excepción.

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

1. **`MongoDBConnection.initializeCollections`**: colección `tecnicos` (Luis Ramírez está inactivo: no debe aparecer).
2. **`Tecnico`**: `id, dui, nombre, activo` + `obtenerActivos()` + `toString()` que devuelve `nombre`.
3. **`Tarea`**: `id, nombre, descripcion, tecnicoId` + `guardar()`.
4. **FXML**: `fx:controller="poo.pe5.controller.RegistrarTareaController"`, `onAction="#guardar"` y `onAction="#cancelar"`.
5. **`RegistrarTareaController`**.
6. **`MainApp`** → `RegistrarTarea.fxml`.

## 4. Decisiones clave

### Consulta con filtro (en el modelo)
```java
for (Document d : MongoDBConnection.obtenerColeccion("tecnicos").find(eq("activo", true))) {
    tecnicos.add(new Tecnico(d.getObjectId("_id"), d.getString("dui"), d.getString("nombre"), d.getBoolean("activo")));
}
```
Cada campo del `Document` se lee con el getter del tipo correcto (`getString`, `getBoolean`, `getObjectId`).

### `ComboBox<Tecnico>`
- Se llena en `initialize` con `cbTecnico.getItems().setAll(Tecnico.obtenerActivos())`.
- `toString()` devuelve el nombre, para que el combo sea legible.
- `cbTecnico.getValue().getId()` es lo que se guarda en la tarea.

### Guardar
```java
Tarea tarea = new Tarea();
tarea.setNombre(nombre);
tarea.setDescripcion(descripcion);
tarea.setTecnicoId(tecnico.getId());
tarea.guardar();
```
`Tarea.guardar()` lanza `IllegalStateException` si `tecnicoId` es `null` (no se puede guardar una tarea sin técnico) y luego hace `insertOne`.

### Éxito / error
`try { ...guardar(); alerta éxito; limpiar(); } catch (Exception e) { alerta error con e.getMessage(); }`.

## 5. Validaciones del controlador
Nombre y descripción no vacíos y técnico seleccionado; si no, alerta `WARNING` y `return` sin tocar la BD.

## Comandos

Necesitas MongoDB corriendo en `localhost:27017`, JDK y Maven. Desde la carpeta del ejercicio:

```bash
mvn compile        # compila
mvn clean javafx:run   # abre la ventana
```

Cambia `DB_NAME` en `MongoDBConnection` por tu número de carnet (en este repo quedó `RI25001`, como en `EJEMPLO_P5`). Las colecciones y sus datos se crean solos la primera vez.
