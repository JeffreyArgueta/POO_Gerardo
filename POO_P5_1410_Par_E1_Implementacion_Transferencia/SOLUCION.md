# Solución paso a paso: Registrar Transferencia (dos Cuentas → Transferencia)

Proyecto JavaFX + MongoDB, paquete base `poo.pe5` (igual que `EJEMPLO_P5`). Ruta del código: `src/main/java/poo/pe5/`.

## 1. Leer el enunciado y el diagrama

| Clase | Rol | Pista |
|---|---|---|
| `Cuenta` | Entidad que se **busca por código** | Modelo: `nombre`; **en la BD el campo se llama `titular`** |
| `Transferencia` | Lo que se **guarda** | Dos flechas a `Cuenta` (`cuentaOrigen`, `cuentaDestino`) → `cuentaOrigenId`, `cuentaDestinoId` |

Es el mismo patrón que Paquete: dos búsquedas por código, validar que no sean la misma, un cálculo y un guardado con dos referencias.

Requisitos: (1) buscar cuenta origen y destino por código; (2) no permitir la misma cuenta; (3) `comision = monto * 0.02`; (4) guardar con referencias y mostrar éxito/error; (5) mostrar la comisión en `lblComision`.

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

1. **`MongoDBConnection.initializeCollections`**: colección `cuentas` (CTA-001..003 con `titular` y `saldo`).
2. **`Cuenta`**: `id, codigo, nombre, saldo` + `obtenerPorCodigo(String)`.
3. **`Transferencia`**: atributos, constante `PORCENTAJE_COMISION`, `calcularComision`, `guardar()`.
4. **FXML**: `fx:controller`, `#buscarCuentaOrigen`, `#buscarCuentaDestino`, `#guardar`, `#cancelar`.
5. **`RegistrarTransferenciaController`**.
6. **`MainApp`** → `RegistrarTransferencia.fxml`.

## 4. Decisiones clave

### Trampa: `titular` vs `nombre`
El enunciado inserta `new Document("codigo", ...).append("titular", ...)`, pero la clase del diagrama tiene `nombre`. Al convertir el documento hay que leer **el nombre del campo en la BD**:
```java
new Cuenta(d.getObjectId("_id"), d.getString("codigo"), d.getString("titular"), d.getDouble("saldo"));
```
Si pones `d.getString("nombre")` obtienes `null` y el campo "Titular" no se llena. Además `saldo` se inserta como `1500.0` (double), por eso `getDouble`.

### Buscar en el modelo
`Cuenta.obtenerPorCodigo(codigo)` usa `find(eq("codigo", codigo)).first()` y devuelve `null` si no existe → el controlador muestra "La cuenta no se encuentra." en `lblResultadoOrigen` / `lblResultadoDestino`.

### Dos búsquedas, un método auxiliar
`buscar(txtCodigo, txtNombre, lblResultado, otra)` sirve a ambos botones. Recibe la cuenta ya elegida del **otro** lado y compara `ObjectId`:
```java
if (otra != null && otra.getId().equals(c.getId())) {
    mostrarAlerta(ERROR, "Error", "No se puede seleccionar la misma cuenta.");
    return null;
}
```
Esto cubre ambos órdenes (buscar primero origen o primero destino).

### Calcular la comisión
```java
private static final double PORCENTAJE_COMISION = 0.02;
public static double calcularComision(double monto) { return monto * PORCENTAJE_COMISION; }
```
Un *listener* en `txtMonto` actualiza `lblComision` al escribir (el FXML no trae botón de cálculo). Ejemplo: monto 100 → comisión `$2.00`.

### Guardar
El controlador asigna `monto`, `cuentaOrigenId`, `cuentaDestinoId` y llama `transferencia.guardar()`. El modelo valida (cuentas distintas, monto > 0), calcula la `comision` y hace `insertOne` con `{cuentaOrigenId, cuentaDestinoId, monto, comision}`. No se pide modificar saldos, así que no se tocan.

## 5. Validaciones
- Código vacío al buscar → `WARNING`.
- Monto no numérico o cuentas sin buscar → `WARNING` en `guardar()`.
- Excepción al guardar → `ERROR` con `e.getMessage()`.

## Comandos

Necesitas MongoDB corriendo en `localhost:27017`, JDK y Maven. Desde la carpeta del ejercicio:

```bash
mvn compile        # compila
mvn clean javafx:run   # abre la ventana
```

Cambia `DB_NAME` en `MongoDBConnection` por tu número de carnet (en este repo quedó `RI25001`, como en `EJEMPLO_P5`). Las colecciones y sus datos se crean solos la primera vez.
