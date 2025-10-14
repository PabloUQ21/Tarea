package co.edu.uniquindio.tareas.controller;

import co.edu.uniquindio.tareas.model.ListaTareas;
import co.edu.uniquindio.tareas.repositorio.TareaRepository;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.Date;

public class TareasController {


    @FXML private TextField txtTarea;
    @FXML private CheckBox chkPrioridad;
    @FXML private DatePicker dpInicio;
    @FXML private DatePicker dpPlazo;
    @FXML private CheckBox chkEstado;


    @FXML private TableView<ListaTareas> tabla;
    @FXML private TableColumn<ListaTareas, String>  colTarea;
    @FXML private TableColumn<ListaTareas, Boolean> colPrioridad;
    @FXML private TableColumn<ListaTareas, String>  colInicio;
    @FXML private TableColumn<ListaTareas, String>  colPlazo;
    @FXML private TableColumn<ListaTareas, Boolean> colEstado;

    // Formato para mostrar fechas
    private final SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");

    @FXML
    public void initialize() {
        // 1) Fuente de datos: lista observable del repositorio (con semillas)
        tabla.setItems(TareaRepository.getInstancia().getTareas());

        // 2) Columnas -> ValueFactory
        colTarea.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTareas()));

        colPrioridad.setCellValueFactory(c ->
                new SimpleBooleanProperty(Boolean.TRUE.equals(c.getValue().getPrioridad())).asObject());

        colEstado.setCellValueFactory(c ->
                new SimpleBooleanProperty(Boolean.TRUE.equals(c.getValue().getEstado())).asObject());

        colInicio.setCellValueFactory(c -> {
            Date d = c.getValue().getFechaInicio();
            return new SimpleStringProperty(d == null ? "" : fmt.format(d));
        });

        colPlazo.setCellValueFactory(c -> {
            Date d = c.getValue().getFechaPlazo();
            return new SimpleStringProperty(d == null ? "" : fmt.format(d));
        });

        // 3) Columnas -> CellFactory (presentación amigable)
        colPrioridad.setCellFactory(col -> new TableCell<>() {
            @Override protected void updateItem(Boolean v, boolean empty) {
                super.updateItem(v, empty);
                setText(empty ? null : (Boolean.TRUE.equals(v) ? "Alta" : "Normal"));
            }
        });

        colEstado.setCellFactory(col -> new TableCell<>() {
            @Override protected void updateItem(Boolean v, boolean empty) {
                super.updateItem(v, empty);
                setText(empty ? null : (Boolean.TRUE.equals(v) ? "Hecha" : "Pendiente"));
            }
        });

        // 4) Doble-click en la fila: alterna estado y aplica estilo
        tabla.setRowFactory(tv -> {
            TableRow<ListaTareas> row = new TableRow<>() {
                @Override
                protected void updateItem(ListaTareas item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setStyle("");
                    } else if (Boolean.TRUE.equals(item.getEstado())) {
                        // verde suave para completadas (opcional)
                        setStyle("-fx-background-color: rgba(0,150,0,0.10);");
                    } else {
                        setStyle("");
                    }
                }
            };
            row.setOnMouseClicked(ev -> {
                if (ev.getClickCount() == 2 && !row.isEmpty()) {
                    ListaTareas tarea = row.getItem();
                    tarea.setEstado(!Boolean.TRUE.equals(tarea.getEstado()));
                    tabla.refresh(); // POJO simple: refrescar para que se vea el cambio
                }
            });
            return row;
        });

        // Placeholder cuando no hay datos
        tabla.setPlaceholder(new Label("Sin tareas aún"));
    }

    // --- Acciones de botones ---

    @FXML
    private void agregar() {
        String tarea = txtTarea.getText() == null ? "" : txtTarea.getText().trim();
        if (tarea.isEmpty()) {
            alert("Escribe una descripción de la tarea.");
            return;
        }

        Date inicio = dpInicio.getValue() == null ? null :
                Date.from(dpInicio.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date plazo = dpPlazo.getValue() == null ? null :
                Date.from(dpPlazo.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant());

        ListaTareas nueva = new ListaTareas(
                tarea,
                chkPrioridad.isSelected(),
                inicio,
                plazo,
                chkEstado.isSelected()
        );

        TareaRepository.getInstancia().agregarTarea(nueva);

        // limpiar formulario
        txtTarea.clear();
        chkPrioridad.setSelected(false);
        dpInicio.setValue(null);
        dpPlazo.setValue(null);
        chkEstado.setSelected(false);
    }

    @FXML
    private void eliminar() {
        ListaTareas sel = tabla.getSelectionModel().getSelectedItem();
        if (sel == null) {
            alert("Selecciona una fila para eliminar.");
            return;
        }
        TareaRepository.getInstancia().eliminarTarea(sel);
    }

    // --- Utilidad simple para mensajes ---
    private void alert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK).showAndWait();
    }
}
