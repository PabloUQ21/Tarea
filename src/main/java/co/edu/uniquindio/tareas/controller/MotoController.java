package co.edu.uniquindio.tareas.controller;

import co.edu.uniquindio.tareas.model.Moto;
import co.edu.uniquindio.tareas.model.MotoManager;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MotoController {

    @FXML
    private TextField txtPlaca;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtModelo;

    @FXML
    private TableView<Moto> tablaMotos;

    @FXML
    private TableColumn<Moto, String> colPlaca;

    @FXML
    private TableColumn<Moto, String> colMarca;

    @FXML
    private TableColumn<Moto, String> colModelo;

    private MotoManager manager = new MotoManager();

    @FXML
    public void initialize() {
        colPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        tablaMotos.setItems(manager.obtenerListaObservable());
    }

    @FXML
    public void agregarMoto() {
        String placa = txtPlaca.getText();
        String marca = txtMarca.getText();
        String modelo = txtModelo.getText();

        if (!placa.isEmpty() && !marca.isEmpty() && !modelo.isEmpty()) {
            manager.registrarMoto(placa, marca, modelo);
            txtPlaca.clear();
            txtMarca.clear();
            txtModelo.clear();
        }
    }
}