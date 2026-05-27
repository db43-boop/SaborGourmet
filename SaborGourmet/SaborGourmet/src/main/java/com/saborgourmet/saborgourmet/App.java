package com.saborgourmet.saborgourmet;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Carga el archivo FXML desde la carpeta resources
        // Asegúrate de que "primary" coincida exactamente con el nombre de tu archivo primary.fxml
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/saborgourmet/saborgourmet/primary.fxml"));
        Parent root = fxmlLoader.load();
        
        Scene scene = new Scene(root, 600, 400);
        
        stage.setTitle("Sabor Gourmet - Gestión de Inventario");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}