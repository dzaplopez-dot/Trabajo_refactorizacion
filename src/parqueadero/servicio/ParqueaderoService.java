package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;

import parqueadero.modelo.Bicicleta;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Registro;
import parqueadero.modelo.Vehiculo;
import parqueadero.notificacion.NotificadorCorreo;
import parqueadero.repositorio.RepositorioMemoria;

public class ParqueaderoService {

    private RepositorioMemoria repositorio = new RepositorioMemoria();
    private NotificadorCorreo notificador = new NotificadorCorreo();
    private CalculadoraTarifa calculadora = new CalculadoraTarifa();
    private Caja caja = new Caja();
    private ImpresoraTiquetes impresora = new ImpresoraTiquetes();

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador;
        if (vehiculo instanceof Bicicleta) {
            identificador = ((Bicicleta) vehiculo).getCodigoFicha();
        } else {
            identificador = vehiculo.getPlaca();
        }

        int cupos;
        switch (vehiculo.getTipo()) {
            case "CARRO":
                cupos = 2;
                break;
            case "MOTO":
                cupos = 3;
                break;
            case "BICICLETA":
                cupos = 5;
                break;
            default:
                System.out.println("Tipo de vehiculo no soportado: " + vehiculo.getTipo());
                return;
        }

        if (repositorio.contarActivosPorTipo(vehiculo.getTipo()) >= cupos) {
            System.out.println("No hay cupo para " + vehiculo.getTipo() + " (" + identificador + ")");
            System.out.println();
            return;
        }

        Registro registro = new Registro();
        registro.identificador = identificador;
        registro.tipo = vehiculo.getTipo();
        registro.cliente = cliente;
        registro.horaEntrada = hora;
        registro.activo = true;
        repositorio.guardar(registro);

        impresora.imprimirEntrada(vehiculo.getTipo(), identificador, cliente.getNombre(), hora);
        System.out.println();
    }

    public void registrarSalida(String identificador, LocalDateTime hora, String medioPago) {
        Registro registro = repositorio.buscarActivo(identificador);
        if (registro == null) {
            System.out.println("No se encontro el vehiculo " + identificador);
            System.out.println();
            return;
        }

        long minutos = Duration.between(registro.horaEntrada, hora).toMinutes();
        long horas = minutos / 60;
        if (minutos % 60 != 0) {
            horas = horas + 1;
        }

        double valor = calculadora.calcular(registro.tipo, horas, registro.cliente);

        Caja.ResultadoPago pago = caja.procesar(medioPago, valor);
        if (pago == null) {
            System.out.println("Medio de pago no valido: " + medioPago);
            System.out.println();
            return;
        }

        if (!(registro.cliente instanceof ClienteMensualidad)) {
            registro.cliente.pagar(pago.valorFinal);
        }

        registro.horaSalida = hora;
        registro.valor = pago.valorFinal;
        registro.medioPago = medioPago;
        registro.activo = false;

        impresora.imprimirSalida(registro, horas, pago.valorFinal, medioPago, pago.referencia);

        if (registro.cliente.getCorreo() != null) {
            notificador.enviar(registro.cliente.getCorreo(), "Salida registrada",
                    "Su vehiculo " + registro.identificador + " salio a las " + hora.toLocalTime() + ".");
        }
        System.out.println();
    }

    public void cerrarCaja() {
        caja.cerrarCaja();
    }

    public void generarReporteMensual() {
        caja.generarReporteMensual(repositorio.listar());
    }

    public void enviarCorreoPromocional(String mensaje) {
        for (Registro r : repositorio.listar()) {
            if (r.cliente.getCorreo() != null) {
                notificador.enviar(r.cliente.getCorreo(), "Promocion", mensaje);
            }
        }
        System.out.println();
    }
}
