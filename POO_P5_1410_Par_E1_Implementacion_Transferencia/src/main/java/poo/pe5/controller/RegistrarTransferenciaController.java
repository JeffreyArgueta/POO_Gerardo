package poo.pe5.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import poo.pe5.model.Cuenta;
import poo.pe5.model.Transferencia;

public class RegistrarTransferenciaController implements Initializable {

    @FXML
    private TextField txtCodigoOrigen;

    @FXML
    private TextField txtNombreOrigen;

    @FXML
    private Label lblResultadoOrigen;

    @FXML
    private TextField txtCodigoDestino;

    @FXML
    private TextField txtNombreDestino;

    @FXML
    private Label lblResultadoDestino;

    @FXML
    private TextField txtMonto;

    @FXML
    private Label lblComision;

    private Cuenta cuentaOrigen = null;
    private Cuenta cuentaDestino = null;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        txtMonto.textProperty().addListener((obs, anterior, nuevo) -> calcularComision());
    }

    @FXML
    void buscarCuentaOrigen() {
        cuentaOrigen = buscar(txtCodigoOrigen, txtNombreOrigen, lblResultadoOrigen, cuentaDestino);
    }

    @FXML
    void buscarCuentaDestino() {
        cuentaDestino = buscar(txtCodigoDestino, txtNombreDestino, lblResultadoDestino, cuentaOrigen);
    }

    /** Busca la cuenta por código; devuelve null (y limpia el titular) si no existe o es la misma que la otra. */
    private Cuenta buscar(TextField txtCodigo, TextField txtNombre, Label lblResultado, Cuenta otra) {
        String codigo = txtCodigo.getText().trim();
        txtNombre.clear();
        lblResultado.setText("");

        if (codigo.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Ingrese el código de la cuenta.");
            return null;
        }

        Cuenta c = Cuenta.obtenerPorCodigo(codigo);
        if (c == null) {
            lblResultado.setText("La cuenta no se encuentra.");
            return null;
        }
        if (otra != null && otra.getId().equals(c.getId())) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se puede seleccionar la misma cuenta.");
            return null;
        }
        txtNombre.setText(c.getNombre());
        return c;
    }

    private void calcularComision() {
        try {
            lblComision.setText(String.format("$%.2f", Transferencia.calcularComision(Double.parseDouble(txtMonto.getText().trim()))));
        } catch (NumberFormatException e) {
            lblComision.setText("");
        }
    }

    @FXML
    void guardar() {
        double monto;
        try {
            monto = Double.parseDouble(txtMonto.getText().trim());
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "El monto debe ser un valor numérico.");
            return;
        }
        if (cuentaOrigen == null || cuentaDestino == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Debe buscar la cuenta origen y la cuenta destino.");
            return;
        }

        try {
            Transferencia transferencia = new Transferencia();
            transferencia.setMonto(monto);
            transferencia.setCuentaOrigenId(cuentaOrigen.getId());
            transferencia.setCuentaDestinoId(cuentaDestino.getId());
            transferencia.guardar();

            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "La transferencia se guardó correctamente.");
            limpiar();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al guardar", "Ocurrió un error: " + e.getMessage());
        }
    }

    @FXML
    void cancelar() {
        ((Stage) txtMonto.getScene().getWindow()).close();
    }

    private void limpiar() {
        txtCodigoOrigen.clear();
        txtNombreOrigen.clear();
        lblResultadoOrigen.setText("");
        txtCodigoDestino.clear();
        txtNombreDestino.clear();
        lblResultadoDestino.setText("");
        txtMonto.clear();
        lblComision.setText("");
        cuentaOrigen = null;
        cuentaDestino = null;
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert a = new Alert(tipo);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(mensaje);
        a.showAndWait();
    }
}
