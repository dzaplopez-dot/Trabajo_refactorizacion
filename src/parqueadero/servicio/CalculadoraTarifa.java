package parqueadero.servicio;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Vehiculo;

public class CalculadoraTarifa {

    public double calcular(Vehiculo vehiculo, long horas, Cliente cliente) {
        double valor = vehiculo.getTarifaPorHora() * horas;

        if (cliente.isEstudiante()) {
            valor = valor - (valor * 0.10);
        }

        if (cliente instanceof ClienteMensualidad) {
            valor = 0;
        }

        return valor;
    }
}
