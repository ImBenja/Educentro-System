package com.app.controller.dialogs;

import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;

public class ConfirmDialogController {

  public static void showDialog(String fxmlPath, String title) {
    try {
      // Cargar el FXML del diálogo
      URL fxmlUrl = ConfirmDialogController.class.getResource(fxmlPath);
      if (fxmlUrl == null) {
        System.err.println("ERROR: No se encuentra el archivo FXML: " + fxmlPath);
        return;
      }

      FXMLLoader loader = new FXMLLoader(fxmlUrl);
      DialogPane dialogPane = loader.load();

      // Crear el diálogo
      Dialog<ButtonType> dialog = new Dialog<>();
      dialog.setDialogPane(dialogPane);
      dialog.setTitle(title);

      // Mostrar el diálogo y esperar respuesta
      dialog.showAndWait();

    } catch (IOException e) {
      System.err.println("ERROR: No se puede cargar el diálogo: " + fxmlPath);
      e.printStackTrace();
    }
  }
}
