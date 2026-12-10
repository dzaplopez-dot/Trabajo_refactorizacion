package parqueadero.servicio;

import java.time.LocalDateTime;

import parqueadero.modelo.Registro;

public class ImpresoraTiquetes {

    public void imprimirEntrada(String tipo, String identificador, String nombreCliente, LocalDateTime hora) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE ENTRADA");
        System.out.println("==============================");
        System.out.println("Vehiculo: " + tipo + " " + identificador);
        System.out.println("Cliente:  " + nombreCliente);
        System.out.println("Entrada:  " + hora.toLocalTime());
        System.out.println("==============================");
    }

    public void imprimirSalida(Registro registro, long horas, double valor, String medioPago, String referencia) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE SALIDA");
        System.out.println("==============================");
        System.out.println("Vehiculo: " + registro.tipo + " " + registro.identificador);
        System.out.println("Cliente:  " + registro.cliente.getNombre());
        System.out.println("Entrada:  " + registro.horaEntrada.toLocalTime());
        System.out.println("Salida:   " + registro.horaSalida.toLocalTime());
        System.out.println("Tiempo:   " + horas + " h");
        System.out.println("Valor:    " + registro.cliente.formatearValor(valor));
        System.out.println("Pago:     " + medioPago);
        if (!referencia.equals("")) {
            System.out.println("Ref.:     " + referencia);
        }
        System.out.println("==============================");
    }
}
