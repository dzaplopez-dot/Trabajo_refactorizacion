package parqueadero.servicio;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import parqueadero.pago.MedioPago;

public class Caja {

    private final List<MedioPago> medios;
    private final Map<String, Double> totales = new LinkedHashMap<>();

    public Caja(List<MedioPago> medios) {
        this.medios = medios;
        for (MedioPago m : medios) {
            totales.put(m.getNombre(), 0.0);
        }
    }

    public static class ResultadoPago {
        public final double valorFinal;
        public final String referencia;

        public ResultadoPago(double valorFinal, String referencia) {
            this.valorFinal = valorFinal;
            this.referencia = referencia;
        }
    }

    public ResultadoPago procesar(String nombreMedio, double valor) {
        MedioPago medio = buscar(nombreMedio);
        if (medio == null) {
            return null;
        }
        double valorFinal = medio.calcularTotal(valor);
        String referencia = medio.generarReferencia();
        totales.put(medio.getNombre(), totales.get(medio.getNombre()) + valorFinal);
        return new ResultadoPago(valorFinal, referencia);
    }

    private MedioPago buscar(String nombre) {
        for (MedioPago m : medios) {
            if (m.getNombre().equals(nombre)) {
                return m;
            }
        }
        return null;
    }

    public void cerrarCaja() {
        double total = 0;
        System.out.println("======= CIERRE DE CAJA =======");
        for (MedioPago m : medios) {
            double parcial = totales.get(m.getNombre());
            total = total + parcial;
            System.out.println(String.format("%-9s %s", m.getEtiqueta(), formatear(parcial)));
        }
        System.out.println(String.format("%-9s %s", "Total:", formatear(total)));
        System.out.println("==============================");
        System.out.println();
        for (MedioPago m : medios) {
            totales.put(m.getNombre(), 0.0);
        }
    }

    private String formatear(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}
