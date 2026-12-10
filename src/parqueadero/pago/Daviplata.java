package parqueadero.pago;

public class Daviplata implements MedioPago {

    private int consecutivo = 2000;

    @Override
    public String getNombre() {
        return "DAVIPLATA";
    }

    @Override
    public String getEtiqueta() {
        return "Daviplata:";
    }

    @Override
    public double calcularTotal(double valor) {
        return valor;
    }

    @Override
    public String generarReferencia() {
        consecutivo++;
        return "DAVIPLATA-" + consecutivo;
    }
}
