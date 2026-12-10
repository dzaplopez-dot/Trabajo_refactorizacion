package parqueadero.servicio;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;

public class CalculadoraTarifa {

    public double calcular(String tipo, long horas, Cliente cliente) {
        double valor;
        if (tipo.equals("CARRO")) {
            valor = horas * 4000;
        } else if (tipo.equals("MOTO")) {
            valor = horas * 2000;
        } else if (tipo.equals("BICICLETA")) {
            valor = horas * 500;
        } else {
            valor = 0;
        }

        if (cliente.isEstudiante()) {
            valor = valor - (valor * 0.10);
        }

        if (cliente instanceof ClienteMensualidad) {
            valor = 0;
        }

        return valor;
    }
}
