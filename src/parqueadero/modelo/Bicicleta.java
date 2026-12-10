package parqueadero.modelo;

public class Bicicleta implements Vehiculo {

    private final String codigoFicha;

    public Bicicleta(String codigoFicha) {
        this.codigoFicha = codigoFicha;
    }

    @Override
    public String getTipo() {
        return "BICICLETA";
    }

    @Override
    public String getIdentificador() {
        return codigoFicha;
    }

    @Override
    public double getTarifaPorHora() {
        return 500;
    }

    @Override
    public int getCupos() {
        return 5;
    }
}
