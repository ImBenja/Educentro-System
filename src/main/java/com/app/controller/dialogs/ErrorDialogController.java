package com.app.controller.dialogs;

import java.net.URL;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;

public class ErrorDialogController {

  public static void showDialog(String fxmlPath, String title, String error) {
    try {
      URL fxmlUrl = ErrorDialogController.class.getResource(fxmlPath);
      if (fxmlUrl == null) {
        System.err.println("ERROR: No se encuentra el archivo FXML: " + fxmlPath);
        return;
      }

      FXMLLoader loader = new FXMLLoader(fxmlUrl);
      DialogPane dialogPane = loader.load();

      Dialog<ButtonType> dialog = new Dialog<>();
      dialog.setDialogPane(dialogPane);
      dialog.setTitle(title);

      try {
        Label lblError = (Label) dialogPane.lookup("#lblError");
        if (lblError != null)
          lblError.setText(error);

      } catch (Exception e) {
        System.err
            .println("ERROR: No se pueden encontrar los elementos lblMessage o lblDetalles en el FXML: " + fxmlPath);
        e.printStackTrace();
      }

      dialog.showAndWait();

    } catch (Exception e) {
      System.err.println("ERROR: No se puede cargar el diálogo: " + fxmlPath);
      e.printStackTrace();
    }
  }
}
