package parqueadero.pago;

public class Tarjeta implements MedioPago {

    @Override
    public String getNombre() {
        return "TARJETA";
    }

    @Override
    public String getEtiqueta() {
        return "Tarjeta:";
    }

    @Override
    public double calcularTotal(double valor) {
        return valor + (valor * 0.03);
    }

    @Override
    public String generarReferencia() {
        return "";
    }
}
