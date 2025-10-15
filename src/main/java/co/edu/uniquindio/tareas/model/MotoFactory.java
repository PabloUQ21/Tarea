package co.edu.uniquindio.tareas.model;

public class MotoFactory {
    public static Moto crearMoto(String placa, String marca, int modelo) {
        EstrategiaCosto estrategia;

        if (marca.equalsIgnoreCase("Yamaha") || marca.equalsIgnoreCase("Honda")) {
            estrategia = new CostoEconomica();
        } else {
            estrategia = new CostoDeportiva();
        }

        return new Moto(placa, marca, modelo, estrategia);
    }
}