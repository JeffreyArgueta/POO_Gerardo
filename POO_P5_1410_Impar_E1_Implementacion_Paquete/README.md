UNIVERSIDAD DE EL SALVADOR
FACULTAD DE INGENIERÍA Y ARQUITECTURA
ESCUELA DE INGENIERIA DE SISTEMAS INFORMATICOS
**PROGRAMACION ORIENTADA A OBJETOS**

# 5ª Práctica Evaluada

**Jueves, 3 de diciembre de 2026, 14:10 p.m.**

**Clave Impar**

## Indicaciones

- Desarrolle los ejercicios que se le presentan.
- Duración de la práctica: **120 minutos** que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual. Debe entregar un solo archivo comprimido que debe tener como nombre su número de carnet.
- Utilice el proyecto base que se encuentra en el aula virtual (PracticaEvaluada5), para implementar la solución que se le pide. **Proyectos que no cuenten con la estructura del proyecto base, no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.**
- Cree una base de datos en MongoDB que tenga como nombre su número de carnet. Cree las colecciones necesarias según el problema presentado.
- Las clases del modelo deben ser las responsables del acceso a los datos.

## Funcionalidad esperada

1. El usuario debe buscar al cliente que envía escribiendo su código y haciendo clic en el botón *Buscar cliente*. Si el cliente no está en la base de datos, debe mostrar un mensaje indicando que el cliente no se encuentra. Si se encuentra, debe mostrar el nombre en el campo correspondiente. Posteriormente realizará lo mismo para seleccionar el cliente que recibirá el paquete.
2. El sistema debe validar que no se seleccione el mismo cliente en la operación. Si el usuario selecciona el mismo cliente, el sistema debe mostrar un mensaje de error indicando que no se puede seleccionar el mismo cliente.
3. El sistema debe calcular el costo del paquete (costo = peso * 5.75).
4. Al guardar el paquete, debe guardarse la referencia a los clientes involucrados. Si se guarda correctamente, debe mostrar un mensaje de éxito. Si hay un error al guardar, debe mostrarse un mensaje de error con el texto de la excepción ocurrida.
5. Debe mostrarse el costo del paquete en la interfaz, en el control `lblCosto`.

## Clases del modelo base

```mermaid
classDiagram
    class Paquete {
        -ObjectId id
        -double pesoLibras
        -double costo
        -ObjectId clienteEnviaId
        -ObjectId clienteRecibeId
    }
    class Cliente {
        -ObjectId id
        -String codigo
        -String nombre
    }
    Paquete "0..*" --> Cliente : clienteEnvia
    Paquete "0..*" --> Cliente : clienteRecibe
```

## RegistrarPaquete.fxml

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.ColumnConstraints?>
<?import javafx.scene.layout.GridPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.RowConstraints?>
<?import javafx.scene.layout.VBox?>

<VBox prefHeight="520" prefWidth="660" spacing="16" style="-fx-background-color: white;"
      xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
    <padding>
        <Insets bottom="24" left="28" right="28" top="24" />
    </padding>

    <Label style="-fx-font-size: 22px; -fx-font-weight: bold;" text="Registrar paquete" />

    <GridPane hgap="12" vgap="12">
        <columnConstraints>
            <ColumnConstraints minWidth="170" />
            <ColumnConstraints hgrow="ALWAYS" />
        </columnConstraints>

        <!-- ===== Cliente que envía ===== -->
        <Label text="Código cliente envía:" GridPane.columnIndex="0" GridPane.rowIndex="0" />
        <TextField fx:id="txtCodigoEnvia" promptText="Código del cliente que envía"
                   GridPane.columnIndex="1" GridPane.rowIndex="0" />

        <HBox spacing="10" GridPane.columnIndex="1" GridPane.rowIndex="1">
            <Button text="Buscar cliente" />
            <Label fx:id="lblResultadoEnvia" style="-fx-text-fill: #b00020;" wrapText="true" />
        </HBox>

        <Label text="Nombre cliente envía:" GridPane.columnIndex="0" GridPane.rowIndex="2" />
        <TextField fx:id="txtNombreEnvia" editable="false"
                   promptText="Se completará al buscar el cliente"
                   GridPane.columnIndex="1" GridPane.rowIndex="2" />

        <!-- ===== Cliente que recibe ===== -->
        <Label text="Código cliente recibe:" GridPane.columnIndex="0" GridPane.rowIndex="3" />
        <TextField fx:id="txtCodigoRecibe" promptText="Código del cliente que recibe"
                   GridPane.columnIndex="1" GridPane.rowIndex="3" />

        <HBox spacing="10" GridPane.columnIndex="1" GridPane.rowIndex="4">
            <Button text="Buscar cliente" />
            <Label fx:id="lblResultadoRecibe" style="-fx-text-fill: #b00020;" wrapText="true" />
        </HBox>

        <Label text="Nombre cliente recibe:" GridPane.columnIndex="0" GridPane.rowIndex="5" />
        <TextField fx:id="txtNombreRecibe" editable="false"
                   promptText="Se completará al buscar el cliente"
                   GridPane.columnIndex="1" GridPane.rowIndex="5" />

        <!-- ===== Peso y costo ===== -->
        <Label text="Peso (libras):" GridPane.columnIndex="0" GridPane.rowIndex="6" />
        <TextField fx:id="txtPeso" promptText="Ingrese el peso en libras"
                   GridPane.columnIndex="1" GridPane.rowIndex="6" />

        <Label text="Costo:" GridPane.columnIndex="0" GridPane.rowIndex="7" />
        <Label fx:id="lblCosto" style="-fx-font-size: 16px; -fx-font-weight: bold;"
               GridPane.columnIndex="1" GridPane.rowIndex="7" />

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
    var clientes = db.getCollection("clientes");
    if (clientes.countDocuments() == 0) {
        List<Document> docs = Arrays.asList(
                new Document("codigo", "CLI-001").append("nombre", "María González"),
                new Document("codigo", "CLI-002").append("nombre", "Juan Pérez"),
                new Document("codigo", "CLI-003").append("nombre", "Ana Ramírez")
        );
        clientes.insertMany(docs);
    }
}
```

