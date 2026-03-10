package com.app.controller;

import java.io.IOException;
import java.net.URL;
import java.awt.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class LoginController {

  // Variables para arrastrar la ventana
  private double xOffset = 0;
  private double yOffset = 0;

  // Barra de título
  @FXML
  private HBox titleBar;
  @FXML
  private Label titleLabel;
  @FXML
  private Button btnMinimize;
  @FXML
  private Button btnMaximize;
  @FXML
  private Button btnClose;

  // Links

  @FXML
  private Hyperlink linkOlvidasteContra;

  // Campos de login
  @FXML
  private TextField txtUsuario;
  @FXML
  private PasswordField txtPassword;

  // Botones
  @FXML
  private Button btnIngresar;
  @FXML
  private Button btnSalir;

  @FXML
  public void initialize() {
    // Configurar arrastrar ventana
    setupWindowDragging();

    // Configurar efectos hover para botones de título
    setupTitleBarEffects();
  }

  private void setupWindowDragging() {
    titleBar.setOnMousePressed((MouseEvent event) -> {
      xOffset = event.getSceneX();
      yOffset = event.getSceneY();
    });

    titleBar.setOnMouseDragged((MouseEvent event) -> {
      Stage stage = (Stage) titleBar.getScene().getWindow();
      stage.setX(event.getScreenX() - xOffset);
      stage.setY(event.getScreenY() - yOffset);
    });
  }

  private void setupTitleBarEffects() {
    // Efectos hover para botones
    btnMinimize.setOnMouseEntered(
        e -> btnMinimize.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: transparent;"));
    btnMinimize.setOnMouseExited(
        e -> btnMinimize.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;"));

    btnMaximize.setOnMouseEntered(
        e -> btnMaximize.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: transparent;"));
    btnMaximize.setOnMouseExited(
        e -> btnMaximize.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;"));

    btnClose.setOnMouseEntered(
        e -> btnClose.setStyle("-fx-background-color: rgba(255,0,0,0.8); -fx-border-color: transparent;"));
    btnClose
        .setOnMouseExited(e -> btnClose.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;"));
  }

  // Redireccionar a una pagina web

  @FXML
  private void handleOlvidasteContra() {
    System.out.println("Redireccionar a la página de recuperación de contraseña");
    try {
      // Abrir un navegador externo hacia Google (o cualquier otra URL fija/dinámica)
      Desktop.getDesktop().browse(new java.net.URI("https://www.google.com"));
    } catch (Exception e) {
      // En caso de error, se registra la excepción
      e.printStackTrace();
    }
  }

  @FXML
  private void handleActionPerformed() throws IOException {
    String username = txtUsuario != null ? txtUsuario.getText() : "";
    String password = txtPassword != null ? txtPassword.getText() : "";

    if (username.equals("admin") && password.equals("admin")) {
      // Cargar la pantalla principal (home)
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/app/home.fxml"));
      Parent homeRoot = loader.load();

      // Obtener el Stage actual desde el botón
      Stage stage = (Stage) btnIngresar.getScene().getWindow();

      // Crear nueva escena con el contenido del home
      Scene homeScene = new Scene(homeRoot);

      // Establecer la nueva escena en el Stage
      stage.setScene(homeScene);

      // Ajustar el tamaño si es necesario
      stage.setMinWidth(1366); // Según el prefWidth del home.fxml
      stage.setMinHeight(768); // Según el prefHeight del home.fxml
    } else {
      System.out.println("Credenciales incorrectas");
    }
  }

  @FXML
  private void handleExit() {
    Stage stage = (Stage) btnSalir.getScene().getWindow();
    stage.close();
  }

  @FXML
  private void handleMinimize() {
    Stage stage = (Stage) btnMinimize.getScene().getWindow();
    stage.setIconified(true);
  }

  @FXML
  private void handleMaximize() {
    Stage stage = (Stage) btnMaximize.getScene().getWindow();
    if (stage.isMaximized()) {
      stage.setMaximized(false);
    } else {
      stage.setMaximized(true);
    }
  }

  @FXML
  private void handleClose() {
    Stage stage = (Stage) btnClose.getScene().getWindow();
    stage.close();
  }
}
