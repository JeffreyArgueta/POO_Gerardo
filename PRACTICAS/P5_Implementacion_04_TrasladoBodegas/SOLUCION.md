# Solución paso a paso: Traslado entre bodegas

Proyecto JavaFX + MongoDB, paquete base `poo.pe5` (el mismo del proyecto base de la práctica). Código en `src/main/java/poo/pe5/`.

## 1. Leer el enunciado y el diagrama

| Clase | Rol | Pista |
|---|---|---|
| `Bodega` | Se **busca por código** (dos veces) | `existencias` es `int` |
| `Traslado` | Lo que se **guarda** | `Traslado "0..*" --> Bodega` dos veces: `bodegaOrigenId`, `bodegaDestinoId` |

Mismo patrón que Transferencia (misma entidad dos veces) más una regla nueva: la cantidad no puede superar las existencias del origen.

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

1. `initializeCollections` (`bodegas`; BOD-003 tiene 0 existencias).
2. `Bodega.obtenerPorCodigo` (usa `d.getInteger("existencias")`).
3. `Traslado`: constante, `calcularCostoFlete`, `guardar(Bodega origen)`.
4. FXML: `#buscarBodegaOrigen`, `#buscarBodegaDestino`, `#guardar`, `#cancelar`.
5. `RegistrarTrasladoController`.
6. `MainApp` → `RegistrarTraslado.fxml`.

## 4. Decisiones clave

### Un método auxiliar para las dos búsquedas
`buscar(txtCodigo, txtNombre, lblResultado, otra)` sirve a ambos botones y recibe la bodega ya elegida del **otro** lado:
```java
if (otra != null && otra.getId().equals(b.getId())) {
    mostrarAlerta(ERROR, "Error", "No se puede seleccionar la misma bodega.");
    return null;
}
```
Se comparan `ObjectId`, no nombres. Al buscar el origen se muestran además sus existencias en `txtExistenciasOrigen`.

### Regla de existencias en el modelo
`Traslado.guardar(Bodega origen)` recibe la bodega de origen completa para poder comparar:
```java
if (cantidad > origen.getExistencias())
    throw new IllegalStateException("La cantidad supera las existencias de la bodega de origen.");
```
Además valida: ambas bodegas presentes, no son la misma, cantidad > 0. El controlador solo muestra el mensaje en el `catch`. Con BOD-001 (500): `600` falla, `100` pasa.

### Costo del flete
```java
private static final double COSTO_FLETE_POR_UNIDAD = 0.15;
public static double calcularCostoFlete(int cantidad) { return cantidad * COSTO_FLETE_POR_UNIDAD; }
```
`lblCostoFlete` se actualiza con un *listener* en `txtCantidad` (100 → `15.00`). `guardar` recalcula `costoFlete` para no depender de lo que mostró la interfaz.

### Qué se guarda
`{bodegaOrigenId, bodegaDestinoId, cantidad, costoFlete}`. No se pide descontar existencias, así que no se modifican.

## Comandos

Necesitas MongoDB en `localhost:27017`, JDK y Maven. Desde la carpeta del ejercicio:

```bash
mvn compile            # compila
mvn clean javafx:run   # abre la ventana
```

Cambia `DB_NAME` en `MongoDBConnection` por tu número de carnet (aquí quedó `RI25001`). Las colecciones y sus datos se crean solos la primera vez.
