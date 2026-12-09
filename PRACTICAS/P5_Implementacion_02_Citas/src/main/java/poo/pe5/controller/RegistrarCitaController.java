package poo.pe5.controller;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import poo.pe5.model.Cita;
import poo.pe5.model.Medico;

public class RegistrarCitaController implements Initializable {

    @FXML
    private TextField txtPaciente;

    @FXML
    private ComboBox<Medico> cbMedico;

    @FXML
    private DatePicker dpFecha;

    @FXML
    private TextArea txtMotivo;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cbMedico.getItems().setAll(Medico.obtenerDisponibles());
    }

    @FXML
    void guardar() {
        String paciente = txtPaciente.getText().trim();
        String motivo = txtMotivo.getText().trim();
        Medico medico = cbMedico.getValue();
        LocalDate fecha = dpFecha.getValue();

        if (paciente.isEmpty() || motivo.isEmpty() || medico == null || fecha == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Paciente, médico, fecha y motivo son obligatorios.");
            return;
        }
        if (fecha.isBefore(LocalDate.now())) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "La fecha de la cita no puede ser anterior a hoy.");
            return;
        }

        try {
            Cita cita = new Cita();
            cita.setPaciente(paciente);
            cita.setMotivo(motivo);
            cita.setFecha(fecha.toString());
            cita.setMedicoId(medico.getId());
            cita.guardar();

            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "La cita se guardó correctamente.");
            limpiar();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al guardar", "Ocurrió un error: " + e.getMessage());
        }
    }

    @FXML
    void cancelar() {
        ((Stage) txtPaciente.getScene().getWindow()).close();
    }

    private void limpiar() {
        txtPaciente.clear();
        txtMotivo.clear();
        dpFecha.setValue(null);
        cbMedico.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert a = new Alert(tipo);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(mensaje);
        a.showAndWait();
    }
}
