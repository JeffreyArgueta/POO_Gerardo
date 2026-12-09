package poo.pe5.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import poo.pe5.model.Bodega;
import poo.pe5.model.Traslado;

public class RegistrarTrasladoController implements Initializable {

    @FXML
    private TextField txtCodigoOrigen;

    @FXML
    private Label lblResultadoOrigen;

    @FXML
    private TextField txtNombreOrigen;

    @FXML
    private TextField txtExistenciasOrigen;

    @FXML
    private TextField txtCodigoDestino;

    @FXML
    private Label lblResultadoDestino;

    @FXML
    private TextField txtNombreDestino;

    @FXML
    private TextField txtCantidad;

    @FXML
    private Label lblCostoFlete;

    private Bodega bodegaOrigen = null;
    private Bodega bodegaDestino = null;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        txtCantidad.textProperty().addListener((obs, anterior, nuevo) -> calcularCostoFlete());
    }

    @FXML
    void buscarBodegaOrigen() {
        bodegaOrigen = buscar(txtCodigoOrigen, txtNombreOrigen, lblResultadoOrigen, bodegaDestino);
        txtExistenciasOrigen.setText(bodegaOrigen == null ? "" : String.valueOf(bodegaOrigen.getExistencias()));
    }

    @FXML
    void buscarBodegaDestino() {
        bodegaDestino = buscar(txtCodigoDestino, txtNombreDestino, lblResultadoDestino, bodegaOrigen);
    }

    /** Busca la bodega por código; devuelve null (y limpia el nombre) si no existe o es la misma que la otra. */
    private Bodega buscar(TextField txtCodigo, TextField txtNombre, Label lblResultado, Bodega otra) {
        String codigo = txtCodigo.getText().trim();
        txtNombre.clear();
        lblResultado.setText("");

        if (codigo.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Ingrese el código de la bodega.");
            return null;
        }
        Bodega b = Bodega.obtenerPorCodigo(codigo);
        if (b == null) {
            lblResultado.setText("La bodega no se encuentra.");
            return null;
        }
        if (otra != null && otra.getId().equals(b.getId())) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se puede seleccionar la misma bodega.");
            return null;
        }
        txtNombre.setText(b.getNombre());
        return b;
    }

    private void calcularCostoFlete() {
        try {
            lblCostoFlete.setText(String.format("%.2f", Traslado.calcularCostoFlete(Integer.parseInt(txtCantidad.getText().trim()))));
        } catch (NumberFormatException e) {
            lblCostoFlete.setText("");
        }
    }

    @FXML
    void guardar() {
        int cantidad;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "La cantidad debe ser un número entero.");
            return;
        }
        if (bodegaOrigen == null || bodegaDestino == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Debe buscar la bodega origen y la bodega destino.");
            return;
        }

        try {
            Traslado traslado = new Traslado();
            traslado.setBodegaDestinoId(bodegaDestino.getId());
            traslado.setCantidad(cantidad);
            traslado.guardar(bodegaOrigen);

            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "El traslado se guardó correctamente.");
            limpiar();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al guardar", "Ocurrió un error: " + e.getMessage());
        }
    }

    @FXML
    void cancelar() {
        ((Stage) txtCantidad.getScene().getWindow()).close();
    }

    private void limpiar() {
        txtCodigoOrigen.clear();
        txtNombreOrigen.clear();
        txtExistenciasOrigen.clear();
        lblResultadoOrigen.setText("");
        txtCodigoDestino.clear();
        txtNombreDestino.clear();
        lblResultadoDestino.setText("");
        txtCantidad.clear();
        lblCostoFlete.setText("");
        bodegaOrigen = null;
        bodegaDestino = null;
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert a = new Alert(tipo);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(mensaje);
        a.showAndWait();
    }
}
