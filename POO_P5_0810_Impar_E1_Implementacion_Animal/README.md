UNIVERSIDAD DE EL SALVADOR
FACULTAD DE INGENIERÍA Y ARQUITECTURA
ESCUELA DE INGENIERIA DE SISTEMAS INFORMATICOS
**PROGRAMACION ORIENTADA A OBJETOS**

# 5ª Práctica Evaluada

**Jueves, 3 de diciembre de 2026, 8:10 a.m.**

**Clave Impar**

## Indicaciones

- Desarrolle los ejercicios que se le presentan.
- Duración de la práctica: **120 minutos** que incluye el tiempo que le tomará subir su carpeta comprimida al aula virtual. Debe entregar un solo archivo comprimido que debe tener como nombre su número de carnet.
- Utilice el proyecto base que se encuentra en el aula virtual (PracticaEvaluada5), para implementar la solución que se le pide. **Proyectos que no cuenten con la estructura del proyecto base, no puedan ser abiertos o compilados no serán calificados y tendrán una nota de 0.**
- Cree una base de datos en MongoDB que tenga como nombre su número de carnet. Cree las colecciones necesarias según el problema presentado.
- Las clases del modelo deben ser las responsables del acceso a los datos.

## Funcionalidad esperada

1. El formulario debe mostrar únicamente las especies que tenga estado activo (activo == true).
2. Al guardar los datos del animal también se debe guardar la referencia a la especie seleccionada. Si se guarda correctamente, debe mostrar un mensaje de éxito. Si hay un error al guardar, debe mostrarse un mensaje de error con el texto de la excepción ocurrida.

## Clases del modelo base

```mermaid
classDiagram
    class Animal {
        -ObjectId id
        -String nombre
        -String raza
        -ObjectId especieId
    }
    class Especie {
        -ObjectId id
        -String nombre
        -boolean activo
    }
    Animal "0..*" --> Especie
```

> **Anotaciones a mano en la hoja (no son parte del enunciado impreso):** "Hijo" sobre `Animal`, "Padre" sobre `Especie`, "Especie = Facultad" y "Animal = Carreras".

## RegistrarAnimal.fxml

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

<VBox prefHeight="570" prefWidth="520" spacing="12" style="-fx-background-color: white;"
      xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1">
    <padding><Insets bottom="22" left="26" right="26" top="22" /></padding>
    <Label fx:id="lblTitulo" style="-fx-font-size: 21px; -fx-font-weight: bold;" text="Registrar animal" />
    <Label text="Nombre" />
    <TextField fx:id="txtNombre" promptText="Nombre del animal" />
    <Label text="Especie" />
    <ComboBox fx:id="cbEspecie" maxWidth="Infinity" promptText="Seleccione una especie" />
    <Label text="Raza" />
    <TextField fx:id="txtRaza" promptText="Raza" />
    <Label text="Características particulares" />
    <TextArea fx:id="txtCaracteristicas" prefRowCount="4" promptText="Describa características particulares"
              wrapText="true" />
    <HBox alignment="CENTER_RIGHT" spacing="10">
        <Button cancelButton="true" text="Cancelar" />
        <Button defaultButton="true" text="Guardar" />
    </HBox>
</VBox>
```

## Método a modificar en MongoDBConnection

```java
private static void initializeCollections(MongoDatabase db) {
    // Inserta documentos en la colección especies

    var collection = db.getCollection("especies");
    if (collection.countDocuments() == 0) {
        List<Document> especies = Arrays.asList(
                new Document("nombre", "Canino")
                        .append("activo", true),

                new Document("nombre", "Felino")
                        .append("activo", true),

                new Document("nombre", "Ave")
                        .append("activo", false));

        collection.insertMany(especies);
    }
}
```

