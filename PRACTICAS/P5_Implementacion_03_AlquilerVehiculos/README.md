# PRÁCTICA · Tipo P5 · Ejercicio de Implementación: Alquiler de vehículos

**Tipo de ejercicio:** `P5 – IMPLEMENTACIÓN (JavaFX + MongoDB)` · Dos búsquedas por código sobre entidades **distintas** (`Cliente` y `Vehiculo`), validación de disponibilidad y cálculo con descuento (se parece a *POO_P5_..._E1_Implementacion_...*, por ejemplo Paquete y Transferencia).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta.
- Duración sugerida: 120 minutos (incluye el tiempo de comprimir y entregar).
- Utilice como base el proyecto `EJEMPLO_P5` / `PracticaEvaluada5` (JavaFX + MongoDB, paquete `poo.pe5`). Proyectos que no cuenten con la estructura del proyecto base, no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.
- Cree una base de datos en MongoDB que tenga como nombre su número de carnet. Cree las colecciones necesarias según el problema presentado.
- Las clases del modelo deben ser las responsables del acceso a los datos (el controlador no usa `MongoCollection` ni `Document`).

## Funcionalidad esperada

1. El usuario debe buscar al cliente escribiendo su DUI y haciendo clic en el botón *Buscar cliente*. Si el cliente no está en la base de datos, debe mostrar el mensaje "El cliente no se encuentra" en `lblResultadoCliente`. Si se encuentra, debe mostrar su nombre en el campo correspondiente.
2. El usuario debe buscar el vehículo escribiendo su placa y haciendo clic en el botón *Buscar vehículo*. Si el vehículo no está en la base de datos, debe mostrar el mensaje "El vehículo no se encuentra" en `lblResultadoVehiculo`. Si se encuentra, debe mostrar el modelo y la tarifa diaria.
3. Si el vehículo existe pero no está disponible (`disponible == false`), el sistema debe mostrar un mensaje de error indicando que el vehículo no está disponible y no debe quedar seleccionado.
4. El sistema debe calcular el total a pagar (`total = dias * tarifaDiaria`). Si el alquiler es de **más de 7 días**, se aplica un descuento del 10 % sobre el total. El total se muestra en `lblTotal` mientras el usuario escribe los días.
5. Los días deben ser un número entero mayor que 0.
6. Al guardar el alquiler, debe guardarse la referencia al cliente y al vehículo. Si se guarda correctamente, debe mostrar un mensaje de éxito. Si hay un error al guardar, debe mostrarse un mensaje de error con el texto de la excepción ocurrida.

## Clases del modelo base

```mermaid
classDiagram
    class Alquiler {
        -ObjectId id
        -ObjectId clienteId
        -ObjectId vehiculoId
        -int dias
        -double total
    }
    class Cliente {
        -ObjectId id
        -String dui
        -String nombre
    }
    class Vehiculo {
        -ObjectId id
        -String placa
        -String modelo
        -double tarifaDiaria
        -boolean disponible
    }
    Alquiler "0..*" --> Cliente
    Alquiler "0..*" --> Vehiculo
```

## RegistrarAlquiler.fxml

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

    <Label style="-fx-font-size: 22px; -fx-font-weight: bold;" text="Registrar alquiler" />

    <GridPane hgap="12" vgap="12">
        <columnConstraints>
            <ColumnConstraints minWidth="170" />
            <ColumnConstraints hgrow="ALWAYS" />
        </columnConstraints>

        <!-- ===== Cliente ===== -->
        <Label text="DUI cliente:" GridPane.columnIndex="0" GridPane.rowIndex="0" />
        <TextField fx:id="txtDuiCliente" promptText="DUI del cliente"
                   GridPane.columnIndex="1" GridPane.rowIndex="0" />
        <HBox spacing="10" GridPane.columnIndex="1" GridPane.rowIndex="1">
            <Button text="Buscar cliente" />
            <Label fx:id="lblResultadoCliente" style="-fx-text-fill: #b00020;" wrapText="true" />
        </HBox>
        <Label text="Nombre cliente:" GridPane.columnIndex="0" GridPane.rowIndex="2" />
        <TextField fx:id="txtNombreCliente" editable="false" promptText="Se completará al buscar el cliente"
                   GridPane.columnIndex="1" GridPane.rowIndex="2" />
        <!-- ===== Vehículo ===== -->
        <Label text="Placa vehículo:" GridPane.columnIndex="0" GridPane.rowIndex="3" />
        <TextField fx:id="txtPlaca" promptText="Placa del vehículo"
                   GridPane.columnIndex="1" GridPane.rowIndex="3" />
        <HBox spacing="10" GridPane.columnIndex="1" GridPane.rowIndex="4">
            <Button text="Buscar vehículo" />
            <Label fx:id="lblResultadoVehiculo" style="-fx-text-fill: #b00020;" wrapText="true" />
        </HBox>
        <Label text="Modelo:" GridPane.columnIndex="0" GridPane.rowIndex="5" />
        <TextField fx:id="txtModelo" editable="false" promptText="Se completará al buscar el vehículo"
                   GridPane.columnIndex="1" GridPane.rowIndex="5" />
        <Label text="Tarifa diaria:" GridPane.columnIndex="0" GridPane.rowIndex="6" />
        <TextField fx:id="txtTarifa" editable="false" promptText="Se completará al buscar el vehículo"
                   GridPane.columnIndex="1" GridPane.rowIndex="6" />
        <!-- ===== Días y total ===== -->
        <Label text="Días de alquiler:" GridPane.columnIndex="0" GridPane.rowIndex="7" />
        <TextField fx:id="txtDias" promptText="Ingrese la cantidad de días"
                   GridPane.columnIndex="1" GridPane.rowIndex="7" />
        <Label text="Total a pagar:" GridPane.columnIndex="0" GridPane.rowIndex="8" />
        <Label fx:id="lblTotal" style="-fx-font-size: 16px; -fx-font-weight: bold;"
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
    var clientes = db.getCollection("clientes");
    if (clientes.countDocuments() == 0) {
        clientes.insertMany(Arrays.asList(
                new Document("dui", "01234567-8").append("nombre", "Laura Mejía"),
                new Document("dui", "02345678-9").append("nombre", "Pedro Alas")));
    }

    var vehiculos = db.getCollection("vehiculos");
    if (vehiculos.countDocuments() == 0) {
        vehiculos.insertMany(Arrays.asList(
                new Document("placa", "P123-456").append("modelo", "Toyota Yaris")
                        .append("tarifaDiaria", 35.0).append("disponible", true),
                new Document("placa", "P234-567").append("modelo", "Kia Sportage")
                        .append("tarifaDiaria", 60.0).append("disponible", true),
                new Document("placa", "P345-678").append("modelo", "Honda Civic")
                        .append("tarifaDiaria", 45.0).append("disponible", false)));
    }
}
```

## Casos de prueba sugeridos

| # | Acción | Resultado esperado |
|---|---|---|
| 1 | Buscar cliente `99999999-9` | "El cliente no se encuentra"; el nombre queda vacío |
| 2 | Buscar cliente `01234567-8` | Se muestra "Laura Mejía" |
| 3 | Buscar vehículo `P345-678` | Error: el vehículo no está disponible; no queda seleccionado |
| 4 | Buscar vehículo `P123-456` | Se muestra "Toyota Yaris" y tarifa `35.0` |
| 5 | Días = `3` con Yaris | `lblTotal` = `105.00` |
| 6 | Días = `10` con Yaris | `lblTotal` = `315.00` (350 menos 10 %) |
| 7 | Días = `0` o `abc` | Mensaje de validación; no se guarda |
| 8 | Todo válido | Mensaje de éxito; en `alquileres` quedan `clienteId`, `vehiculoId`, `dias` y `total` |

## Pistas

- Hay dos botones con la misma etiqueta de búsqueda en el HBox pero distinta función: cada uno necesita su propio `onAction` (`#buscarCliente`, `#buscarVehiculo`).
- `Cliente.obtenerPorDui(String)` y `Vehiculo.obtenerPorPlaca(String)` devuelven `null` si no existe.
- Ponga el cálculo del total en el modelo (`Alquiler.calcularTotal(dias, tarifa)`) y use constantes para `7` y `0.10`.
- Si el vehículo no está disponible, deje la variable `vehiculoSeleccionado` en `null` y limpie los campos.
- Escuche `txtDias.textProperty()` para actualizar `lblTotal` sin botón de cálculo.
