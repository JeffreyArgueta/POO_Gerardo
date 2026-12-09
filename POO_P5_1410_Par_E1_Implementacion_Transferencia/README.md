UNIVERSIDAD DE EL SALVADOR
FACULTAD DE INGENIERÍA Y ARQUITECTURA
ESCUELA DE INGENIERIA DE SISTEMAS INFORMATICOS
**PROGRAMACION ORIENTADA A OBJETOS**

# 5ª Práctica Evaluada

**Jueves, 3 de diciembre de 2026, 14:10 p.m.**

**Clave Par**

## Indicaciones

- Desarrolle los ejercicios que se le presentan.
- Duración de la práctica: **120 minutos** que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual. Debe entregar un solo archivo comprimido que debe tener como nombre su número de carnet.
- Utilice el proyecto base que se encuentra en el aula virtual (PracticaEvaluada5), para implementar la solución que se le pide. **Proyectos que no cuenten con la estructura del proyecto base, no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.**
- Cree una base de datos en MongoDB que tenga como nombre su número de carnet. Cree las colecciones necesarias según el problema presentado.
- Las clases del modelo deben ser las responsables del acceso a los datos.

## Funcionalidad esperada

1. El usuario debe buscar la cuenta origen escribiendo su código y haciendo clic en el botón *Buscar cuenta*. Si la cuenta no está en la base de datos, debe mostrar un mensaje indicando que la cuenta no se encuentra. Si se encuentra, debe mostrar el titular en el campo correspondiente. Posteriormente realizará lo mismo para seleccionar la cuenta destino de la transferencia.
2. El sistema debe validar que no se seleccione la misma cuenta en la operación. Si el usuario selecciona la misma cuenta, el sistema debe mostrar un mensaje de error indicando que no se puede seleccionar la misma cuenta.
3. El sistema debe calcular la comisión de la transferencia (comision = monto * 0.02).
4. Al guardar la transferencia, debe guardarse la referencia a las cuentas involucradas. Si se guarda correctamente, debe mostrar un mensaje de éxito. Si hay un error al guardar, debe mostrarse un mensaje de error con el texto de la excepción ocurrida.
5. Debe mostrarse la comisión de la transferencia en la interfaz, en el control `lblComision`.

## Clases del modelo base

```mermaid
classDiagram
    class Transferencia {
        -ObjectId id
        -ObjectId cuentaOrigenId
        -ObjectId cuentaDestinoId
        -double monto
        -double comision
    }
    class Cuenta {
        -ObjectId id
        -String codigo
        -String nombre
        -double saldo
    }
    Transferencia "0..*" --> Cuenta : cuentaOrigen
    Transferencia "0..*" --> Cuenta : cuentaDestino
```

## RegistrarTransferencia.fxml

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

    <Label style="-fx-font-size: 22px; -fx-font-weight: bold;" text="Registrar transferencia" />

    <GridPane hgap="12" vgap="12">
        <columnConstraints>
            <ColumnConstraints minWidth="170" />
            <ColumnConstraints hgrow="ALWAYS" />
        </columnConstraints>

        <!-- ===== Cuenta origen ===== -->
        <Label text="Código cuenta origen:" GridPane.columnIndex="0" GridPane.rowIndex="0" />
        <TextField fx:id="txtCodigoOrigen" promptText="Código de la cuenta de origen"
                   GridPane.columnIndex="1" GridPane.rowIndex="0" />

        <HBox spacing="10" GridPane.columnIndex="1" GridPane.rowIndex="1">
            <Button text="Buscar cuenta" />
            <Label fx:id="lblResultadoOrigen" style="-fx-text-fill: #b00020;" wrapText="true" />
        </HBox>

        <Label text="Titular cuenta origen:" GridPane.columnIndex="0" GridPane.rowIndex="2" />
        <TextField fx:id="txtNombreOrigen" editable="false"
                   promptText="Se completará al buscar la cuenta"
                   GridPane.columnIndex="1" GridPane.rowIndex="2" />

        <!-- ===== Cuenta destino ===== -->
        <Label text="Código cuenta destino:" GridPane.columnIndex="0" GridPane.rowIndex="3" />
        <TextField fx:id="txtCodigoDestino" promptText="Código de la cuenta de destino"
                   GridPane.columnIndex="1" GridPane.rowIndex="3" />

        <HBox spacing="10" GridPane.columnIndex="1" GridPane.rowIndex="4">
            <Button text="Buscar cuenta" />
            <Label fx:id="lblResultadoDestino" style="-fx-text-fill: #b00020;" wrapText="true" />
        </HBox>

        <Label text="Titular cuenta destino:" GridPane.columnIndex="0" GridPane.rowIndex="5" />
        <TextField fx:id="txtNombreDestino" editable="false"
                   promptText="Se completará al buscar la cuenta"
                   GridPane.columnIndex="1" GridPane.rowIndex="5" />

        <!-- ===== Monto y comisión ===== -->
        <Label text="Monto:" GridPane.columnIndex="0" GridPane.rowIndex="6" />
        <TextField fx:id="txtMonto" promptText="Ingrese el monto a transferir"
                   GridPane.columnIndex="1" GridPane.rowIndex="6" />

        <Label text="Comisión:" GridPane.columnIndex="0" GridPane.rowIndex="7" />
        <Label fx:id="lblComision" style="-fx-font-size: 16px; -fx-font-weight: bold;"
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
    var cuentas = db.getCollection("cuentas");
    if (cuentas.countDocuments() == 0) {
        List<Document> docs = Arrays.asList(
                new Document("codigo", "CTA-001").append("titular", "María González")
                        .append("saldo", 1500.0),
                new Document("codigo", "CTA-002").append("titular", "Juan Pérez")
                        .append("saldo", 2300.0),
                new Document("codigo", "CTA-003").append("titular", "Ana Ramírez")
                        .append("saldo", 800.0)
        );
        cuentas.insertMany(docs);
    }
}
```

