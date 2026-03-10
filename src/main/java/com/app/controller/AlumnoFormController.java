package com.app.controller;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.util.Callback;
import javafx.util.Duration;

import java.time.LocalDate;
import java.util.List;
import java.util.regex.Pattern;

import com.app.controller.dialogs.ErrorDialogController;
import com.app.controller.dialogs.InfoDialogController;
import com.app.enums.EstadoAlumno;
import com.app.logic.ControladoraLogica;
import com.app.model.Alumno;

public class AlumnoFormController {
  ControladoraLogica controladoraLogica = new ControladoraLogica();
  @FXML
  private TextField txtNombre;
  @FXML
  private TextField txtApellido;
  @FXML
  private TextField txtEmail;
  @FXML
  private TextField txtTelefono;
  @FXML
  private TextField txtDireccion;
  @FXML
  private TextField txtDni;
  @FXML
  private TextField txtMatricula;
  @FXML
  private DatePicker dateFechaNacimiento;
  @FXML
  private ComboBox<EstadoAlumno> cmbEstado;
  @FXML
  private Button btnGuardar;
  @FXML
  private Button btnLimpiar;
  @FXML
  private ToggleGroup generoGroup;
  @FXML
  private RadioButton radioBtnMasculino;
  @FXML
  private RadioButton radioBtnFemenino;
  @FXML
  private RadioButton radioBtnOtro;
  @FXML
  private TableView<Alumno> tblAlumnos;

  @FXML
  public void initialize() {
    // Cargar estados en el ComboBox
    cmbEstado.getItems().setAll(EstadoAlumno.values());

    // Validación en tiempo real
    setupRealTimeValidation();

    // Configurar botones
    btnGuardar.setOnAction(event -> guardarAlumno());
    btnLimpiar.setOnAction(event -> limpiarFormulario());
    cargarAlumnos();
  }

  private void setupRealTimeValidation() {
    // Validar mientras el usuario escribe
    txtNombre.textProperty().addListener((obs, old, newValue) -> validarCampo(txtNombre, "^[a-zA-Z]+$"));
    txtApellido.textProperty().addListener((obs, old, newValue) -> validarCampo(txtApellido, "^[a-zA-Z]+$"));
    txtEmail.textProperty().addListener((obs, old, newValue) -> validarCampo(txtEmail, "^[A-Za-z0-9+_.-]+@(.+)$"));
    txtTelefono.textProperty().addListener((obs, old, newValue) -> validarCampo(txtTelefono, "^[0-9]{7,15}$"));
    txtDni.textProperty().addListener((obs, old, newValue) -> validarCampo(txtDni, "^[0-9]{8}$"));
    txtMatricula.textProperty().addListener((obs, old, newValue) -> validarCampo(txtMatricula, "^[A-Za-z0-9]+$"));
    txtDireccion.textProperty().addListener((obs, old, newValue) -> validarLongitud(txtDireccion, 300));
  }

  private void validarCampo(TextField campo, String regex) {
    if (campo.getText().matches(regex)) {
      campo.setStyle("-fx-border-color: #4caf50; -fx-border-width: 2; -fx-border-radius: 5;");
    } else {
      campo.setStyle("-fx-border-color: #ff6b6b; -fx-border-width: 2; -fx-border-radius: 5;");
    }
  }

  private void validarLongitud(TextField campo, int maxLength) {
    if (campo.getText().length() <= maxLength) {
      campo.setStyle("-fx-border-color: #4caf50; -fx-border-width: 2; -fx-border-radius: 5;");
    } else {
      campo.setStyle("-fx-border-color: #ff6b6b; -fx-border-width: 2; -fx-border-radius: 5;");
    }
  }

  @FXML
  private void guardarAlumno() {
    // Validar todos los campos antes de guardar
    StringBuilder errores = new StringBuilder();

    if (!txtNombre.getText().matches("^[a-zA-Z]+$"))
      errores.append("• Nombre inválido (solo letras)\n");
    if (!txtApellido.getText().matches("^[a-zA-Z]+$"))
      errores.append("• Apellido inválido (solo letras)\n");
    if (!txtEmail.getText().matches("^[A-Za-z0-9+_.-]+@(.+)$"))
      errores.append("• Email inválido\n");
    if (!txtTelefono.getText().matches("^[0-9]{7,15}$"))
      errores.append("• Teléfono inválido (7-15 dígitos)\n");
    if (!txtDni.getText().matches("^[0-9]{8}$"))
      errores.append("• DNI inválido (8 dígitos exactos)\n");
    if (!txtMatricula.getText().matches("^[A-Za-z0-9]+$"))
      errores.append("• Matrícula inválida (solo alfanumérica)\n");
    if (txtDireccion.getText().length() > 300)
      errores.append("• Dirección demasiado larga (máx 300)\n");
    if (dateFechaNacimiento.getValue() == null)
      errores.append("• Fecha de nacimiento obligatoria\n");
    if (cmbEstado.getValue() == null)
      errores.append("• Estado obligatorio\n");
    if (generoGroup.getSelectedToggle() == null)
      errores.append("• Género obligatorio\n");

    if (errores.length() > 0) {
      ErrorDialogController.showDialog("/com/app/dialogs/errordialog.fxml", "Error", errores.toString());
    } else {
      InfoDialogController.showDialog("/com/app/dialogs/info-dialog.fxml", "Éxito", "Alumno guardado correctamente",
          "OK");

      // Aquí iría la lógica para guardar en la base de datos
      Alumno nuevoAlumno = new Alumno();
      nuevoAlumno.setNombre(txtNombre.getText());
      nuevoAlumno.setApellido(txtApellido.getText());
      nuevoAlumno.setEmail(txtEmail.getText());
      nuevoAlumno.setTelefono(txtTelefono.getText());
      nuevoAlumno.setDireccion(txtDireccion.getText());
      nuevoAlumno.setDni(txtDni.getText());
      nuevoAlumno.setMatricula(txtMatricula.getText());
      nuevoAlumno.setFechaNacimiento(dateFechaNacimiento.getValue());
      nuevoAlumno.setEstado(cmbEstado.getValue());
      nuevoAlumno.setGenero(generoGroup.getSelectedToggle().toString());

      controladoraLogica.crearAlumno(nuevoAlumno);
      cargarAlumnos();
      limpiarFormulario();
    }
  }

  @FXML
  private void limpiarFormulario() {
    txtNombre.clear();
    txtApellido.clear();
    txtEmail.clear();
    txtTelefono.clear();
    txtDireccion.clear();
    txtDni.clear();
    txtMatricula.clear();
    dateFechaNacimiento.setValue(null);
    cmbEstado.setValue(null);
    generoGroup.selectToggle(null);

    // Resetear estilos
    txtNombre.setStyle("");
    txtApellido.setStyle("");
    txtEmail.setStyle("");
    txtTelefono.setStyle("");
    txtDireccion.setStyle("");
    txtDni.setStyle("");
    txtMatricula.setStyle("");
  }

  @SuppressWarnings("unchecked")
  private void cargarAlumnos() {
    tblAlumnos.getColumns().clear();

    // Estilo base de la tabla con diseño moderno
    tblAlumnos.setStyle(
        "-fx-background-color: white;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 20, 0, 0, 5);" +
            "-fx-border-radius: 12px;" +
            "-fx-background-radius: 12px;" +
            "-fx-padding: 5px;");

    // Configuración visual mejorada
    tblAlumnos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    tblAlumnos.setPlaceholder(new Label("📚 No hay alumnos en la Base de Datos") {
      {
        setStyle("-fx-font-size: 16px; -fx-text-fill: #7f8c8d; -fx-font-weight: bold;");
      }
    });

    // Columna ID con diseño moderno
    TableColumn<Alumno, Long> colId = new TableColumn<>("#");
    colId.setCellValueFactory(new PropertyValueFactory<>("id"));
    colId.setPrefWidth(50);
    colId.setStyle(
        "-fx-alignment: CENTER;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14px;" +
            "-fx-background-color: linear-gradient(to bottom, #f8f9fa, #e9ecef);" +
            "-fx-border-color: #dee2e6;" +
            "-fx-border-width: 0 1px 2px 0;");

    // Columna Nombre
    TableColumn<Alumno, String> colNombre = new TableColumn<>("NOMBRE");
    colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
    colNombre.setPrefWidth(150);
    colNombre.setStyle(
        "-fx-alignment: CENTER;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14px;" +
            "-fx-background-color: linear-gradient(to bottom, #f8f9fa, #e9ecef);" +
            "-fx-border-color: #dee2e6;" +
            "-fx-border-width: 0 1px 2px 0;");
    // Estilo para las celdas de nombre
    colNombre.setCellFactory(column -> new TableCell<Alumno, String>() {
      @Override
      protected void updateItem(String item, boolean empty) {
        super.updateItem(item, empty);
        if (empty || item == null) {
          setText(null);
          setGraphic(null);
        } else {
          setText(item);
          setStyle(
              "-fx-font-size: 14px; -fx-padding: 8px; -fx-font-weight: bold; -fx-font-fill: #3b3e41; -fx-alignment: CENTER;");
        }
      }
    });

    // Columna Apellido
    TableColumn<Alumno, String> colApellido = new TableColumn<>("APELLIDO");
    colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
    colApellido.setPrefWidth(150);
    colApellido.setStyle(
        "-fx-alignment: CENTER;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14px;" +
            "-fx-background-color: linear-gradient(to bottom, #f8f9fa, #e9ecef);" +
            "-fx-border-color: #dee2e6;" +
            "-fx-border-width: 0 1px 2px 0;");
    // Estilo para las celdas de apellido
    colApellido.setCellFactory(column -> new TableCell<Alumno, String>() {
      @Override
      protected void updateItem(String item, boolean empty) {
        super.updateItem(item, empty);
        if (empty || item == null) {
          setText(null);
          setGraphic(null);
        } else {
          setText(item);
          setStyle(
              "-fx-font-size: 14px; -fx-padding: 8px; -fx-font-weight: bold; -fx-font-fill: #3b3e41; -fx-alignment: CENTER;");
        }
      }
    });

    // COLUMNA DE ACCIONES MEJORADA
    TableColumn<Alumno, Void> colAcciones = new TableColumn<>("ACCIONES");
    colAcciones.setPrefWidth(200);
    colAcciones.setStyle(
        "-fx-alignment: CENTER;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14px;" +
            "-fx-background-color: linear-gradient(to bottom, #f8f9fa, #e9ecef);" +
            "-fx-border-color: #dee2e6;" +
            "-fx-border-width: 0 0 2px 0;");

    // Configurar celda con botones profesionales
    colAcciones.setCellFactory(new Callback<TableColumn<Alumno, Void>, TableCell<Alumno, Void>>() {
      @Override
      public TableCell<Alumno, Void> call(final TableColumn<Alumno, Void> param) {
        return new TableCell<Alumno, Void>() {

          private final Button btnEditar = new Button("✎ Editar");
          private final Button btnEliminar = new Button("🗑 Eliminar");
          private final Button btnDatos = new Button("🗑 Ver Datos");
          private final HBox pane = new HBox(10, btnEditar, btnEliminar, btnDatos);

          {
            // Configuración del contenedor
            pane.setAlignment(Pos.CENTER);
            pane.setPadding(new Insets(5, 0, 5, 0));

            // ESTILOS PROFESIONALES PARA BOTONES

            // Botón Editar - Estilo moderno
            btnEditar.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #4CAF50, #45a049);" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;" +
                    "-fx-font-size: 12px;" +
                    "-fx-padding: 8px 15px;" +
                    "-fx-background-radius: 25px;" +
                    "-fx-cursor: hand;" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");

            // Botón Eliminar - Estilo moderno
            btnEliminar.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #f44336, #d32f2f);" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;" +
                    "-fx-font-size: 12px;" +
                    "-fx-padding: 8px 15px;" +
                    "-fx-background-radius: 25px;" +
                    "-fx-cursor: hand;" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");

            btnDatos.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #f4e736, #dacc4e);" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;" +
                    "-fx-font-size: 12px;" +
                    "-fx-padding: 8px 15px;" +
                    "-fx-background-radius: 25px;" +
                    "-fx-cursor: hand;" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");

            // Efectos HOVER para botón Editar
            btnEditar.setOnMouseEntered(e -> btnEditar.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #45a049, #4CAF50);" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;" +
                    "-fx-font-size: 12px;" +
                    "-fx-padding: 8px 15px;" +
                    "-fx-background-radius: 25px;" +
                    "-fx-cursor: hand;" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);" +
                    "-fx-scale-x: 1.05;" +
                    "-fx-scale-y: 1.05;"));

            btnEditar.setOnMouseExited(e -> btnEditar.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #4CAF50, #45a049);" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;" +
                    "-fx-font-size: 12px;" +
                    "-fx-padding: 8px 15px;" +
                    "-fx-background-radius: 25px;" +
                    "-fx-cursor: hand;" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);"));

            // Efectos HOVER para botón Eliminar
            btnEliminar.setOnMouseEntered(e -> btnEliminar.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #d32f2f, #f44336);" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;" +
                    "-fx-font-size: 12px;" +
                    "-fx-padding: 8px 15px;" +
                    "-fx-background-radius: 25px;" +
                    "-fx-cursor: hand;" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);" +
                    "-fx-scale-x: 1.05;" +
                    "-fx-scale-y: 1.05;"));

            btnEliminar.setOnMouseExited(e -> btnEliminar.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #f44336, #d32f2f);" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;" +
                    "-fx-font-size: 12px;" +
                    "-fx-padding: 8px 15px;" +
                    "-fx-background-radius: 25px;" +
                    "-fx-cursor: hand;" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);"));

            // Acciones de los botones
            btnEditar.setOnAction(event -> {
              Alumno alumno = getTableView().getItems().get(getIndex());
              // editarAlumno(alumno);
              // Animación de clic
              btnEditar.setStyle(
                  "-fx-background-color: linear-gradient(to bottom, #3d8b40, #4CAF50);" +
                      "-fx-text-fill: white;" +
                      "-fx-font-weight: bold;" +
                      "-fx-font-size: 12px;" +
                      "-fx-padding: 8px 15px;" +
                      "-fx-background-radius: 25px;" +
                      "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 3, 0, 0, 1);" +
                      "-fx-scale-x: 0.95;" +
                      "-fx-scale-y: 0.95;");

              // Restaurar estilo después de la animación
              PauseTransition pause = new PauseTransition(Duration.millis(100));
              pause.setOnFinished(e -> {
                btnEditar.setStyle(
                    "-fx-background-color: linear-gradient(to bottom, #4CAF50, #45a049);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 12px;" +
                        "-fx-padding: 8px 15px;" +
                        "-fx-background-radius: 25px;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");
              });
              pause.play();
            });

            btnEliminar.setOnAction(event -> {
              Alumno alumno = getTableView().getItems().get(getIndex());
              // eliminarAlumno(alumno);
              // Animación de clic
              btnEliminar.setStyle(
                  "-fx-background-color: linear-gradient(to bottom, #b71c1c, #f44336);" +
                      "-fx-text-fill: white;" +
                      "-fx-font-weight: bold;" +
                      "-fx-font-size: 12px;" +
                      "-fx-padding: 8px 15px;" +
                      "-fx-background-radius: 25px;" +
                      "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 3, 0, 0, 1);" +
                      "-fx-scale-x: 0.95;" +
                      "-fx-scale-y: 0.95;");

              PauseTransition pause = new PauseTransition(Duration.millis(100));
              pause.setOnFinished(e -> {
                btnEliminar.setStyle(
                    "-fx-background-color: linear-gradient(to bottom, #f44336, #d32f2f);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 12px;" +
                        "-fx-padding: 8px 15px;" +
                        "-fx-background-radius: 25px;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");
              });
              pause.play();
            });
          }

          @Override
          public void updateItem(Void item, boolean empty) {
            super.updateItem(item, empty);
            if (empty) {
              setGraphic(null);
            } else {
              setGraphic(pane);
              // Efecto de hover en la fila
              TableRow<Alumno> row = getTableRow();
              if (row != null) {
                row.hoverProperty().addListener((obs, oldVal, newVal) -> {
                  if (newVal) {
                    row.setStyle("-fx-background-color: #f5f5f5; -fx-transition: all 0.3s;");
                  } else {
                    row.setStyle("-fx-background-color: transparent; -fx-transition: all 0.3s;");
                  }
                });
              }
            }
          }
        };
      }
    });

    // Efecto zebra para las filas (colores alternados)
    tblAlumnos.setRowFactory(tv -> new TableRow<Alumno>() {
      @Override
      protected void updateItem(Alumno item, boolean empty) {
        super.updateItem(item, empty);
        if (!empty) {
          if (getIndex() % 2 == 0) {
            setStyle("-fx-background-color: white;");
          } else {
            setStyle("-fx-background-color: #fafafa;");
          }
        }
      }
    });

    // Agregar todas las columnas
    tblAlumnos.getColumns().addAll(colId, colNombre, colApellido, colAcciones);

    // Cargar datos
    List<Alumno> alumnos = controladoraLogica.traerAlumnos();
    ObservableList<Alumno> data = FXCollections.observableArrayList(alumnos);
    tblAlumnos.setItems(data);

    // Animación de entrada para la tabla
    FadeTransition ft = new FadeTransition(Duration.millis(500), tblAlumnos);
    ft.setFromValue(0);
    ft.setToValue(1);
    ft.play();
  }
}