package parqueadero.modelo;

public class Carro implements Vehiculo {

    private final String placa;

    public Carro(String placa) {
        this.placa = placa;
    }

    @Override
    public String getTipo() {
        return "CARRO";
    }

    @Override
    public String getIdentificador() {
        return placa;
    }

    @Override
    public double getTarifaPorHora() {
        return 4000;
    }

    @Override
    public int getCupos() {
        return 2;
    }
}
