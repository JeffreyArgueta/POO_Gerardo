# PRÁCTICA · Tipo P5 · Ejercicio de Implementación: Citas médicas

**Tipo de ejercicio:** `P5 – IMPLEMENTACIÓN (JavaFX + MongoDB)` · Formulario con `ComboBox` filtrado por un estado (`disponible`), con un `DatePicker` y validaciones antes de guardar (se parece a *POO_P5_..._E1_Implementacion_...*, por ejemplo Animal y Tarea).

## Indicaciones generales

- Desarrolle el ejercicio que se le presenta.
- Duración sugerida: 120 minutos (incluye el tiempo de comprimir y entregar).
- Utilice como base el proyecto `EJEMPLO_P5` / `PracticaEvaluada5` (JavaFX + MongoDB, paquete `poo.pe5`). Proyectos que no cuenten con la estructura del proyecto base, no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.
- Cree una base de datos en MongoDB que tenga como nombre su número de carnet. Cree las colecciones necesarias según el problema presentado.
- Las clases del modelo deben ser las responsables del acceso a los datos (el controlador no usa `MongoCollection` ni `Document`).

## Funcionalidad esperada

1. El formulario debe mostrar únicamente los médicos con estado disponible (`disponible == true`) en el control `cbMedico`. En el combo se debe ver el texto `nombre - especialidad`.
2. El nombre del paciente, el médico, la fecha y el motivo son obligatorios.
3. La fecha de la cita no puede ser anterior a la fecha actual. Si lo es, debe mostrar un mensaje de validación y no guardar.
4. Al guardar los datos de la cita también se debe guardar la referencia al médico seleccionado. La fecha se guarda como texto en formato `yyyy-MM-dd`. Si se guarda correctamente, debe mostrar un mensaje de éxito y limpiar el formulario. Si hay un error al guardar, debe mostrarse un mensaje de error con el texto de la excepción ocurrida.

## Clases del modelo base

```mermaid
classDiagram
    class Cita {
        -ObjectId id
        -String paciente
        -String motivo
        -String fecha
        -ObjectId medicoId
    }
    class Medico {
        -ObjectId id
        -String nombre
        -String especialidad
        -boolean disponible
    }
    Cita "0..*" --> Medico
```

## RegistrarCita.fxml

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.DatePicker?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextArea?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.ColumnConstraints?>
<?import javafx.scene.layout.GridPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>

<VBox prefHeight="540" prefWidth="560" spacing="16" style="-fx-background-color: white;"
      xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
    <padding>
        <Insets bottom="24" left="28" right="28" top="24" />
    </padding>

    <Label style="-fx-font-size: 22px; -fx-font-weight: bold;" text="Registrar cita" />

    <GridPane hgap="12" vgap="12">
        <columnConstraints>
            <ColumnConstraints minWidth="170" />
            <ColumnConstraints hgrow="ALWAYS" />
        </columnConstraints>

        <Label text="Paciente:" GridPane.columnIndex="0" GridPane.rowIndex="0" />
        <TextField fx:id="txtPaciente" promptText="Nombre del paciente"
                   GridPane.columnIndex="1" GridPane.rowIndex="0" />
        <Label text="Médico:" GridPane.columnIndex="0" GridPane.rowIndex="1" />
        <ComboBox fx:id="cbMedico" maxWidth="Infinity" promptText="Seleccione un médico"
                  GridPane.columnIndex="1" GridPane.rowIndex="1" />
        <Label text="Fecha de la cita:" GridPane.columnIndex="0" GridPane.rowIndex="2" />
        <DatePicker fx:id="dpFecha" maxWidth="Infinity" promptText="Seleccione la fecha"
                    GridPane.columnIndex="1" GridPane.rowIndex="2" />
        <Label text="Motivo:" GridPane.columnIndex="0" GridPane.rowIndex="3" />
        <TextArea fx:id="txtMotivo" prefRowCount="3" promptText="Motivo de la consulta" wrapText="true"
                  GridPane.columnIndex="1" GridPane.rowIndex="3" />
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
    var collection = db.getCollection("medicos");
    if (collection.countDocuments() == 0) {
        List<Document> medicos = Arrays.asList(
                new Document("nombre", "Dra. Elena Rivas")
                        .append("especialidad", "Pediatría")
                        .append("disponible", true),
                new Document("nombre", "Dr. Mario Guevara")
                        .append("especialidad", "Cardiología")
                        .append("disponible", true),
                new Document("nombre", "Dra. Sofía Campos")
                        .append("especialidad", "Dermatología")
                        .append("disponible", false));

        collection.insertMany(medicos);
    }
}
```

## Casos de prueba sugeridos

| # | Acción | Resultado esperado |
|---|---|---|
| 1 | Abrir el formulario | El combo muestra "Dra. Elena Rivas - Pediatría" y "Dr. Mario Guevara - Cardiología"; la doctora Campos no aparece |
| 2 | Elegir una fecha de ayer | Mensaje de validación; no se guarda |
| 3 | Dejar el motivo vacío | Mensaje de validación |
| 4 | Datos válidos con fecha de hoy o futura | Mensaje de éxito; en `citas` queda `fecha` como `yyyy-MM-dd` y `medicoId` |
| 5 | Detener MongoDB y guardar | Mensaje de error con el texto de la excepción |

## Pistas

- `DatePicker.getValue()` devuelve un `LocalDate` (o `null` si no eligió nada).
- Compare con `LocalDate.now()` usando `isBefore`.
- Guarde `fecha.toString()` para obtener `yyyy-MM-dd`.
- `Medico.toString()` devuelve `nombre + " - " + especialidad`.
- Filtre `disponible == true` en el modelo con `eq("disponible", true)`.
