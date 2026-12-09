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
import poo.pe5.model.Animal;
import poo.pe5.model.Especie;

public class RegistrarAnimalController implements Initializable {

    @FXML
    private TextField txtNombre;

    @FXML
    private ComboBox<Especie> cbEspecie;

    @FXML
    private TextField txtRaza;

    @FXML
    private TextArea txtCaracteristicas;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cbEspecie.getItems().setAll(Especie.obtenerActivas());
    }

    @FXML
    void guardar() {
        String nombre = txtNombre.getText().trim();
        String raza = txtRaza.getText().trim();
        Especie especie = cbEspecie.getValue();

        if (nombre.isEmpty() || raza.isEmpty() || especie == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Nombre, raza y especie son obligatorios.");
            return;
        }

        try {
            Animal animal = new Animal();
            animal.setNombre(nombre);
            animal.setRaza(raza);
            animal.setCaracteristicas(txtCaracteristicas.getText().trim());
            animal.setEspecieId(especie.getId());
            animal.guardar();

            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "El animal se guardó correctamente.");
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
        txtRaza.clear();
        txtCaracteristicas.clear();
        cbEspecie.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert a = new Alert(tipo);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(mensaje);
        a.showAndWait();
    }
}
