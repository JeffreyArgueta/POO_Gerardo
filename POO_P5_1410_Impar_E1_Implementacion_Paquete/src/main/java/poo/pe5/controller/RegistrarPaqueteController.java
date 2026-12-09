package poo.pe5.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import poo.pe5.model.Cliente;
import poo.pe5.model.Paquete;

public class RegistrarPaqueteController implements Initializable {

    @FXML
    private TextField txtCodigoEnvia;

    @FXML
    private TextField txtNombreEnvia;

    @FXML
    private Label lblResultadoEnvia;

    @FXML
    private TextField txtCodigoRecibe;

    @FXML
    private TextField txtNombreRecibe;

    @FXML
    private Label lblResultadoRecibe;

    @FXML
    private TextField txtPeso;

    @FXML
    private Label lblCosto;

    private Cliente clienteEnvia = null;
    private Cliente clienteRecibe = null;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        txtPeso.textProperty().addListener((obs, anterior, nuevo) -> calcularCosto());
    }

    @FXML
    void buscarClienteEnvia() {
        clienteEnvia = buscar(txtCodigoEnvia, txtNombreEnvia, lblResultadoEnvia, clienteRecibe);
    }

    @FXML
    void buscarClienteRecibe() {
        clienteRecibe = buscar(txtCodigoRecibe, txtNombreRecibe, lblResultadoRecibe, clienteEnvia);
    }

    /** Busca el cliente por código; devuelve null (y limpia el nombre) si no existe o es el mismo que el otro. */
    private Cliente buscar(TextField txtCodigo, TextField txtNombre, Label lblResultado, Cliente otro) {
        String codigo = txtCodigo.getText().trim();
        txtNombre.clear();
        lblResultado.setText("");

        if (codigo.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Ingrese el código del cliente.");
            return null;
        }

        Cliente c = Cliente.obtenerPorCodigo(codigo);
        if (c == null) {
            lblResultado.setText("El cliente no se encuentra.");
            return null;
        }
        if (otro != null && otro.getId().equals(c.getId())) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se puede seleccionar el mismo cliente.");
            return null;
        }
        txtNombre.setText(c.getNombre());
        return c;
    }

    private void calcularCosto() {
        try {
            lblCosto.setText(String.format("$%.2f", Paquete.calcularCosto(Double.parseDouble(txtPeso.getText().trim()))));
        } catch (NumberFormatException e) {
            lblCosto.setText("");
        }
    }

    @FXML
    void guardar() {
        double peso;
        try {
            peso = Double.parseDouble(txtPeso.getText().trim());
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "El peso debe ser un valor numérico.");
            return;
        }
        if (clienteEnvia == null || clienteRecibe == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Debe buscar el cliente que envía y el que recibe.");
            return;
        }

        try {
            Paquete paquete = new Paquete();
            paquete.setPesoLibras(peso);
            paquete.setClienteEnviaId(clienteEnvia.getId());
            paquete.setClienteRecibeId(clienteRecibe.getId());
            paquete.guardar();

            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "El paquete se guardó correctamente.");
            limpiar();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al guardar", "Ocurrió un error: " + e.getMessage());
        }
    }

    @FXML
    void cancelar() {
        ((Stage) txtPeso.getScene().getWindow()).close();
    }

    private void limpiar() {
        txtCodigoEnvia.clear();
        txtNombreEnvia.clear();
        lblResultadoEnvia.setText("");
        txtCodigoRecibe.clear();
        txtNombreRecibe.clear();
        lblResultadoRecibe.setText("");
        txtPeso.clear();
        lblCosto.setText("");
        clienteEnvia = null;
        clienteRecibe = null;
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert a = new Alert(tipo);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(mensaje);
        a.showAndWait();
    }
}
