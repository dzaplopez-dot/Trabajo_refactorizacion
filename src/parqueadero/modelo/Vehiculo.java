package parqueadero.modelo;

public interface Vehiculo {

    String getTipo();

    String getIdentificador();

    double getTarifaPorHora();

    int getCupos();
}
