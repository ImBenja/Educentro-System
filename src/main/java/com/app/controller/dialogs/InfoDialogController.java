package com.app.controller.dialogs;

import java.net.URL;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;

public class InfoDialogController {

  public static void showDialog(String fxmlPath, String title, String message, String detalles) {
    try {
      URL fxmlUrl = InfoDialogController.class.getResource(fxmlPath);
      if (fxmlUrl == null) {
        ErrorDialogController.showDialog("/com/app/dialogs/errordialog.fxml", "Error archivo no encontrado",
            "No se pudo encontrar el archivo: " + fxmlUrl);
        return;
      }
      // Cargar el FXML del diálogo
      FXMLLoader loader = new FXMLLoader(fxmlUrl);
      DialogPane dialogPane = loader.load();

      Dialog<ButtonType> dialog = new Dialog<>();
      dialog.setDialogPane(dialogPane);
      dialog.setTitle(title);

      try {
        Label lblMessage = (Label) dialogPane.lookup("#lblMessage");
        Label lblDetalles = (Label) dialogPane.lookup("#lblDetalles");
        if (lblMessage != null)
          lblMessage.setText(message);
        if (lblDetalles != null)
          lblDetalles.setText(detalles);
      } catch (Exception e) {
        System.err
            .println("ERROR: No se pueden encontrar los elementos lblMessage o lblDetalles en el FXML: " + fxmlPath);
        e.printStackTrace();
      }

      dialog.showAndWait();

    } catch (Exception e) {
      ErrorDialogController.showDialog("/com/app/dialogs/errordialog.fxml", "Error " + e.getMessage(),
          "Codigo: " + e.getMessage());
    }
  }
}
