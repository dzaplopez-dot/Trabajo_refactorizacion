package parqueadero.pago;

public interface MedioPago {

    String getNombre();

    String getEtiqueta();

    double calcularTotal(double valor);

    String generarReferencia();
}
