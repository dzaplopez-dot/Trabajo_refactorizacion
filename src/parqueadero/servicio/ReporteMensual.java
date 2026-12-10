package parqueadero.servicio;

import java.util.List;
import java.util.Locale;

import parqueadero.modelo.Registro;
import parqueadero.modelo.TipoVehiculo;

public class ReporteMensual {

    private final List<TipoVehiculo> tipos;

    public ReporteMensual(List<TipoVehiculo> tipos) {
        this.tipos = tipos;
    }

    public void generar(List<Registro> registros) {
        double ingresos = 0;
        for (Registro r : registros) {
            if (!r.activo) {
                ingresos = ingresos + r.valor;
            }
        }
        System.out.println("====== REPORTE MENSUAL =======");
        for (TipoVehiculo t : tipos) {
            int cantidad = 0;
            for (Registro r : registros) {
                if (r.tipo.equals(t.getNombre())) {
                    cantidad++;
                }
            }
            System.out.println(String.format("%-12s%d", t.getEtiqueta() + ":", cantidad));
        }
        System.out.println(String.format("%-12s%s", "Ingresos:", formatear(ingresos)));
        System.out.println("==============================");
        System.out.println();
    }

    private String formatear(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}
