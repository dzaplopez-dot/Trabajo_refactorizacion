package parqueadero.servicio;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.Vehiculo;

public class CalculadoraTarifa {

    public double calcular(Vehiculo vehiculo, long horas, Cliente cliente) {
        double valorBase = vehiculo.getTarifaPorHora() * horas;
        return cliente.calcularTarifa(valorBase);
    }
}
