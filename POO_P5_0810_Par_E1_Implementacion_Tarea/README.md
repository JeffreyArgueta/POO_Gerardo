UNIVERSIDAD DE EL SALVADOR
FACULTAD DE INGENIERÍA Y ARQUITECTURA
ESCUELA DE INGENIERIA DE SISTEMAS INFORMATICOS
**PROGRAMACION ORIENTADA A OBJETOS**

# 5ª Práctica Evaluada

**Jueves, 3 de diciembre de 2026, 8:10 a.m.**

**Clave Par**

## Indicaciones

- Desarrolle los ejercicios que se le presentan.
- Duración de la práctica: **120 minutos** que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual. Debe entregar un solo archivo comprimido que debe tener como nombre su número de carnet.
- Utilice el proyecto base que se encuentra en el aula virtual (PracticaEvaluada5), para implementar la solución que se le pide. **Proyectos que no cuenten con la estructura del proyecto base, no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.**
- Cree una base de datos en MongoDB que tenga como nombre su número de carnet. Cree las colecciones necesarias según el problema presentado.
- Las clases del modelo deben ser las responsables del acceso a los datos.

## Funcionalidad esperada

3. El formulario debe mostrar únicamente los técnicos con estado activo (activo == true).
4. Al guardar los datos de la tarea también se debe guardar la referencia al técnico seleccionado. Si se guarda correctamente, debe mostrar un mensaje de éxito. Si hay un error al guardar, debe mostrarse un mensaje de error con el texto de la excepción ocurrida.

## Clases del modelo base

```mermaid
classDiagram
    class Tarea {
        -ObjectId id
        -String nombre
        -String descripcion
        -ObjectId tecnicoId
    }
    class Tecnico {
        -ObjectId id
        -String dui
        -String nombre
        -boolean activo
    }
    Tarea "0..*" --> Tecnico
```

## RegistrarTarea.fxml

```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TextArea?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>

<VBox prefHeight="500" prefWidth="520" spacing="12" style="-fx-background-color: white;"
      xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
    <padding><Insets bottom="22" left="26" right="26" top="22" /></padding>
    <Label fx:id="lblTitulo" style="-fx-font-size: 21px; -fx-font-weight: bold;" text="Registrar tarea" />
    <Label text="Nombre" />
    <TextField fx:id="txtNombre" promptText="Nombre de la tarea" />
    <Label text="Descripción" />
    <TextArea fx:id="txtDescripcion" prefRowCount="5" promptText="Descripción de la tarea" wrapText="true" />
    <Label text="Técnico asignado" />
    <ComboBox fx:id="cbTecnico" maxWidth="Infinity" promptText="Seleccione un técnico" />
    <HBox alignment="CENTER_RIGHT" spacing="10">
        <Button cancelButton="true" text="Cancelar" />
        <Button defaultButton="true" text="Guardar" />
    </HBox>
</VBox>
```

## Método a modificar en MongoDBConnection

```java
private static void initializeCollections(MongoDatabase db) {
    // Inserta documentos en la colección tecnicos

    var collection = db.getCollection("tecnicos");
    if (collection.countDocuments() == 0) {
        List<Document> tecnicos = Arrays.asList(
                new Document("dui", "01234567-8")
                        .append("nombre", "Carlos Martínez")
                        .append("activo", true),

                new Document("dui", "02345678-9")
                        .append("nombre", "Ana López")
                        .append("activo", true),

                new Document("dui", "03456789-0")
                        .append("nombre", "Luis Ramírez")
                        .append("activo", false));

        collection.insertMany(tecnicos);
    }
}
```

