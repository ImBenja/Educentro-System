package com.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/app/login.fxml"));
        Parent root = loader.load();

        // Configuración importante para evitar problemas de renderizado
        Scene scene = new Scene(root);

        // Deshabilitar el cache de CSS (ayuda con problemas de refresco)
        scene.getStylesheets().clear();

        // Configurar la ventana SIN decoraciones de Windows
        stage.initStyle(StageStyle.UNDECORATED);
        stage.setScene(scene);
        stage.setTitle("EduCentro ERP");

        // TAMAÑO MÍNIMO para evitar que se deforme
        stage.setMinWidth(655);
        stage.setMinHeight(400);

        // Mostrar la ventana
        stage.show();

        // Forzar un layout completo después de mostrar
        stage.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }

}