package parqueadero.modelo;

public class Moto implements Vehiculo {

    private final String placa;

    public Moto(String placa) {
        this.placa = placa;
    }

    @Override
    public String getTipo() {
        return "MOTO";
    }

    @Override
    public String getIdentificador() {
        return placa;
    }

    @Override
    public double getTarifaPorHora() {
        return 2000;
    }

    @Override
    public int getCupos() {
        return 3;
    }
}
