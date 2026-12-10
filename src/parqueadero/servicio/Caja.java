package parqueadero.servicio;

import java.util.List;
import java.util.Locale;

import parqueadero.modelo.Registro;

public class Caja {

    private double totalEfectivo = 0;
    private double totalTarjeta = 0;
    private double totalNequi = 0;
    private int consecutivoNequi = 1000;

    public static class ResultadoPago {
        public final double valorFinal;
        public final String referencia;

        public ResultadoPago(double valorFinal, String referencia) {
            this.valorFinal = valorFinal;
            this.referencia = referencia;
        }
    }

    public ResultadoPago procesar(String medioPago, double valor) {
        String referencia = "";
        switch (medioPago) {
            case "EFECTIVO":
                totalEfectivo = totalEfectivo + valor;
                break;
            case "TARJETA":
                valor = valor + (valor * 0.03);
                totalTarjeta = totalTarjeta + valor;
                break;
            case "NEQUI":
                consecutivoNequi++;
                referencia = "NEQUI-" + consecutivoNequi;
                totalNequi = totalNequi + valor;
                break;
            default:
                return null;
        }
        return new ResultadoPago(valor, referencia);
    }

    public void cerrarCaja() {
        double total = totalEfectivo + totalTarjeta + totalNequi;
        System.out.println("======= CIERRE DE CAJA =======");
        System.out.println("Efectivo: " + String.format(Locale.ROOT, "$%,.0f", totalEfectivo).replace(',', '.'));
        System.out.println("Tarjeta:  " + String.format(Locale.ROOT, "$%,.0f", totalTarjeta).replace(',', '.'));
        System.out.println("Nequi:    " + String.format(Locale.ROOT, "$%,.0f", totalNequi).replace(',', '.'));
        System.out.println("Total:    " + String.format(Locale.ROOT, "$%,.0f", total).replace(',', '.'));
        System.out.println("==============================");
        System.out.println();
        totalEfectivo = 0;
        totalTarjeta = 0;
        totalNequi = 0;
    }

    public void generarReporteMensual(List<Registro> registros) {
        int carros = 0;
        int motos = 0;
        int bicicletas = 0;
        double ingresos = 0;
        for (Registro r : registros) {
            if (r.tipo.equals("CARRO")) {
                carros++;
            } else if (r.tipo.equals("MOTO")) {
                motos++;
            } else if (r.tipo.equals("BICICLETA")) {
                bicicletas++;
            }
            if (!r.activo) {
                ingresos = ingresos + r.valor;
            }
        }
        System.out.println("====== REPORTE MENSUAL =======");
        System.out.println("Carros:     " + carros);
        System.out.println("Motos:      " + motos);
        System.out.println("Bicicletas: " + bicicletas);
        System.out.println("Ingresos:   " + String.format(Locale.ROOT, "$%,.0f", ingresos).replace(',', '.'));
        System.out.println("==============================");
        System.out.println();
    }
}
