package poo.pe5.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import poo.pe5.model.Categoria;
import poo.pe5.model.Producto;

public class RegistrarProductoController implements Initializable {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtPrecio;

    @FXML
    private Label lblPrecioIva;

    @FXML
    private ComboBox<Categoria> cbCategoria;

    @FXML
    private TextArea txtDescripcion;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cbCategoria.getItems().setAll(Categoria.obtenerActivas());
        txtPrecio.textProperty().addListener((obs, anterior, nuevo) -> calcularPrecioIva());
    }

    private void calcularPrecioIva() {
        try {
            lblPrecioIva.setText(String.format("%.2f", Producto.calcularPrecioIva(Double.parseDouble(txtPrecio.getText().trim()))));
        } catch (NumberFormatException e) {
            lblPrecioIva.setText("");
        }
    }

    @FXML
    void guardar() {
        String nombre = txtNombre.getText().trim();
        Categoria categoria = cbCategoria.getValue();
        double precio;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "El precio debe ser un valor numérico.");
            return;
        }
        if (nombre.isEmpty() || categoria == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "El nombre y la categoría son obligatorios.");
            return;
        }
        if (precio <= 0) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "El precio debe ser mayor que 0.");
            return;
        }

        try {
            Producto producto = new Producto();
            producto.setNombre(nombre);
            producto.setPrecio(precio);
            producto.setDescripcion(txtDescripcion.getText().trim());
            producto.setCategoriaId(categoria.getId());
            producto.guardar();

            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "El producto se guardó correctamente.");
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
        txtPrecio.clear();
        txtDescripcion.clear();
        lblPrecioIva.setText("");
        cbCategoria.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert a = new Alert(tipo);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(mensaje);
        a.showAndWait();
    }
}
