# Solución paso a paso: Citas médicas

Proyecto JavaFX + MongoDB, paquete base `poo.pe5` (el mismo del proyecto base de la práctica). Código en `src/main/java/poo/pe5/`.

## 1. Leer el enunciado y el diagrama

| Clase | Rol | Pista |
|---|---|---|
| `Medico` | **Padre** | Se lee de la BD; solo los `disponible == true` |
| `Cita` | **Hijo** | `Cita "0..*" --> Medico`: guarda `medicoId`; la fecha se guarda como texto `yyyy-MM-dd` |

Igual que Tarea/Tecnico, más un `DatePicker` con validación de fecha.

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

1. `initializeCollections` (colección `medicos`; la Dra. Campos está no disponible).
2. `Medico`: `obtenerDisponibles()` y `toString()` = `nombre + " - " + especialidad`.
3. `Cita`: atributos y `guardar()`.
4. FXML: `fx:controller`, `#guardar`, `#cancelar`.
5. `RegistrarCitaController`.
6. `MainApp` → `RegistrarCita.fxml`.

## 4. Decisiones clave

### El filtro es `disponible`, no `activo`
`find(eq("disponible", true))`. Es el mismo patrón, solo cambia el nombre del campo.

### `DatePicker`
`dpFecha.getValue()` devuelve un `LocalDate` o `null` si no eligió nada:
```java
if (fecha == null) -> falta un dato obligatorio
if (fecha.isBefore(LocalDate.now())) -> "La fecha de la cita no puede ser anterior a hoy."
```
Hoy sí es válido (`isBefore` es estricto). Se guarda `fecha.toString()`, que ya produce `yyyy-MM-dd`.

### Doble validación
El controlador valida para dar un mensaje amable; `Cita.guardar()` repite la regla de fecha (`LocalDate.parse(fecha).isBefore(LocalDate.now())`) porque el modelo es el responsable de no guardar datos inválidos.

### Guardar y errores
`cita.setMedicoId(medico.getId())` y `cita.guardar()` dentro de `try/catch`; en el `catch` se muestra `"Ocurrió un error: " + e.getMessage()` (por ejemplo si MongoDB está apagado).

## Comandos

Necesitas MongoDB en `localhost:27017`, JDK y Maven. Desde la carpeta del ejercicio:

```bash
mvn compile            # compila
mvn clean javafx:run   # abre la ventana
```

Cambia `DB_NAME` en `MongoDBConnection` por tu número de carnet (aquí quedó `RI25001`). Las colecciones y sus datos se crean solos la primera vez.
