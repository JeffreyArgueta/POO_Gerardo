package poo.pe5.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import poo.pe5.model.Tarea;
import poo.pe5.model.Tecnico;

public class RegistrarTareaController implements Initializable {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextArea txtDescripcion;

    @FXML
    private ComboBox<Tecnico> cbTecnico;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cbTecnico.getItems().setAll(Tecnico.obtenerActivos());
    }

    @FXML
    void guardar() {
        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        Tecnico tecnico = cbTecnico.getValue();

        if (nombre.isEmpty() || descripcion.isEmpty() || tecnico == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Nombre, descripción y técnico son obligatorios.");
            return;
        }

        try {
            Tarea tarea = new Tarea();
            tarea.setNombre(nombre);
            tarea.setDescripcion(descripcion);
            tarea.setTecnicoId(tecnico.getId());
            tarea.guardar();

            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "La tarea se guardó correctamente.");
            limpiar();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al guardar", "Ocurrió un error: " + e.getMessage());
        }
    }

    @FXML
    void cancelar() {
        ((Stage) txtNombre.getScene().getWindow()).close();
    }

    private void limpiar() {
        txtNombre.clear();
        txtDescripcion.clear();
        cbTecnico.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert a = new Alert(tipo);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(mensaje);
        a.showAndWait();
    }
}
