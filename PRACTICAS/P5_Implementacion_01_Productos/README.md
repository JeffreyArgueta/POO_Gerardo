# PRÁCTICA · Tipo P5 · Ejercicio de Implementación: Productos y categorías

**Tipo de ejercicio:** `P5 – IMPLEMENTACIÓN (JavaFX + MongoDB)` · Formulario con `ComboBox` que muestra solo registros activos de la entidad padre (`Categoria`) y guarda la referencia en el hijo (`Producto`), con un cálculo en pantalla (se parece a *POO_P5_..._E1_Implementacion_...*, por ejemplo Animal y Tarea).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta.
- Duración sugerida: 120 minutos (incluye el tiempo de comprimir y entregar).
- Utilice como base el proyecto `EJEMPLO_P5` / `PracticaEvaluada5` (JavaFX + MongoDB, paquete `poo.pe5`). Proyectos que no cuenten con la estructura del proyecto base, no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.
- Cree una base de datos en MongoDB que tenga como nombre su número de carnet. Cree las colecciones necesarias según el problema presentado.
- Las clases del modelo deben ser las responsables del acceso a los datos (el controlador no usa `MongoCollection` ni `Document`).

## Funcionalidad esperada

1. El formulario debe mostrar únicamente las categorías que tengan estado activo (`activo == true`) en el control `cbCategoria`. En el combo se debe ver el nombre de la categoría.
2. El sistema debe calcular el precio con IVA (`precioIva = precio * 1.13`) y mostrarlo en el control `lblPrecioIva` mientras el usuario escribe el precio. Si el texto no es un número, la etiqueta queda vacía.
3. El nombre, el precio y la categoría son obligatorios. El precio debe ser un número mayor que 0; si no, debe mostrar un mensaje de validación y no guardar.
4. Al guardar los datos del producto también se debe guardar la referencia a la categoría seleccionada. Si se guarda correctamente, debe mostrar un mensaje de éxito y limpiar el formulario. Si hay un error al guardar, debe mostrarse un mensaje de error con el texto de la excepción ocurrida.

## Clases del modelo base

```mermaid
classDiagram
    class Producto {
        -ObjectId id
        -String nombre
        -double precio
        -String descripcion
        -ObjectId categoriaId
    }
    class Categoria {
        -ObjectId id
        -String nombre
        -boolean activo
    }
    Producto "0..*" --> Categoria
```

## RegistrarProducto.fxml

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextArea?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.ColumnConstraints?>
<?import javafx.scene.layout.GridPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>

<VBox prefHeight="560" prefWidth="560" spacing="16" style="-fx-background-color: white;"
      xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
    <padding>
        <Insets bottom="24" left="28" right="28" top="24" />
    </padding>

    <Label style="-fx-font-size: 22px; -fx-font-weight: bold;" text="Registrar producto" />

    <GridPane hgap="12" vgap="12">
        <columnConstraints>
            <ColumnConstraints minWidth="170" />
            <ColumnConstraints hgrow="ALWAYS" />
        </columnConstraints>

        <Label text="Nombre:" GridPane.columnIndex="0" GridPane.rowIndex="0" />
        <TextField fx:id="txtNombre" promptText="Nombre del producto"
                   GridPane.columnIndex="1" GridPane.rowIndex="0" />
        <Label text="Precio:" GridPane.columnIndex="0" GridPane.rowIndex="1" />
        <TextField fx:id="txtPrecio" promptText="Precio sin IVA"
                   GridPane.columnIndex="1" GridPane.rowIndex="1" />
        <Label text="Precio con IVA:" GridPane.columnIndex="0" GridPane.rowIndex="2" />
        <Label fx:id="lblPrecioIva" style="-fx-font-size: 16px; -fx-font-weight: bold;"
               GridPane.columnIndex="1" GridPane.rowIndex="2" />
        <Label text="Categoría:" GridPane.columnIndex="0" GridPane.rowIndex="3" />
        <ComboBox fx:id="cbCategoria" maxWidth="Infinity" promptText="Seleccione una categoría"
                  GridPane.columnIndex="1" GridPane.rowIndex="3" />
        <Label text="Descripción:" GridPane.columnIndex="0" GridPane.rowIndex="4" />
        <TextArea fx:id="txtDescripcion" prefRowCount="3" promptText="Descripción del producto" wrapText="true"
                  GridPane.columnIndex="1" GridPane.rowIndex="4" />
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
    var collection = db.getCollection("categorias");
    if (collection.countDocuments() == 0) {
        List<Document> categorias = Arrays.asList(
                new Document("nombre", "Electrónica").append("activo", true),
                new Document("nombre", "Papelería").append("activo", true),
                new Document("nombre", "Juguetes").append("activo", false));

        collection.insertMany(categorias);
    }
}
```

## Casos de prueba sugeridos

| # | Acción | Resultado esperado |
|---|---|---|
| 1 | Abrir el formulario | El combo muestra solo "Electrónica" y "Papelería" ("Juguetes" no aparece) |
| 2 | Escribir precio `100` | `lblPrecioIva` muestra `113.00` |
| 3 | Escribir precio `abc` | `lblPrecioIva` queda vacía; al guardar, mensaje de validación |
| 4 | Precio `-5` o `0` | Mensaje: el precio debe ser mayor que 0; no se guarda |
| 5 | Guardar sin elegir categoría | Mensaje de validación |
| 6 | Datos válidos | Mensaje de éxito; en `productos` queda un documento con `categoriaId` |

## Pistas

- La colección que se consulta es `categorias`; la que se escribe es `productos`.
- Filtre en el modelo (`Categoria.obtenerActivas()`) con `eq("activo", true)`, no en el controlador.
- Sobrescriba `toString()` en `Categoria` para que el combo muestre el nombre.
- Guarde solo `categoriaId` (un `ObjectId`), no el objeto completo.
- Defina el 1.13 como constante (`private static final double`).
