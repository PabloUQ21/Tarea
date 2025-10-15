package co.edu.uniquindio.tareas.model;

public class Moto {
    public class Moto {
        private String placa;
        private String marca;
        private int modelo;

        public Moto(String placa, String marca, int modelo) {
            this.placa = placa;
            this.marca = marca;
            this.modelo = modelo;
        }

        public String getPlaca() {
            return placa;
        }

        public String getMarca() {
            return marca;
        }

        public int getModelo() {
            return modelo;
        }

        public void setPlaca(String placa) {
            this.placa = placa;
        }

        public void setMarca(String marca) {
            this.marca = marca;
        }

        public void setModelo(int modelo) {
            this.modelo = modelo;
        }

        private EstrategiaCosto estrategia;

        public Moto(String placa, String marca, int modelo, EstrategiaCosto estrategia) {
            this.placa = placa;
            this.marca = marca;
            this.modelo = modelo;
            this.estrategia = estrategia;
        }

        public double obtenerCostoRegistro() {
            return estrategia.calcularCosto();
        }

        @Override
        public String toString() {
            return "Moto{" +
                    "placa='" + placa + '\'' +
                    ", marca='" + marca + '\'' +
                    ", modelo=" + modelo +
                    '}';
        }
    }
}


