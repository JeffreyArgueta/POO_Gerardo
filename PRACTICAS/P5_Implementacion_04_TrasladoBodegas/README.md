# PRÁCTICA · Tipo P5 · Ejercicio de Implementación: Traslado entre bodegas

**Tipo de ejercicio:** `P5 – IMPLEMENTACIÓN (JavaFX + MongoDB)` · Dos búsquedas por código sobre la **misma** entidad (`Bodega`), validación de que no sea la misma y validación contra las existencias de la bodega de origen (se parece a *POO_P5_..._E1_Implementacion_...*, por ejemplo Paquete y Transferencia).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta.
- Duración sugerida: 120 minutos (incluye el tiempo de comprimir y entregar).
- Utilice como base el proyecto `EJEMPLO_P5` / `PracticaEvaluada5` (JavaFX + MongoDB, paquete `poo.pe5`). Proyectos que no cuenten con la estructura del proyecto base, no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.
- Cree una base de datos en MongoDB que tenga como nombre su número de carnet. Cree las colecciones necesarias según el problema presentado.
- Las clases del modelo deben ser las responsables del acceso a los datos (el controlador no usa `MongoCollection` ni `Document`).

## Funcionalidad esperada

1. El usuario debe buscar la bodega de origen escribiendo su código y haciendo clic en el botón *Buscar bodega*. Si la bodega no está en la base de datos, debe mostrar el mensaje "La bodega no se encuentra". Si se encuentra, debe mostrar su nombre y sus existencias. Posteriormente realizará lo mismo para la bodega de destino (en esta solo se muestra el nombre).
2. El sistema debe validar que no se seleccione la misma bodega en la operación. Si el usuario selecciona la misma bodega, el sistema debe mostrar un mensaje de error indicando que no se puede seleccionar la misma bodega.
3. La cantidad debe ser un número entero mayor que 0 y **no puede ser mayor que las existencias de la bodega de origen**. Si lo es, debe mostrar un mensaje de error y no guardar.
4. El sistema debe calcular el costo del flete (`costoFlete = cantidad * 0.15`) y mostrarlo en el control `lblCostoFlete` mientras el usuario escribe la cantidad.
5. Al guardar el traslado, debe guardarse la referencia a las bodegas involucradas. Si se guarda correctamente, debe mostrar un mensaje de éxito. Si hay un error al guardar, debe mostrarse un mensaje de error con el texto de la excepción ocurrida.

## Clases del modelo base

```mermaid
classDiagram
    class Traslado {
        -ObjectId id
        -ObjectId bodegaOrigenId
        -ObjectId bodegaDestinoId
        -int cantidad
        -double costoFlete
    }
    class Bodega {
        -ObjectId id
        -String codigo
        -String nombre
        -int existencias
    }
    Traslado "0..*" --> Bodega : bodegaOrigen
    Traslado "0..*" --> Bodega : bodegaDestino
```

## RegistrarTraslado.fxml

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.ColumnConstraints?>
<?import javafx.scene.layout.GridPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>

<VBox prefHeight="640" prefWidth="660" spacing="16" style="-fx-background-color: white;"
      xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
    <padding>
        <Insets bottom="24" left="28" right="28" top="24" />
    </padding>

    <Label style="-fx-font-size: 22px; -fx-font-weight: bold;" text="Registrar traslado" />

    <GridPane hgap="12" vgap="12">
        <columnConstraints>
            <ColumnConstraints minWidth="170" />
            <ColumnConstraints hgrow="ALWAYS" />
        </columnConstraints>

        <!-- ===== Bodega origen ===== -->
        <Label text="Código bodega origen:" GridPane.columnIndex="0" GridPane.rowIndex="0" />
        <TextField fx:id="txtCodigoOrigen" promptText="Código de la bodega de origen"
                   GridPane.columnIndex="1" GridPane.rowIndex="0" />
        <HBox spacing="10" GridPane.columnIndex="1" GridPane.rowIndex="1">
            <Button text="Buscar bodega" />
            <Label fx:id="lblResultadoOrigen" style="-fx-text-fill: #b00020;" wrapText="true" />
        </HBox>
        <Label text="Nombre bodega origen:" GridPane.columnIndex="0" GridPane.rowIndex="2" />
        <TextField fx:id="txtNombreOrigen" editable="false" promptText="Se completará al buscar la bodega"
                   GridPane.columnIndex="1" GridPane.rowIndex="2" />
        <Label text="Existencias origen:" GridPane.columnIndex="0" GridPane.rowIndex="3" />
        <TextField fx:id="txtExistenciasOrigen" editable="false" promptText="Se completará al buscar la bodega"
                   GridPane.columnIndex="1" GridPane.rowIndex="3" />
        <!-- ===== Bodega destino ===== -->
        <Label text="Código bodega destino:" GridPane.columnIndex="0" GridPane.rowIndex="4" />
        <TextField fx:id="txtCodigoDestino" promptText="Código de la bodega de destino"
                   GridPane.columnIndex="1" GridPane.rowIndex="4" />
        <HBox spacing="10" GridPane.columnIndex="1" GridPane.rowIndex="5">
            <Button text="Buscar bodega" />
            <Label fx:id="lblResultadoDestino" style="-fx-text-fill: #b00020;" wrapText="true" />
        </HBox>
        <Label text="Nombre bodega destino:" GridPane.columnIndex="0" GridPane.rowIndex="6" />
        <TextField fx:id="txtNombreDestino" editable="false" promptText="Se completará al buscar la bodega"
                   GridPane.columnIndex="1" GridPane.rowIndex="6" />
        <!-- ===== Cantidad y flete ===== -->
        <Label text="Cantidad:" GridPane.columnIndex="0" GridPane.rowIndex="7" />
        <TextField fx:id="txtCantidad" promptText="Unidades a trasladar"
                   GridPane.columnIndex="1" GridPane.rowIndex="7" />
        <Label text="Costo de flete:" GridPane.columnIndex="0" GridPane.rowIndex="8" />
        <Label fx:id="lblCostoFlete" style="-fx-font-size: 16px; -fx-font-weight: bold;"
               GridPane.columnIndex="1" GridPane.rowIndex="8" />
    </GridPane>

    <HBox alignment="CENTER_RIGHT" spacing="10">
        <Button cancelButton="true" text="Cancelar" />
        <Button defaultButton="true" style="-fx-font-weight: bold;" text="Guardar" />
    </HBox>
</VBox>
```

## Métodos a modificar y/o agregar en MongoDBConnection

```java
private static void initializeCollections(MongoDatabase db) {
    var bodegas = db.getCollection("bodegas");
    if (bodegas.countDocuments() == 0) {
        List<Document> docs = Arrays.asList(
                new Document("codigo", "BOD-001").append("nombre", "Bodega Central").append("existencias", 500),
                new Document("codigo", "BOD-002").append("nombre", "Bodega Norte").append("existencias", 120),
                new Document("codigo", "BOD-003").append("nombre", "Bodega Sur").append("existencias", 0)
        );
        bodegas.insertMany(docs);
    }
}
```

## Casos de prueba sugeridos

| # | Acción | Resultado esperado |
|---|---|---|
| 1 | Buscar origen `BOD-999` | "La bodega no se encuentra" |
| 2 | Buscar origen `BOD-001` | Se muestra "Bodega Central" y existencias `500` |
| 3 | Buscar destino `BOD-001` con origen `BOD-001` | Error: no se puede seleccionar la misma bodega |
| 4 | Buscar destino `BOD-002` | Se muestra "Bodega Norte" |
| 5 | Cantidad `100` | `lblCostoFlete` = `15.00` |
| 6 | Cantidad `600` con origen `BOD-001` | Error: la cantidad supera las existencias; no se guarda |
| 7 | Cantidad `0`, `-3` o `abc` | Mensaje de validación |
| 8 | Todo válido | Mensaje de éxito; en `traslados` quedan ambos ids, `cantidad` y `costoFlete` |

## Pistas

- `existencias` es un entero en la BD: léalo con `d.getInteger("existencias")`.
- Un método auxiliar `buscar(txtCodigo, txtNombre, lblResultado, otra)` evita duplicar el código de las dos búsquedas.
- Compare las bodegas por `ObjectId`, no por nombre.
- La validación contra existencias puede ir en el modelo (`Traslado.guardar()` lanza excepción) y el controlador la muestra en el `catch`.
- Use una constante para `0.15`.
