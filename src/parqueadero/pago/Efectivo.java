package parqueadero.pago;

public class Efectivo implements MedioPago {

    @Override
    public String getNombre() {
        return "EFECTIVO";
    }

    @Override
    public String getEtiqueta() {
        return "Efectivo:";
    }

    @Override
    public double calcularTotal(double valor) {
        return valor;
    }

    @Override
    public String generarReferencia() {
        return "";
    }
}
