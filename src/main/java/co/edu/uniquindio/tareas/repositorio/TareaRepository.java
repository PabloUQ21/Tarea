package co.edu.uniquindio.tareas.repositorio;

import co.edu.uniquindio.tareas.model.ListaTareas;
import co.edu.uniquindio.tareas.model.TareaFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

import static co.edu.uniquindio.tareas.model.TareaFactory.*; // crear(...), crearPersonalizada(...), TipoTarea

/**
 * Repositorio de tareas (Singleton) que usa TareaFactory para crear instancias coherentes.
 */
public class TareaRepository {

    // ===== Singleton =====
    private static volatile TareaRepository instancia;

    public static TareaRepository getInstancia() {
        if (instancia == null) {
            synchronized (TareaRepository.class) {
                if (instancia == null) instancia = new TareaRepository();
            }
        }
        return instancia;
    }

    // ===== Estado =====
    private final ObservableList<ListaTareas> tareas = FXCollections.observableArrayList();

    private TareaRepository() {
        cargarDatosEjemplo(); // semillas iniciales
    }

    // ===== CRUD =====
    public ObservableList<ListaTareas> getTareas() {
        return tareas;
    }

    public void agregarTarea(ListaTareas t) {
        tareas.add(t);
    }

    public boolean eliminarTarea(ListaTareas t) {
        return tareas.remove(t);
    }

    public int getCantidad() {
        return tareas.size();
    }

    // ===== Consultas útiles =====
    public ListaTareas buscarPorDescripcionExacta(String descripcion) {
        if (descripcion == null) return null;
        return tareas.stream()
                .filter(t -> descripcion.equalsIgnoreCase(t.getTareas()))
                .findFirst()
                .orElse(null);
    }

    public List<ListaTareas> filtrarPorEstado(boolean completada) {
        return tareas.stream()
                .filter(t -> Boolean.TRUE.equals(t.getEstado()) == completada)
                .toList();
    }

    public List<ListaTareas> filtrarPorPrioridad(boolean alta) {
        return tareas.stream()
                .filter(t -> Boolean.TRUE.equals(t.getPrioridad()) == alta)
                .toList();
    }

    // ===== Semillas con Factory =====
    private void cargarDatosEjemplo() {
        // Usando tipos predefinidos
        tareas.add(crear(TipoTarea.URGENTE,    "Preparar informe de ventas"));
        tareas.add(crear(TipoTarea.NORMAL,     "Comprar materiales de oficina"));
        tareas.add(crear(TipoTarea.LARGOPLAZO, "Revisar módulos JavaFX"));

        // Personalizada (con fechas ISO si lo necesitas)
        tareas.add(TareaFactory.crearPersonalizada(
                "Enviar correos al equipo", true, "2025-10-12", "", true
        ));
    }

    // ===== (Opcional) reemplazar todas las tareas de golpe =====
    public void setAll(List<ListaTareas> nuevas) {
        tareas.setAll(nuevas);
    }
}

