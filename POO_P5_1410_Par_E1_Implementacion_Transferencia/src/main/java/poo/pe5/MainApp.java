package poo.pe5;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import poo.pe5.bd.MongoDBConnection;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/poo/pe5/view/RegistrarTransferencia.fxml"));
        stage.setTitle("Registro de Transferencias");
        stage.setScene(new Scene(root));
        stage.show();
    }

    @Override
    public void stop() {
        MongoDBConnection.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
