package parqueadero.modelo;

public class Camioneta implements Vehiculo {

    private final String placa;

    public Camioneta(String placa) {
        this.placa = placa;
    }

    @Override
    public String getTipo() {
        return "CAMIONETA";
    }

    @Override
    public String getIdentificador() {
        return placa;
    }

    @Override
    public double getTarifaPorHora() {
        return 5000;
    }

    @Override
    public int getCupos() {
        return 1;
    }
}
