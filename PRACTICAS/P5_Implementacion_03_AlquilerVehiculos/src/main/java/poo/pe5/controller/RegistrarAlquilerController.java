package poo.pe5.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import poo.pe5.model.Alquiler;
import poo.pe5.model.Cliente;
import poo.pe5.model.Vehiculo;

public class RegistrarAlquilerController implements Initializable {

    @FXML
    private TextField txtDuiCliente;

    @FXML
    private Label lblResultadoCliente;

    @FXML
    private TextField txtNombreCliente;

    @FXML
    private TextField txtPlaca;

    @FXML
    private Label lblResultadoVehiculo;

    @FXML
    private TextField txtModelo;

    @FXML
    private TextField txtTarifa;

    @FXML
    private TextField txtDias;

    @FXML
    private Label lblTotal;

    private Cliente clienteSeleccionado = null;
    private Vehiculo vehiculoSeleccionado = null;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        txtDias.textProperty().addListener((obs, anterior, nuevo) -> calcularTotal());
    }

    @FXML
    void buscarCliente() {
        clienteSeleccionado = null;
        txtNombreCliente.clear();
        lblResultadoCliente.setText("");

        String dui = txtDuiCliente.getText().trim();
        if (dui.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Ingrese el DUI del cliente.");
            return;
        }
        Cliente c = Cliente.obtenerPorDui(dui);
        if (c == null) {
            lblResultadoCliente.setText("El cliente no se encuentra.");
            return;
        }
        clienteSeleccionado = c;
        txtNombreCliente.setText(c.getNombre());
    }

    @FXML
    void buscarVehiculo() {
        vehiculoSeleccionado = null;
        txtModelo.clear();
        txtTarifa.clear();
        lblResultadoVehiculo.setText("");
        calcularTotal();

        String placa = txtPlaca.getText().trim();
        if (placa.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Ingrese la placa del vehículo.");
            return;
        }
        Vehiculo v = Vehiculo.obtenerPorPlaca(placa);
        if (v == null) {
            lblResultadoVehiculo.setText("El vehículo no se encuentra.");
            return;
        }
        if (!v.isDisponible()) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "El vehículo no está disponible.");
            return;
        }
        vehiculoSeleccionado = v;
        txtModelo.setText(v.getModelo());
        txtTarifa.setText(String.valueOf(v.getTarifaDiaria()));
        calcularTotal();
    }

    private void calcularTotal() {
        lblTotal.setText("");
        if (vehiculoSeleccionado == null) {
            return;
        }
        try {
            int dias = Integer.parseInt(txtDias.getText().trim());
            lblTotal.setText(String.format("%.2f", Alquiler.calcularTotal(dias, vehiculoSeleccionado.getTarifaDiaria())));
        } catch (NumberFormatException e) {
            lblTotal.setText("");
        }
    }

    @FXML
    void guardar() {
        int dias;
        try {
            dias = Integer.parseInt(txtDias.getText().trim());
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Los días deben ser un número entero.");
            return;
        }
        if (clienteSeleccionado == null || vehiculoSeleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Debe buscar un cliente y un vehículo disponible.");
            return;
        }
        if (dias <= 0) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Los días deben ser mayores que 0.");
            return;
        }

        try {
            Alquiler alquiler = new Alquiler();
            alquiler.setClienteId(clienteSeleccionado.getId());
            alquiler.setVehiculoId(vehiculoSeleccionado.getId());
            alquiler.setDias(dias);
            alquiler.setTotal(Alquiler.calcularTotal(dias, vehiculoSeleccionado.getTarifaDiaria()));
            alquiler.guardar();

            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "El alquiler se guardó correctamente.");
            limpiar();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al guardar", "Ocurrió un error: " + e.getMessage());
        }
    }

    @FXML
    void cancelar() {
        ((Stage) txtDias.getScene().getWindow()).close();
    }

    private void limpiar() {
        txtDuiCliente.clear();
        txtNombreCliente.clear();
        lblResultadoCliente.setText("");
        txtPlaca.clear();
        txtModelo.clear();
        txtTarifa.clear();
        lblResultadoVehiculo.setText("");
        txtDias.clear();
        lblTotal.setText("");
        clienteSeleccionado = null;
        vehiculoSeleccionado = null;
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert a = new Alert(tipo);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(mensaje);
        a.showAndWait();
    }
}
