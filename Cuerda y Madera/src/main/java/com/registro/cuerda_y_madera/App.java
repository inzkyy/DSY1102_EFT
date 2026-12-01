package com.registro.cuerda_y_madera;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("vista.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Cuerda & Madera — Registro de instrumentos");
        stage.setScene(scene);
        stage.show();
    }

}