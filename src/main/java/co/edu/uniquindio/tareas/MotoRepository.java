package co.edu.uniquindio.tareas;

import java.util.ArrayList;
import java.util.List;

public class MotoRepository {
    private static MotoRepository instancia;
    private List<Moto> motos;

    private MotoRepository() {
        motos = new ArrayList<>();
    }

    public static MotoRepository getInstancia() {
        if (instancia == null) {
            instancia = new MotoRepository();
        }
        return instancia;
    }

    public void agregarMoto(Moto moto) {
        motos.add(moto);
    }

    public List<Moto> obtenerMotos() {
        return motos;
    }
}
