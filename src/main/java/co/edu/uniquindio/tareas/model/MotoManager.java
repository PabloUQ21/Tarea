package co.edu.uniquindio.tareas.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MotoManager {
    private MotoRepository repositorio = MotoRepository.getInstancia();
    private ObservableList<Moto> listaObservable = FXCollectiolns.observableArrayList();

    public void registrarMoto(String placa, String marca, String modelo) {
        Moto nueva = MotoFactory.crearMoto(placa, marca, modelo);
        repositorio.agregarMoto(nueva);
        listaObservable.setAll(repositorio.obtenerMotos());
    }

    public ObservableList<Moto> obtenerListaObservable() {
        return listaObservable;
    }
}

