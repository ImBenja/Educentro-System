package com.app.controller;

import java.net.URL;

import com.app.controller.dialogs.ConfirmDialogController;
import com.app.controller.dialogs.InfoDialogController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HomeController {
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

  @FXML
  private VBox contentArea;

  @FXML
  private Button btnInicio;

  @FXML
  private Button btnCalendario;

  @FXML
  private Button btnDashboard;

  @FXML
  private Button btnCursos;

  @FXML
  private Button btnEstudiante;

  @FXML
  private Button btnProfesor;

  @FXML
  private Label lblHora;

  @FXML
  private Label lblFecha;

  @FXML
  public void initialize() {
    // Configurar arrastrar ventana
    setupWindowDragging();

    // Configurar efectos hover para botones de título
    setupTitleBarEffects();

    // Cargar la vista por defecto (Dashboard)
    handleDashboardPerformed(null);

    // Iniciar el reloj
    RelojController.startClock(lblHora, lblFecha);
  }

  private void setupWindowDragging() {
    if (titleBar != null) {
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
  }

  private void setupTitleBarEffects() {
    if (btnMinimize != null) {
      btnMinimize.setOnMouseEntered(
          e -> btnMinimize.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: transparent;"));
      btnMinimize.setOnMouseExited(
          e -> btnMinimize.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;"));
    }

    if (btnMaximize != null) {
      btnMaximize.setOnMouseEntered(
          e -> btnMaximize.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: transparent;"));
      btnMaximize.setOnMouseExited(
          e -> btnMaximize.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;"));
    }

    if (btnClose != null) {
      btnClose.setOnMouseEntered(
          e -> btnClose.setStyle("-fx-background-color: rgba(255,0,0,0.8); -fx-border-color: transparent;"));
      btnClose.setOnMouseExited(
          e -> btnClose.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;"));
    }

  }

  @FXML
  private void handleInicioPerformed(ActionEvent event) {
    higlightButton(btnDashboard);
  }

  @FXML
  private void handleCalendarioPerformed(ActionEvent event) {
    System.out.println("Calendario - Funcionalidad en desarrollo");
  }

  @FXML
  private void handleMensajePerformed(ActionEvent event) {
    System.out.println("Mensajes - Funcionalidad en desarrollo");
  }

  @FXML
  private void handleNotificacionPerformed(ActionEvent event) {
    System.out.println("Notificaciones - Funcionalidad en desarrollo");
  }

  @FXML
  private void handleDashboardPerformed(ActionEvent event) {
    loadView("/com/app/dashboardReplic.fxml");
    higlightButton(btnDashboard);
  }

  @FXML
  private void handleCursosPerformed(ActionEvent event) {
    loadView("/com/app/dashboard.fxml");
    higlightButton(btnCursos);
  }

  @FXML
  private void handleEstudiantePerformed(ActionEvent event) {
    loadView("/com/app/estudiantes.fxml");
    higlightButton(btnEstudiante);
    titleLabel.setText("EduCentro ERP - Estudiantes");
  }

  @FXML
  private void handleProfesoresPerformed(ActionEvent event) {
    loadView("/com/app/profesor.fxml");
    higlightButton(btnProfesor);
  }

  @FXML
  private void handlePagosPerformed(ActionEvent event) {
    // Mostrar Pantalla de dialogo para registrar un nuevo pago
    InfoDialogController.showDialog("/com/app/dialogs/infodialog.fxml", "Registrar Pago",
        "Estas por registrar pagos", "Detalles del pago a registrar.");
  }

  @FXML
  private void handleCuotasPerformed(ActionEvent event) {
    System.out.println("Cuotas - Funcionalidad en desarrollo");
  }

  @FXML
  private void handleReportesPerformed(ActionEvent event) {
    System.out.println("Reportes - Funcionalidad en desarrollo");
  }

  @FXML
  private void handleUsuariosPerformed(ActionEvent event) {
    System.out.println("Usuarios - Funcionalidad en desarrollo");
  }

  @FXML
  private void handleAjustesPerformed() {
    System.out.println("Ajustes - Funcionalidad en desarrollo");
  }

  @FXML
  private void handleSalirPerformed() {
    System.exit(0);
  }

  /**
   * Loads an FXML view from the classpath and places it in the content area.
   *
   * @param resourcePath the classpath resource (e.g. "/com/app/dashboard.fxml")
   */
  private void loadView(String resourcePath) {
    try {
      if (contentArea == null) {
        System.err.println("ERROR: contentArea es null. No se puede cargar la vista.");
        return;
      }

      URL fxmlUrl = getClass().getResource(resourcePath);
      if (fxmlUrl == null) {
        System.err.println("ERROR: No se encuentra el archivo: " + resourcePath);
        return;
      }

      FXMLLoader loader = new FXMLLoader(fxmlUrl);
      Node view = loader.load();
      contentArea.getChildren().setAll(view);

      // FORZAR LA ACTUALIZACIÓN DEL RENDERIZADO
      contentArea.requestLayout();
      contentArea.applyCss();

    } catch (Exception e) {
      System.err.println("ERROR: No se puede cargar la vista: " + resourcePath);
      e.printStackTrace();
    }
  }

  private void higlightButton(Button activeButton) {
    Button[] butttons = { btnDashboard, btnCursos, btnEstudiante, btnProfesor };

    for (Button btn : butttons) {
      if (btn != null) {
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-weight: bold");
      }
    }

    if (activeButton != null) {
      activeButton.setStyle(
          "-fx-background-color: #16213e; -fx-text-fill: white; -fx-border-width:  0 0 0 3px; -fx-border-color: #fca311; -fx-font-weight: bold; -fx-border-radius: 0");
    }
  }

  // Métodos de la barra de título
  @FXML
  private void handleMinimize() {
    Stage stage = (Stage) titleBar.getScene().getWindow();
    stage.setIconified(true);
  }

  @FXML
  private void handleMaximize() {
    Stage stage = (Stage) titleBar.getScene().getWindow();
    if (stage.isMaximized()) {
      stage.setMaximized(false);
    } else {
      stage.setMaximized(true);
    }
  }

  @FXML
  private void handleClose() {
    Stage stage = (Stage) titleBar.getScene().getWindow();
    stage.close();
  }
}