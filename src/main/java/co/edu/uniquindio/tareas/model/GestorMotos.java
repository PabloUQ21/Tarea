package co.edu.uniquindio.tareas.model;

import java.util.ArrayList;

public class GestorMotos {
    private static GestorMotos instancia;
    private ArrayList<Moto> listaMotos;
    private ArrayList<Observador> observadores;

    private GestorMotos() {
        listaMotos = new ArrayList<Moto>();
        observadores = new +ArrayList<Observador>();
    }

    public static GestorMotos getInstancia() {
        if (instancia == null) {
            instancia = new GestorMotos();
        }
        return instancia;
    }

    public void agregarMoto(Moto moto) {
        listaMotos.add(moto);
        notificarObservadores();
    }

    public ArrayList<Moto> getListaMotos() {
        return listaMotos;
    }

    public void agregarObservador(Observador o) {
        observadores.add(o);
    }

    private void notificarObservadores() {
        for (Observador o : observadores) {
            o.actualizar();
        }
    }
}
}
        }
