package parqueadero.app;

import java.time.LocalDateTime;
import java.util.List;

import parqueadero.modelo.Bicicleta;
import parqueadero.modelo.Camioneta;
import parqueadero.modelo.Carro;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Moto;
import parqueadero.modelo.TipoVehiculo;
import parqueadero.notificacion.Notificador;
import parqueadero.notificacion.NotificadorCorreo;
import parqueadero.pago.Efectivo;
import parqueadero.pago.Daviplata;
import parqueadero.pago.MedioPago;
import parqueadero.pago.Nequi;
import parqueadero.pago.Tarjeta;
import parqueadero.repositorio.Repositorio;
import parqueadero.repositorio.RepositorioMemoria;
import parqueadero.roles.Administrador;
import parqueadero.roles.Taquillero;
import parqueadero.servicio.Caja;
import parqueadero.servicio.CalculadoraTarifa;
import parqueadero.servicio.ImpresoraTiquetes;
import parqueadero.servicio.ParqueaderoService;
import parqueadero.servicio.ReporteMensual;

public class Main {

    public static void main(String[] args) {
        List<MedioPago> medios = List.of(new Efectivo(), new Tarjeta(), new Nequi(), new Daviplata());
        List<TipoVehiculo> tipos = List.of(
                new TipoVehiculo("CARRO", "Carros"),
                new TipoVehiculo("MOTO", "Motos"),
                new TipoVehiculo("BICICLETA", "Bicicletas"),
                new TipoVehiculo("CAMIONETA", "Camionetas"));

        Repositorio repositorio = new RepositorioMemoria();
        Notificador notificador = new NotificadorCorreo();
        CalculadoraTarifa calculadora = new CalculadoraTarifa();
        ImpresoraTiquetes impresora = new ImpresoraTiquetes();
        Caja caja = new Caja(medios);
        ReporteMensual reporte = new ReporteMensual(tipos);

        ParqueaderoService servicio = new ParqueaderoService(
                repositorio, notificador, calculadora, impresora, caja, reporte);

        Taquillero taquillero = new Taquillero("Pedro", servicio);
        Administrador administrador = new Administrador("Laura", servicio);

        Cliente ana = new Cliente("Ana Gomez", "ana@correo.com", false);
        Cliente luis = new Cliente("Luis Rios", null, true);
        Cliente marta = new ClienteMensualidad("Marta Lopez", "marta@correo.com");
        Cliente jorge = new Cliente("Jorge Perez", null, false);

        taquillero.registrarEntrada(new Carro("ABC123"), ana, LocalDateTime.of(2026, 11, 27, 8, 0));
        taquillero.registrarEntrada(new Moto("XYZ98F"), luis, LocalDateTime.of(2026, 11, 27, 8, 15));
        taquillero.registrarEntrada(new Bicicleta("B-07"), luis, LocalDateTime.of(2026, 11, 27, 8, 30));
        taquillero.registrarEntrada(new Carro("DEF456"), marta, LocalDateTime.of(2026, 11, 27, 9, 0));
        taquillero.registrarEntrada(new Carro("GHI789"), jorge, LocalDateTime.of(2026, 11, 27, 9, 10));

        taquillero.registrarSalida("ABC123", LocalDateTime.of(2026, 11, 27, 10, 20), "EFECTIVO");
        taquillero.registrarSalida("XYZ98F", LocalDateTime.of(2026, 11, 27, 9, 0), "NEQUI");
        taquillero.registrarSalida("B-07", LocalDateTime.of(2026, 11, 27, 12, 0), "TARJETA");
        taquillero.registrarSalida("DEF456", LocalDateTime.of(2026, 11, 27, 17, 0), "EFECTIVO");
        taquillero.registrarSalida("ZZZ000", LocalDateTime.of(2026, 11, 27, 17, 5), "EFECTIVO");

        taquillero.registrarEntrada(new Camioneta("JKL321"), jorge, LocalDateTime.of(2026, 11, 27, 13, 0));
        taquillero.registrarSalida("JKL321", LocalDateTime.of(2026, 11, 27, 15, 30), "DAVIPLATA");

        administrador.cerrarCaja();
        administrador.generarReporteMensual();
        administrador.enviarCorreoPromocional("Este fin de semana la primera hora es gratis.");
    }
}
